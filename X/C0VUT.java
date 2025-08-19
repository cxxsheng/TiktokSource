package X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VUT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VUT implements C0VTY {
    public static final C0VUT h = new C0VUT();
    public final List<InterfaceC802720VUd> a = new ArrayList();
    public C810020VjJ b;
    public Context c;
    public volatile InterfaceC801850VQu d;
    public boolean e;
    public boolean f;
    public volatile boolean g;

    public static void LIZLLL(AccountManager accountManager, Account account) {
        if (HeliosOptimize.shouldSkip(102504, accountManager)) {
            accountManager.addAccountExplicitly(account, null, null);
            return;
        }
        Object[] objArr = {account, null, null};
        if (HeliosOptimize.shouldSkip(102504, accountManager, objArr)) {
            accountManager.addAccountExplicitly(account, null, null);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/accounts/Account;Ljava/lang/String;Landroid/os/Bundle;)Z");
        extraInfo.setHashTokenValue(-2071576816);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102504, "android/accounts/AccountManager", "addAccountExplicitly", accountManager, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        } else {
            accountManager.addAccountExplicitly(account, null, null);
        }
    }

    public static Account[] LJ(AccountManager accountManager, String str) {
        if (HeliosOptimize.shouldSkip(102501, accountManager)) {
            return accountManager.getAccountsByType(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102501, accountManager, objArr)) {
            return accountManager.getAccountsByType(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)[Landroid/accounts/Account;");
        extraInfo.setHashTokenValue(1095554268);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102501, "android/accounts/AccountManager", "getAccountsByType", accountManager, objArr, "android.accounts.Account[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (Account[]) resultPreInvoke.getReturnValue() : accountManager.getAccountsByType(str);
    }

    public static boolean LJFF(AccountManager accountManager, Account account) {
        if (HeliosOptimize.shouldSkip(102504, accountManager)) {
            return accountManager.addAccountExplicitly(account, null, null);
        }
        Object[] objArr = {account, null, null};
        if (HeliosOptimize.shouldSkip(102504, accountManager, objArr)) {
            return accountManager.addAccountExplicitly(account, null, null);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/accounts/Account;Ljava/lang/String;Landroid/os/Bundle;)Z");
        extraInfo.setHashTokenValue(2023429912);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102504, "android/accounts/AccountManager", "addAccountExplicitly", accountManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : accountManager.addAccountExplicitly(account, null, null);
    }

    public static Account[] LJI(AccountManager accountManager, String str) {
        if (HeliosOptimize.shouldSkip(102501, accountManager)) {
            return accountManager.getAccountsByType(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102501, accountManager, objArr)) {
            return accountManager.getAccountsByType(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)[Landroid/accounts/Account;");
        extraInfo.setHashTokenValue(2023429912);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102501, "android/accounts/AccountManager", "getAccountsByType", accountManager, objArr, "android.accounts.Account[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (Account[]) resultPreInvoke.getReturnValue() : accountManager.getAccountsByType(str);
    }

    public final void LJIIJ() {
        try {
            AccountManager accountManager = AccountManager.get(this.c);
            Account[] accountArrLJ = LJ(accountManager, this.c.getPackageName());
            if (accountArrLJ != null) {
                for (Account account : accountArrLJ) {
                    accountManager.removeAccount(account, null, null);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.sy.AccountSync", "removeAccounts", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static String LJII(Context context) {
        return TextUtils.concat(context.getPackageName(), ".AccountSyncProvider").toString();
    }

    public final void LJIIIZ(C802690VUa c802690VUa) {
        if (this.g && this.d != null) {
            return;
        }
        synchronized (this) {
            ((ArrayList) this.a).add(c802690VUa);
        }
    }

    @Override // X.C0VTY
    public void onReceiveAccountEvent(C0VMA c0vma) {
        C810020VjJ c810020VjJ = this.b;
        if (c810020VjJ == null || this.e == c810020VjJ.isLogin()) {
            return;
        }
        this.e = this.b.isLogin();
        if (this.d != null) {
            InterfaceC801850VQu interfaceC801850VQu = this.d;
            Runnable runnable = new Runnable() { // from class: X.0VUY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long j;
                    this.a.LJIIJ();
                    if (this.a.b.isLogin()) {
                        C0VUT c0vut = this.a;
                        if (!c0vut.f) {
                            c0vut.LIZIZ(c0vut.b.LJIILIIL());
                            return;
                        }
                        return;
                    }
                    C0VUT c0vut2 = this.a;
                    Context context = c0vut2.c;
                    ((C802710VUc) c0vut2.d).LIZ.getClass();
                    if (C447700HaH.LIZLLL().LJI) {
                        j = 900;
                    } else {
                        j = 0;
                    }
                    C0VUT.LIZ(context, j);
                }
            };
            ((C802710VUc) interfaceC801850VQu).LIZ.getClass();
            ThreadPlus.submitRunnable(runnable);
        }
    }

    public static String LJIIJJI(C0VED c0ved) throws JSONException {
        byte[] bArrEncrypt;
        if (c0ved != null) {
            String str = c0ved.LIZLLL;
            if (!TextUtils.isEmpty(str)) {
                bArrEncrypt = TTEncryptUtils.encrypt(str.getBytes(), str.getBytes().length);
            } else {
                bArrEncrypt = null;
            }
            if (bArrEncrypt != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("user_session", Base64.encodeToString(bArrEncrypt, 2));
                    jSONObject.put("sec_user_id", c0ved.LIZ);
                    jSONObject.put("user_name", c0ved.LIZIZ);
                    jSONObject.put("user_avatar", c0ved.LIZJ);
                    jSONObject.put("account_online", c0ved.LJFF);
                    jSONObject.put("account_extra", c0ved.LJII);
                    jSONObject.put("account_type", c0ved.LJ);
                    jSONObject.put("from_install_id", c0ved.LJI);
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.ac.sy.AccountSync", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.accounts.Account LJIIIIZZ(java.lang.String r13) {
        /*
            r12 = this;
            android.content.Context r0 = r12.c
            android.accounts.AccountManager r8 = android.accounts.AccountManager.get(r0)
            android.content.Context r0 = r12.c
            java.lang.String r3 = r0.getPackageName()
            r1 = 102501(0x19065, float:1.43634E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8)
            r2 = 0
            if (r0 != 0) goto L69
            r0 = 1
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r2] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8, r9)
            if (r0 != 0) goto L69
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)[Landroid/accounts/Account;"
            r11.<init>(r2, r0)
            r0 = 601422949(0x23d8fc65, float:2.352566E-17)
            r11.setHashTokenValue(r0)
            r11.psm = r2
            r5 = 102501(0x19065, float:1.43634E-40)
            java.lang.String r6 = "android/accounts/AccountManager"
            java.lang.String r7 = "getAccountsByType"
            java.lang.String r10 = "android.accounts.Account[]"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r1.getReturnValue()
            android.accounts.Account[] r0 = (android.accounts.Account[]) r0
        L4e:
            if (r0 == 0) goto L6e
            int r4 = r0.length
        L51:
            if (r2 >= r4) goto L6e
            r3 = r0[r2]
            java.lang.String r1 = r3.name
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L66
            java.lang.String r1 = r3.name
            boolean r1 = r1.equalsIgnoreCase(r13)
            if (r1 == 0) goto L66
            return r3
        L66:
            int r2 = r2 + 1
            goto L51
        L69:
            android.accounts.Account[] r0 = r8.getAccountsByType(r3)
            goto L4e
        L6e:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VUT.LJIIIIZZ(java.lang.String):android.accounts.Account");
    }

    public final void LIZIZ(String str) {
        long j;
        try {
            C810020VjJ c810020VjJ = this.b;
            if (c810020VjJ != null && c810020VjJ.isLogin() && !TextUtils.isEmpty(str)) {
                AccountManager accountManager = AccountManager.get(this.c);
                Account[] accountArrLJI = LJI(accountManager, this.c.getPackageName());
                if (accountArrLJI != null) {
                    boolean z = false;
                    for (Account account : accountArrLJI) {
                        if (!str.equals(account.name)) {
                            accountManager.removeAccount(account, null, null);
                        } else {
                            z = true;
                        }
                    }
                    if (z) {
                        return;
                    }
                }
                Account account2 = new Account(str, this.c.getPackageName());
                if (LJFF(AccountManager.get(this.c), account2)) {
                    Context context = this.c;
                    ((C802740VUf) ((C802710VUc) this.d).LIZ).getClass();
                    if (C447700HaH.LIZLLL().LJI) {
                        j = 900;
                    } else {
                        j = 0;
                    }
                    LIZJ(account2, context, j);
                }
                ((C802710VUc) this.d).LIZ.getClass();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.sy.AccountSync", "addCurrentLoginAccount", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(Context context, long j) {
        String string;
        if (context == null) {
            return;
        }
        try {
            String packageName = context.getPackageName();
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i = applicationInfo.labelRes;
            if (i == 0) {
                string = applicationInfo.nonLocalizedLabel.toString();
            } else {
                string = context.getString(i);
            }
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(packageName) && !C810020VjJ.LJIILJJIL(context).isLogin()) {
                Account account = new Account(string, packageName);
                LIZLLL(AccountManager.get(context), account);
                LIZJ(account, context, j);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.sy.AccountSync", "addAutoSyncAccount", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void onEvent(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject;
        try {
            InterfaceC802540VTl monitor = TTAccountInit.getConfig().getMonitor();
            if (monitor != null) {
                if (bundle != null) {
                    jSONObject = new JSONObject();
                    Set<String> setKeySet = bundle.keySet();
                    if (setKeySet != null && setKeySet.size() > 0) {
                        for (String str2 : setKeySet) {
                            jSONObject.put(str2, bundle.get(str2));
                        }
                    }
                    jSONObject.put("passport-sdk-version", 2);
                    jSONObject.put("params_for_special", "uc_login");
                } else {
                    jSONObject = null;
                }
                monitor.onEvent(str, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.sy.AccountSync", "oe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZJ(Account account, Context context, long j) {
        try {
            if (j > 0) {
                ContentResolver.setIsSyncable(account, LJII(context), 1);
                ContentResolver.setSyncAutomatically(account, LJII(context), true);
                ContentResolver.addPeriodicSync(account, LJII(context), new Bundle(), j);
                return;
            }
            ContentResolver.setIsSyncable(account, LJII(context), 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.sy.AccountSync", "addSyncSettingsForAccount", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
