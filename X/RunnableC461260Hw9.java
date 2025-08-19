package X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC461260Hw9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ InterfaceC461280HwB b;
    public final /* synthetic */ C0VK7 c;

    public static Account[] LIZ(AccountManager accountManager, String str) {
        if (HeliosOptimize.shouldSkip(102501, accountManager)) {
            return accountManager.getAccountsByType(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102501, accountManager, objArr)) {
            return accountManager.getAccountsByType(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)[Landroid/accounts/Account;");
        extraInfo.setHashTokenValue(249990472);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102501, "android/accounts/AccountManager", "getAccountsByType", accountManager, objArr, "android.accounts.Account[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (Account[]) resultPreInvoke.getReturnValue() : accountManager.getAccountsByType(str);
    }

    public static String LIZIZ(AccountManager accountManager, Account account) {
        if (HeliosOptimize.shouldSkip(102515, accountManager)) {
            return accountManager.getUserData(account, "account_sync_share_account_info");
        }
        Object[] objArr = {account, "account_sync_share_account_info"};
        if (HeliosOptimize.shouldSkip(102515, accountManager, objArr)) {
            return accountManager.getUserData(account, "account_sync_share_account_info");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/accounts/Account;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(249990472);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102515, "android/accounts/AccountManager", "getUserData", accountManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : accountManager.getUserData(account, "account_sync_share_account_info");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AccountManager accountManager = AccountManager.get(TTAccountInit.getConfig().getApplicationContext());
            Account[] accountArrLIZ = LIZ(accountManager, this.a);
            final String strLIZIZ = null;
            if (accountArrLIZ != null) {
                for (Account account : accountArrLIZ) {
                    strLIZIZ = LIZIZ(accountManager, account);
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        break;
                    }
                }
            }
            this.c.b.post(new Runnable() { // from class: X.0VK6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    if (TextUtils.isEmpty(strLIZIZ)) {
                        this.b.b.LIZ(new C0VED("no share account info"));
                        this.b.c.onQueryShareAccountEvent(false, "no share account info");
                        return;
                    }
                    String str = strLIZIZ;
                    try {
                        C0VED c0ved = new C0VED();
                        JSONObject jSONObject = new JSONObject(str);
                        c0ved.LJI = jSONObject.optString("from_install_id");
                        c0ved.LIZJ = jSONObject.optString("user_avatar");
                        c0ved.LIZLLL = jSONObject.optString("user_session");
                        c0ved.LIZIZ = jSONObject.optString("user_name");
                        c0ved.LIZ = jSONObject.optString("sec_user_id");
                        c0ved.LJFF = jSONObject.optInt("account_online");
                        c0ved.LJII = jSONObject.optString("account_extra");
                        c0ved.LJ = jSONObject.optInt("account_type");
                        this.b.b.LIZ(c0ved);
                        this.b.c.onQueryShareAccountEvent(true, null);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.us.AccountShareInfo", "fjstr", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        this.b.b.LIZ(new C0VED("share account info invalid"));
                        this.b.c.onQueryShareAccountEvent(false, "share account info invalid");
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.AccountShareImpl$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
            this.c.b.post(new Runnable() { // from class: X.0HwA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String message = e.getMessage();
                    this.b.b.LIZ(new C0VED(message));
                    this.b.c.onQueryShareAccountEvent(false, message);
                }
            });
        }
    }

    public RunnableC461260Hw9(C0VK7 c0vk7, String str, InterfaceC461280HwB interfaceC461280HwB) {
        this.c = c0vk7;
        this.a = str;
        this.b = interfaceC461280HwB;
    }
}
