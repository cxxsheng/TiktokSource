package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.01yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C551101yc {
    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        appContextManager.getApplicationContext().getString(R.string.__res_0x7f117a32);
        appContextManager.getApplicationContext().getString(R.string.__res_0x7f117a33);
    }

    public static void LIZ(C551201yd c551201yd) {
        if (c551201yd == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(c551201yd.LIZ) && !TextUtils.isEmpty(c551201yd.LIZIZ)) {
                String str = c551201yd.LIZ;
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(appContextManager.getApplicationContext(), "HateFulPreferences", 0).storeString("hate_speech", str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(appContextManager.getApplicationContext(), "HateFulPreferences", 0).storeString("hate_link", c551201yd.LIZIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.hat.hat1", "sehatfulcon", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("HateFulPreferences getSP failed ", th.getMessage()));
        }
    }
}
