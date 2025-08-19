package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.0TtS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765350TtS {
    public static final Keva LIZ = Keva.getRepo("repo_ve_hook");
    public static String[] LIZIZ;

    public static void LIZ() {
        Method declaredMethod;
        String[] strArr = LIZIZ;
        if (strArr != null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.VEHook");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null && (declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("hook", String[].class, Integer.TYPE)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{strArr, 0});
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.veh", "howhlosofin1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
