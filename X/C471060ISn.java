package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.tools.debug.api.model.IDebugToolAPI;

/* renamed from: X.0ISn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471060ISn {
    public static IDebugToolAPI LIZ;
    public static boolean LIZIZ;

    public static synchronized IDebugToolAPI LIZ() {
        IDebugToolAPI iDebugToolAPI = LIZ;
        if (iDebugToolAPI != null) {
            return iDebugToolAPI;
        }
        if (LIZIZ) {
            return null;
        }
        try {
            LIZ = (IDebugToolAPI) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.tools.debug.keep.DebugToolImpl").newInstance();
            LIZIZ = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.deb.api.ut.DebugToolUtils", "getDebugSDKImpl", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return LIZ;
    }
}
