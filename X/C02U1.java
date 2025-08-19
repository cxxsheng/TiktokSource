package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.02U1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02U1 {
    public static final Method LIZ;

    static {
        try {
            for (Method method : GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethods()) {
                if ("getInt".equals(method.getName())) {
                    LIZ = method;
                }
            }
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.uti.pro63", "<clinit>", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
