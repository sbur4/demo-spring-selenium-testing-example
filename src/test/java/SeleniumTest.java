import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SeleniumTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        // Set the path to your WebDriver executable (e.g., chromedriver)
//        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));// Implicit wait
    }

    @Test
    public void testGoogleSearch() {
        // Navigate to Google
        driver.get("https://www.google.com");

        // Find the search box by its name attribute and enter a query
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Spring Boot Selenium example");

        // Submit the search form
        searchBox.submit();
        // Wait for the page to load and check the title contains the search term
        assertEquals(true, driver.getTitle().contains("Spring+Boot+Selenium+example"));
    }

    @AfterEach
    public void tearDown() {
        // Close the browser after each test
        if (driver != null) {
            driver.quit();
        }
    }
}
