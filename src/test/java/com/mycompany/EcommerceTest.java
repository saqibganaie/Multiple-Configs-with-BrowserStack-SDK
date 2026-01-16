package com.mycompany;

import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EcommerceTest {

    WebDriver driver;
    Config config;

    @BeforeMethod
    public void setup() {
        String env = System.getProperty("env", "application"); // defaults to application.conf

        config = ConfigFactory.load(env);

        System.out.println("--------------------------------------------------");
        System.out.println("LOADING CONFIG FILE: " + env + ".conf");
        System.out.println("--------------------------------------------------");

        ChromeOptions options = new ChromeOptions();
        options.setBrowserVersion("stable");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @Test
    public void openWebsiteAndPrintUrl() throws InterruptedException {
        // 2. Read values from the loaded config
        String url = config.getString("app.url");
        String env = config.getString("app.environment");

        driver.get(url);
        Thread.sleep(5000); // Only for demo purposes

        System.out.println("--------------------------------------------------");
        System.out.println("URL FROM CONFIG: " + url);
        System.out.println("ENVIRONMENT IS : " + env);
        System.out.println("--------------------------------------------------");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}