/**
 * The class containing your tests for the {@link Demo} class.  Make sure you
 * test all methods in this class (including both 
 * {@link Demo#main(String[])} and 
 * {@link Demo#isTriangle(double, double, double)}).
 */

import static org.junit.Assert.*;
import org.junit.Test;

public class DemoTest {
    // --- Valid triangles ---

    @Test
    public void test_Valid_Triangle_Equilateral() {
        assertTrue(Demo.isTriangle(1, 1, 1));
    }

    @Test
    public void test_Valid_Triangle_Scalene() {
        assertTrue(Demo.isTriangle(3, 4, 5));
    }

    @Test
    public void test_Valid_Triangle_Isosceles() {
        assertTrue(Demo.isTriangle(5, 5, 8));
    }

    // --- Invalid triangles (triangle inequality not satisfied) ---

    @Test
    public void test_Invalid_Triangle_Sum_Equals_Third() {
        assertFalse(Demo.isTriangle(1, 2, 3));  // 1 + 2 = 3 → NOT a triangle
    }

    @Test
    public void test_Invalid_Triangle_Sum_Less_Than_Third() {
        assertFalse(Demo.isTriangle(2, 2, 5));  // 2 + 2 < 5 → NOT a triangle
    }

    @Test
    public void test_Invalid_Triangle_Permutations() {
        assertFalse(Demo.isTriangle(10, 1, 1));
        assertFalse(Demo.isTriangle(1, 10, 1));
        assertFalse(Demo.isTriangle(1, 1, 10));
    }

    // --- Invalid input (zero or negative sides) ---

    @Test
    public void test_Invalid_Triangle_Zero_Side() {
        assertFalse(Demo.isTriangle(0, 3, 4));
    }

    @Test
    public void test_Invalid_Triangle_Negative_Side() {
        assertFalse(Demo.isTriangle(-1, 3, 3));
    }

    // --- Edge cases with floating point ---

    @Test
    public void test_Valid_Triangle_Floating_Point() {
        assertTrue(Demo.isTriangle(0.1 + 0.2, 0.3, 0.3)); // tests precision tolerance
    }

    @Test
    public void test_Invalid_Triangle_Close_To_Equality() {
        assertFalse(Demo.isTriangle(1.000001, 2.0, 3.000001));
    }
}
}
