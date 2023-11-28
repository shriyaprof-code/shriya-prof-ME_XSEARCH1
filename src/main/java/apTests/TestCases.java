package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.config.WebDriverManagerException;
// Selenium Imports
import java.util.logging.Level;
import com.google.j2objc.annotations.Weak;
import org.checkerframework.checker.units.qual.s;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.BrowserType;
///
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);


        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }


    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");

        driver.get("https://www.amazon.in/");



        String title = driver.getTitle();
        if (driver.getCurrentUrl().contains("amazon")) {
            System.out.println("the URL contain the expected title amazon");
        }

        System.out.println("the title of the page is" + title);


        System.out.println("End Test case: testCase01");
    }

    public void testCase02(String laptop) throws InterruptedException {
        System.out.println("Start Test case: testCase02");
        driver.get("https://www.amazon.in/");
        Thread.sleep(2000);
        WebElement searchbar = driver.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));
        searchbar.sendKeys(laptop);
        Thread.sleep(2000);

        driver.findElement(By.id("nav-search-submit-button")).click();
        Thread.sleep(5000);
        WebElement laptopDescription = driver.findElement(By.xpath("//div[@class='s-widget-container s-spacing-small s-widget-container-height-small celwidget slot=MAIN template=SEARCH_RESULTS widgetId=search-results_4']//div[@class='a-section a-spacing-none puis-padding-right-small s-title-instructions-style']//span[1]"));


        String laps = laptopDescription.getText();
System.out.println(laps);
        if (laps.contains("Laptop"))
        {
            System.out.println("Product description contains the laptop");
        }

        Thread.sleep(2000);

        System.out.println("End Test case: testCase02");

    }

    public void testCase03() throws InterruptedException {
        System.out.println("Start Test case: testCase03");
        Thread.sleep(2000);
        WebElement NavigationMenu = driver.findElement(By.xpath("//a[contains(text(),'Electronics')]"));
        Thread.sleep(2000);
        NavigationMenu.click();
        Thread.sleep(5000);
        if (driver.getCurrentUrl().contains("electronics")) {
            System.out.println("Mached URL:" + driver.getCurrentUrl());
        } else {
            System.out.println("New Page URL does not contain include 'electronics'");
        }
        System.out.println("end Test case: testCase03");

    }


}


