package X;

import android.os.SystemProperties;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0H92, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H92 {
    public Object LIZ;

    public final Object LIZIZ() {
        if (this.LIZ == null) {
            synchronized (C0HI4.class) {
                if (this.LIZ == null) {
                    try {
                        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").newInstance();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pus.ut.SystemPropertiesProxy", "getSystemProperties", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        }
        return this.LIZ;
    }

    public final String LIZ(String str) {
        try {
            return SystemProperties.get(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.SystemPropertiesProxy", "g", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                Object objLIZIZ = LIZIZ();
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objLIZIZ.getClass().getMethod(FetchV3Method.METHOD_GET, String.class), objLIZIZ, new Object[]{str});
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.ut.SystemPropertiesProxy", "g", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.pus.ut.SystemPropertiesProxy", "g", "java/lang/Throwable", ProfileManager.VERSION);
                return "";
            }
        }
    }
}
