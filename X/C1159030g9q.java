package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig;
import com.bytedance.ug.sdk.luckycat.api.lynx.ILuckCatReportJSBInfoAPI;

/* renamed from: X.0g9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1159030g9q {
    public static boolean LIZ = true;
    public static ILuckyCatUIConfig LIZIZ = null;
    public static boolean LIZJ = true;
    public static ILuckCatReportJSBInfoAPI LIZLLL;

    public static ILuckyCatUIConfig LIZ() {
        if (!LIZ) {
            return null;
        }
        ILuckyCatUIConfig iLuckyCatUIConfig = LIZIZ;
        if (iLuckyCatUIConfig != null) {
            return iLuckyCatUIConfig;
        }
        try {
            LIZIZ = (ILuckyCatUIConfig) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckycat.keep.impl.UIConfigImpl").newInstance();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.DependManager", "getUIConfig", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ = false;
        }
        return LIZIZ;
    }
}
