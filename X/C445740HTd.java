package X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.LogUtils;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0HTd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445740HTd extends AbstractC443690HLg {
    public final AccountManager LIZIZ;
    public Account LIZJ;
    public final ConcurrentHashMap<String, String> LIZLLL = new ConcurrentHashMap<>();
    public volatile Set<String> LJ = null;

    public static String LJ(AccountManager accountManager, Account account, String str) {
        if (HeliosOptimize.shouldSkip(102515, accountManager)) {
            return accountManager.getUserData(account, str);
        }
        Object[] objArr = {account, str};
        if (HeliosOptimize.shouldSkip(102515, accountManager, objArr)) {
            return accountManager.getUserData(account, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/accounts/Account;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(1470267639);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102515, "android/accounts/AccountManager", "getUserData", accountManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : accountManager.getUserData(account, str);
    }

    public C445740HTd(Context context) {
        this.LIZIZ = AccountManager.get(context);
    }

    @Override // X.AbstractC443690HLg
    public final String LIZJ(String str) {
        Account account = this.LIZJ;
        if (account == null) {
            return null;
        }
        try {
            String strLJ = LJ(this.LIZIZ, account, str);
            Logger.debug();
            return strLJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.co.ca.in.AccountCacheHelper", "getCachedString", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.debug();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    @Override // X.AbstractC443690HLg
    public final void LIZ(String str) {
        LogUtils.d(LogUtils.TAG, "AccountCacheHelper#cacheString key=device_id value=" + str + " mAccount=" + this.LIZJ);
        if (this.LIZJ == null) {
            this.LIZLLL.put("device_id", str);
            return;
        }
        if (str != null) {
            try {
                Logger.debug();
                this.LIZIZ.setUserData(this.LIZJ, "device_id", str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dev4.co.ca.in.AccountCacheHelper", "cacheString", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.debug();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // X.AbstractC443690HLg
    public final void LIZIZ(String str) {
        AccountManager accountManager;
        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZLLL;
        if (concurrentHashMap != null && concurrentHashMap.containsKey(str)) {
            this.LIZLLL.remove(str);
        }
        try {
            synchronized (this) {
                if (this.LIZJ == null) {
                    if (this.LJ == null) {
                        this.LJ = new CopyOnWriteArraySet();
                    }
                    if (!((CopyOnWriteArraySet) this.LJ).contains(str)) {
                        ((CopyOnWriteArraySet) this.LJ).add(str);
                    }
                }
            }
            Account account = this.LIZJ;
            if (account != null && (accountManager = this.LIZIZ) != null) {
                accountManager.setUserData(account, str, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.ca.in.AccountCacheHelper", "cle", "java/lang/Exception", ProfileManager.VERSION);
        }
        LogUtils.d(LogUtils.TAG, "AccountCacheHelper#clear key=" + str + " mAccount=" + this.LIZJ + " getCachedString(key)=" + LIZJ(str));
        super.LIZIZ(str);
    }
}
