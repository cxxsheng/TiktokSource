package X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HTf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445760HTf extends AbstractC465820I8j {
    public final AccountManager LIZIZ;
    public final String LIZJ;
    public Account LIZLLL;
    public final ConcurrentHashMap<String, String> LJ = new ConcurrentHashMap<>();
    public final C466050I9g LJFF;

    public static String LJIIIZ(AccountManager accountManager, Account account, String str) {
        if (HeliosOptimize.shouldSkip(102515, accountManager)) {
            return accountManager.getUserData(account, str);
        }
        Object[] objArr = {account, str};
        if (HeliosOptimize.shouldSkip(102515, accountManager, objArr)) {
            return accountManager.getUserData(account, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/accounts/Account;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(151924795);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102515, "android/accounts/AccountManager", "getUserData", accountManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : accountManager.getUserData(account, str);
    }

    @Override // X.AbstractC465820I8j
    public final String[] LJFF() {
        String strLIZ = LIZ("sim_serial_number");
        if (TextUtils.isEmpty(strLIZ)) {
            return null;
        }
        return strLIZ.split("\n");
    }

    @Override // X.AbstractC465820I8j
    public final void LIZLLL(String[] strArr) {
        if (strArr != null) {
            LIZIZ("sim_serial_number", TextUtils.join("\n", strArr));
        }
    }

    @Override // X.AbstractC465820I8j, X.C0I9F
    public final String LIZ(String str) {
        String strLJIIJ = LJIIJ(str);
        String str2 = this.LJ.get(strLJIIJ);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        Account account = this.LIZLLL;
        if (account == null) {
            return null;
        }
        try {
            return LJIIIZ(this.LIZIZ, account, strLJIIJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdinstall.sto1.AccountCache", "getCachedString", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    @Override // X.AbstractC465820I8j
    public final void LJ(List<String> list) {
        AccountManager accountManager;
        if (list == null) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String strLJIIJ = LJIIJ(it.next());
            this.LJ.remove(strLJIIJ);
            try {
                Account account = this.LIZLLL;
                if (account != null && (accountManager = this.LIZIZ) != null) {
                    accountManager.setUserData(account, strLJIIJ, null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.sto1.AccountCache", "cle", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        super.LJ(list);
    }

    public final String LJIIJ(String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(this.LIZJ);
        if (!this.LJFF.LJJJI) {
            stringBuffer.append("_");
            stringBuffer.append(this.LJFF.LIZ());
        }
        return stringBuffer.toString();
    }

    @Override // X.AbstractC465820I8j, X.C0I9F
    public final void LIZIZ(String str, String str2) {
        String strLJIIJ = LJIIJ(str);
        Account account = this.LIZLLL;
        if (account == null) {
            this.LJ.put(strLJIIJ, str2);
            return;
        }
        if (str2 == null) {
            return;
        }
        try {
            this.LIZIZ.setUserData(account, strLJIIJ, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdinstall.sto1.AccountCache", "cacheString", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public C445760HTf(Context context, String str, C466050I9g c466050I9g) {
        this.LIZIZ = AccountManager.get(context);
        this.LIZJ = str;
        this.LJFF = c466050I9g;
    }
}
