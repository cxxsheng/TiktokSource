package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.tools.check.api.ICheckToolAPI;

/* renamed from: X.0H2T, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H2T {
    public static ICheckToolAPI LIZ;
    public static boolean LIZIZ;

    public static synchronized ICheckToolAPI LIZ() {
        ICheckToolAPI iCheckToolAPI = LIZ;
        if (iCheckToolAPI != null) {
            return iCheckToolAPI;
        }
        if (LIZIZ) {
            return null;
        }
        try {
            LIZ = (ICheckToolAPI) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.tools.check.keep.CheckToolImpl").newInstance();
            LIZIZ = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.che1.api.dep.CheckToolDepend", "getCheckSDKImpl", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return LIZ;
    }
}
