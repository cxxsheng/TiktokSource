package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;

/* renamed from: X.0HmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455180HmL extends C0BIP {
    public static String LIZ;
    public static String LIZIZ;

    public static boolean LIZLLL() {
        String str = Build.MANUFACTURER;
        if (str != null && str.toLowerCase(Locale.getDefault()).equals("vivo")) {
            return true;
        }
        return LIZIZ("VIVO");
    }

    public static String LIZJ(String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.sys21", "gpro4", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean LIZIZ(String str) {
        String str2 = LIZ;
        if (str2 != null) {
            return str2.equals(str);
        }
        if (!TextUtils.isEmpty(LIZJ("ro.miui.ui.version.name"))) {
            LIZIZ = LIZJ("ro.miui.ui.version.name");
            LIZ = "MIUI";
        } else if (!TextUtils.isEmpty(LIZJ("ro.build.version.emui"))) {
            LIZIZ = LIZJ("ro.build.version.emui");
            LIZ = "EMUI";
        } else if (!TextUtils.isEmpty(LIZJ("ro.build.version.opporom"))) {
            LIZIZ = LIZJ("ro.build.version.opporom");
            LIZ = "OPPO";
        } else if (!TextUtils.isEmpty(LIZJ("ro.vivo.os.version"))) {
            LIZIZ = LIZJ("ro.vivo.os.version");
            LIZ = "VIVO";
        } else if (!TextUtils.isEmpty(LIZJ("ro.smartisan.version"))) {
            LIZIZ = LIZJ("ro.smartisan.version");
            LIZ = "SMARTISAN";
        } else {
            String str3 = Build.DISPLAY;
            LIZIZ = str3;
            if (str3.toUpperCase(Locale.getDefault()).contains("FLYME")) {
                LIZ = "FLYME";
            } else {
                LIZIZ = "unknown";
                LIZ = Build.MANUFACTURER.toUpperCase(Locale.getDefault());
            }
        }
        return LIZ.equals(str);
    }
}
