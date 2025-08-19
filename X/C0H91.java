package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0H91, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H91 {
    public static final C0H92 LIZ = new C0H92();
    public static final String LIZIZ;

    static {
        String strLIZ;
        String str = "";
        LIZIZ = "";
        try {
            strLIZ = LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.WidgetRomUtils", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            strLIZ = null;
        }
        if (!StringUtils.isEmpty(strLIZ)) {
            str = strLIZ;
        }
        LIZIZ = str;
    }

    public static boolean LIZIZ() {
        String str = Build.MANUFACTURER;
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        if (!str.toLowerCase().contains("oppo") && !str.toLowerCase().contains("oneplus")) {
            return false;
        }
        return true;
    }

    public static String LIZ() {
        if (LIZIZ() && LIZIZ()) {
            C0H92 c0h92 = LIZ;
            String strLIZ = c0h92.LIZ("ro.build.version.opporom");
            if (TextUtils.isEmpty(strLIZ)) {
                strLIZ = c0h92.LIZ("ro.build.version.oplusrom");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("coloros_");
            sb.append(strLIZ);
            sb.append("_");
            sb.append(Build.DISPLAY);
            return StringBuilderCache.release(sb).toLowerCase();
        }
        return "";
    }
}
