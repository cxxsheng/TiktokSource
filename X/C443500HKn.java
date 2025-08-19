package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443500HKn {
    public static int LIZ = -1;

    public static boolean LIZ() {
        int i = LIZ;
        if (i != -1) {
            if (i != 1) {
                return false;
            }
            return true;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("ohos.utils.system.SystemCapability") != null) {
                LIZ = 1;
            } else {
                LIZ = 0;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.uti.rom4", "ishar1os", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ = 0;
        }
        if (LIZ != 1) {
            return false;
        }
        return true;
    }
}
