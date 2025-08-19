package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.01uP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C525001uP {
    public final Object LIZ;
    public final Method LIZIZ;

    public C525001uP() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.pia.core.ServiceProvider");
            this.LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            this.LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, Class.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.api.PiaCoreApi", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static <T> T LIZ(Class<T> cls) {
        Method method;
        C525001uP c525001uP = C525101uQ.LIZ;
        Object obj = c525001uP.LIZ;
        if (obj != null && (method = c525001uP.LIZIZ) != null) {
            try {
                return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{cls});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.api.PiaCoreApi", "getAPI", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
