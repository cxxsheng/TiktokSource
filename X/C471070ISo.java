package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ISo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471070ISo {
    public static InterfaceC2397741Imv LIZ;
    public static boolean LIZIZ;

    public static synchronized InterfaceC2397741Imv LIZ() {
        InterfaceC2397741Imv interfaceC2397741Imv = LIZ;
        if (interfaceC2397741Imv != null) {
            return interfaceC2397741Imv;
        }
        if (LIZIZ) {
            return null;
        }
        try {
            LIZ = (InterfaceC2397741Imv) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.tools.debug.keep.NewDebugToolImpl").newInstance();
            LIZIZ = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.deb.api.ut.NewDebugToolUtils", "getDebugSDKImpl", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return LIZ;
    }
}
