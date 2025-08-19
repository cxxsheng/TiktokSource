package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.0qdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561780qdR {
    public static Method LIZ;

    public static void LIZ(String str, String str2) {
        try {
            if (LIZ == null) {
                LIZ = C02P8.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog"), "i", new Class[]{String.class, String.class});
            }
            Method method = LIZ;
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str, str2});
            }
            C1553440qPz.LIZJ(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon.uti.alo1", "i", "java/lang/Throwable", ProfileManager.VERSION);
            C1553440qPz.LIZJ(str);
            C2337581GVl.LIZ();
        }
    }
}
