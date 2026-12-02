
package vYomTestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import vYomBase.BaseClass;
import vYomPages.loginPage;
import vYomPages.rolesAndPermissionsPage;
import vYomUtilities.RandomDataUtility;
import vYomUtilities.emailOtpReader;
import vYomUtilities.readConfig;

public class rolesAndPermissionsTest {

	public class LoginTest extends BaseClass {

		// ================= LOGIN =================

		@Test(priority = 1)
		public void verifyLogin() throws Exception {

			readConfig config = new readConfig();

			loginPage login = new loginPage(driver);

			login.enterEmail(config.getEmail());

			login.clickTerms();

			login.clickLogin();

			Thread.sleep(10000);

			String otp = emailOtpReader.getOTP();

			login.enterOTP(otp);

			Thread.sleep(15000);

			login.clickVerify();

			Thread.sleep(15000);

			System.out.println("Login Successful");

		}

		// ================= CREATE ROLE =================

		@Test(priority = 2)
		public void createUpdateAndDeleteRoleTest() throws InterruptedException {

			rolesAndPermissionsPage roles = new rolesAndPermissionsPage(driver);

			// Open Roles and Permissions
			roles.roleAndPermissionsListingVerifyPage();

			Thread.sleep(3000);

			// Click Add New Role
			roles.clickOnAddNewRoleButton();

			Thread.sleep(3000);

			roles.verifyMandatoryErrorMessages();

			Thread.sleep(3000);

			roles.clickOnCancelAndAddRole();

			Thread.sleep(3000);

			// Generate Old Role Name
			String oldRoleName = RandomDataUtility.getRandomRoleName();

			Thread.sleep(3000);

			System.out.println("Old Role name and permissions name" + "====== " + oldRoleName);

			// ================= Search Role And Permissions =================

			System.out.println("Search role and permissons ");
			roles.enterRoleName(oldRoleName);

			Thread.sleep(3000);

			// Select Permission and Save

			System.out.println("select permissions ");
			roles.selectPermission();

			Thread.sleep(3000);

			Assert.assertTrue(roles.verifySuccessMessage(), "Role Creation Failed");

			Thread.sleep(3000);
			// ================= UPDATE ROLE =================

			// Search Old Role Name
			roles.searchRoleName(oldRoleName);

			Thread.sleep(3000);

			// Generate New Role Name Only Once
			String newRoleName = RandomDataUtility.getRandomRoleName();

			Thread.sleep(3000);

			System.out.println("create new Role Name" + "=======" + newRoleName);

			// Edit Role Name
			roles.edit(newRoleName);

			Thread.sleep(3000);

			// Update Role
			roles.clickUpdateRole();

			Thread.sleep(3000);

			// Verify Update Toast
			Assert.assertEquals(roles.verifyRoleUpdatedToast(), "Role updated successfully"

			);

			Thread.sleep(3000);

			// ================= DELETE ROLE =================

			// Search Same Updated Role Name
			roles.searchUpdatedRoleNameAndDelete(newRoleName);

			Thread.sleep(3000);

			// Verify Delete Toast
			Assert.assertEquals(roles.verifyRoleDeletedToastmsg(), "Role deleted successfully"

			);

			Thread.sleep(3000);

			System.out.println("Create, Update and Delete Test Passed");
		}
	}
}
