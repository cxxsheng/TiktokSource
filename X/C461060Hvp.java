package X;

import O.O;
import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0Hvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461060Hvp {
    public static Account[] LIZ(AccountManager accountManager, String str, String str2) {
        if (HeliosOptimize.shouldSkip(102508, accountManager)) {
            return accountManager.getAccountsByTypeForPackage(str, str2);
        }
        Object[] objArr = {str, str2};
        if (HeliosOptimize.shouldSkip(102508, accountManager, objArr)) {
            return accountManager.getAccountsByTypeForPackage(str, str2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/lang/String;)[Landroid/accounts/Account;");
        extraInfo.setHashTokenValue(1297001102);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102508, "android/accounts/AccountManager", "getAccountsByTypeForPackage", accountManager, objArr, "android.accounts.Account[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (Account[]) resultPreInvoke.getReturnValue() : accountManager.getAccountsByTypeForPackage(str, str2);
    }

    public static Account[] LIZIZ(AccountManager accountManager, String str, String str2) {
        if (HeliosOptimize.shouldSkip(102508, accountManager)) {
            return accountManager.getAccountsByTypeForPackage(str, str2);
        }
        Object[] objArr = {str, str2};
        if (HeliosOptimize.shouldSkip(102508, accountManager, objArr)) {
            return accountManager.getAccountsByTypeForPackage(str, str2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/lang/String;)[Landroid/accounts/Account;");
        extraInfo.setHashTokenValue(435363016);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102508, "android/accounts/AccountManager", "getAccountsByTypeForPackage", accountManager, objArr, "android.accounts.Account[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (Account[]) resultPreInvoke.getReturnValue() : accountManager.getAccountsByTypeForPackage(str, str2);
    }

    public static Account[] LIZJ(AccountManager accountManager) {
        if (HeliosOptimize.shouldSkip(102500, accountManager)) {
            return accountManager.getAccounts();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102500, accountManager, objArr)) {
            return accountManager.getAccounts();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[Landroid/accounts/Account;");
        extraInfo.setHashTokenValue(653329470);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102500, "android/accounts/AccountManager", "getAccounts", accountManager, objArr, "android.accounts.Account[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (Account[]) resultPreInvoke.getReturnValue() : accountManager.getAccounts();
    }

    public static String LIZLLL(AccountManager accountManager, Account account, String str) {
        if (HeliosOptimize.shouldSkip(102515, accountManager)) {
            return accountManager.getUserData(account, str);
        }
        Object[] objArr = {account, str};
        if (HeliosOptimize.shouldSkip(102515, accountManager, objArr)) {
            return accountManager.getUserData(account, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/accounts/Account;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(653329470);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102515, "android/accounts/AccountManager", "getUserData", accountManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : accountManager.getUserData(account, str);
    }

    public static String LJ(Context context, String str) {
        Account[] accountArrLIZJ;
        int i;
        boolean z;
        if (!TextUtils.isEmpty(str)) {
            Set hashSet = C461090Hvs.LIZ.LIZ;
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            if (hashSet.size() <= 0) {
                C461510HwY.LIZIZ("DataUnionAccountUtils", "getUnionValue() return: pkgList.size()" + hashSet.size());
            } else {
                try {
                    accountArrLIZJ = LIZJ(AccountManager.get(context));
                    if (accountArrLIZJ != null && accountArrLIZJ.length > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionAccountUtils", "getUnionValue", "java/lang/Throwable", ProfileManager.VERSION);
                    C461510HwY.LIZIZ("DataUnionAccountUtils", th.getMessage());
                }
                if (!z) {
                    C461510HwY.LIZIZ("DataUnionAccountUtils", "getUnionValue() isOk false: return");
                    return null;
                }
                for (Account account : accountArrLIZJ) {
                    C461510HwY.LIZIZ("DataUnionAccountUtils", "getUnionValue（） account.type = " + account.type);
                    if (hashSet.contains(account.type)) {
                        String strLIZLLL = LIZLLL(AccountManager.get(context), account, str);
                        if (!TextUtils.isEmpty(strLIZLLL)) {
                            C461510HwY.LIZIZ("DataUnionAccountUtils", "getUnionValue(); value = " + strLIZLLL + ", account.type = " + account.type);
                            C461110Hvu.onDataUnionEvent(str, strLIZLLL, account.type, DataUnionStrategy.UNION_ACCOUNT);
                            return strLIZLLL;
                        }
                    }
                }
                return null;
            }
        }
        return null;
    }

    public static void LJFF(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String packageName = context.getPackageName();
                Account[] accountArrLIZ = LIZ(AccountManager.get(context), packageName, packageName);
                if (accountArrLIZ != null && accountArrLIZ.length > 0) {
                    AccountManager.get(context).setUserData(accountArrLIZ[0], str, str2);
                    C461510HwY.LIZIZ("DataUnionAccountUtils", O.C("setUnionValue() success; pkgName = ", packageName, "; setUserData(); value = ", str2));
                    return;
                }
                C461510HwY.LIZIZ("DataUnionAccountUtils", O.C("setUnionValue() accounts is null;  pkgName = ", packageName, "; setUserData(); value = ", str2));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionAccountUtils", "setUnionValue", "java/lang/Throwable", ProfileManager.VERSION);
                C461510HwY.LIZ("DataUnionAccountUtils", th.getMessage());
            }
        }
    }
}
