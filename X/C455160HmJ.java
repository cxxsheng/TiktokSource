package X;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.utility.reflect.JavaCalls;

/* renamed from: X.0HmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455160HmJ {
    public static String LIZ;
    public static String LIZIZ;

    public static void LIZ() {
        String str = LIZ;
        if (str != null) {
            str.equals("");
            return;
        }
        if (!TextUtils.isEmpty(LIZIZ("ro.miui.ui.version.name"))) {
            LIZIZ = LIZIZ("ro.miui.ui.version.name");
            LIZ = "MIUI";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.build.version.emui"))) {
            LIZIZ = LIZIZ("ro.build.version.emui");
            LIZ = "EMUI";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.build.version.opporom"))) {
            LIZIZ = LIZIZ("ro.build.version.opporom");
            LIZ = "OPPO";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.vivo.os.version"))) {
            LIZIZ = LIZIZ("ro.vivo.os.version");
            LIZ = "VIVO";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.smartisan.version"))) {
            LIZIZ = LIZIZ("ro.smartisan.version");
            LIZ = "SMARTISAN";
        } else {
            String str2 = Build.DISPLAY;
            LIZIZ = str2;
            if (str2.toUpperCase().contains("FLYME")) {
                LIZ = "FLYME";
            } else {
                LIZIZ = "unknown";
                LIZ = Build.MANUFACTURER.toUpperCase();
            }
        }
        LIZ.equals("");
    }

    public static String LIZIZ(String str) {
        return (String) JavaCalls.callStaticMethod("android.os.SystemProperties", FetchV3Method.METHOD_GET, str, "");
    }
}
