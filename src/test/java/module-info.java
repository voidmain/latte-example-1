module voidmain.latte_example_1.tests {
  requires voidmain.latte_example_1;
  requires org.testng;
  opens voidmain.latte_example_1.tests to org.testng;
}
