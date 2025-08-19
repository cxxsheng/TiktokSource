package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0VYB, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VYB {
    public static void LIZ() {
        try {
            C0VYC.LIZLLL("AccountReflectUtils", "addTokenInterceptor start");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.account.token.TTTokenUtils").getMethod("addTokenInterceptor", new Class[0]), null, new Object[0]);
            C0VYC.LIZLLL("AccountReflectUtils", "addTokenInterceptor success");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.ut.AccountReflectUtils", "addTokenInterceptor", "java/lang/Exception", ProfileManager.VERSION);
            C0VYC.LIZJ("AccountReflectUtils", "addTokenInterceptor failed", e);
        }
    }
}
