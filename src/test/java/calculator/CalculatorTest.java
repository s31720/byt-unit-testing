package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // negative numbers and zero should also work
    @ParameterizedTest
    @CsvSource({
            "-2, -3, -5",
            "-2, 3, 1",
            "0, 0, 0"
    })
    void addNegativeAndZero(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // 0.1 + 0.2 is not exactly 0.3 in double so delta is needed
    @Test
    void addDecimals() {
        assertEquals(0.3, calculator.add(0.1, 0.2), DELTA);
    }

    // normal case from the spec
    @Test
    void subtract() {
        assertEquals(2.0, calculator.subtract(5, 3), DELTA);
    }

    // order matters, 3 - 5 must be negative
    @Test
    void subtractOrder() {
        assertEquals(-2.0, calculator.subtract(3, 5), DELTA);
    }

    // minus a negative number is plus
    @Test
    void subtractNegative() {
        assertEquals(8.0, calculator.subtract(5, -3), DELTA);
    }

    // signs, zero and decimals
    @ParameterizedTest
    @CsvSource({
            "3, 4, 12",
            "-3, 4, -12",
            "-3, -4, 12",
            "5, 0, 0",
            "0.5, 0.5, 0.25"
    })
    void multiply(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // 7 / 2 must be 3.5 and not 3
    @Test
    void divide() {
        assertEquals(3.5, calculator.divide(7, 2), DELTA);
    }

    // order matters in divide too
    @Test
    void divideOrder() {
        assertEquals(2.0 / 7.0, calculator.divide(2, 7), DELTA);
    }

    // negative number and 0 on top
    @Test
    void divideNegativeAndZero() {
        assertEquals(-2.0, calculator.divide(-6, 3), DELTA);
        assertEquals(0.0, calculator.divide(0, 5), DELTA);
    }

    // dividing by zero is undefined
    @Test
    void divideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    // 0 / 0 is also undefined
    @Test
    void divideZeroByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    // normal case from the spec
    @Test
    void power() {
        assertEquals(8.0, calculator.power(2, 3), DELTA);
    }

    // exponent 0 and 1, negative base, base 0
    @ParameterizedTest
    @CsvSource({
            "5, 0, 1",
            "7, 1, 7",
            "-2, 2, 4",
            "-2, 3, -8",
            "0, 3, 0"
    })
    void powerSpecialCases(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // negative exponent means 1 / x
    @Test
    void powerNegativeExponent() {
        assertEquals(0.25, calculator.power(2, -2), DELTA);
        assertEquals(-0.5, calculator.power(-2, -1), DELTA);
    }

    // 0 ^ -1 is 1 / 0 so it doesnt exist
    @Test
    void powerZeroWithNegativeExponent() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -1));
    }

    // normal case from the spec
    @Test
    void sqrt() {
        assertEquals(4.0, calculator.sqrt(16), DELTA);
    }

    // zero, not a perfect square and a decimal
    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "2, 1.4142135623730951",
            "0.25, 0.5"
    })
    void sqrtOtherValues(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    // sqrt of a negative number is not a real number
    @Test
    void sqrtNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-4));
    }

    // normal case from the spec
    @Test
    void factorial() {
        assertEquals(120, calculator.factorial(5));
    }

    // 0! and 1! are both 1
    @Test
    void factorialZeroAndOne() {
        assertEquals(1, calculator.factorial(0));
        assertEquals(1, calculator.factorial(1));
    }

    // 20! is the biggest one that still fits in long
    @Test
    void factorial20() {
        assertEquals(2432902008176640000L, calculator.factorial(20));
    }

    // 21! is too big for long
    @Test
    void factorialTooBig() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }

    // factorial of a negative number doesnt exist
    @Test
    void factorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }
}
