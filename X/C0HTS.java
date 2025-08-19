package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HTS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTS {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static boolean LIZIZ() {
        if (!Build.BRAND.equalsIgnoreCase("oppo") && !Build.MANUFACTURER.equalsIgnoreCase("oppo")) {
            return false;
        }
        return true;
    }

    public static boolean LIZ() {
        if (!LIZIZ) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                    LIZ = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ut.dev30", "ismiu", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZIZ = true;
        }
        return LIZ;
    }
}
