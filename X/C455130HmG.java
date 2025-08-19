package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HmG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455130HmG {
    public static String LIZ = null;
    public static int LIZIZ = -1;

    public static String LIZIZ(String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.rom4", "gpro4", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean LIZ(String str) {
        String str2 = LIZ;
        if (str2 != null) {
            return str2.equals(str);
        }
        if (!TextUtils.isEmpty(LIZIZ("ro.miui.ui.version.name"))) {
            LIZIZ("ro.miui.ui.version.name");
            LIZ = "MIUI";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.build.version.emui"))) {
            LIZIZ("ro.build.version.emui");
            LIZ = "EMUI";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.build.version.opporom"))) {
            LIZIZ("ro.build.version.opporom");
            LIZ = "OPPO";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.vivo.os.version"))) {
            LIZIZ("ro.vivo.os.version");
            LIZ = "VIVO";
        } else if (!TextUtils.isEmpty(LIZIZ("ro.smartisan.version"))) {
            LIZIZ("ro.smartisan.version");
            LIZ = "SMARTISAN";
        } else if (Build.DISPLAY.toUpperCase().contains("FLYME")) {
            LIZ = "FLYME";
        } else {
            LIZ = Build.MANUFACTURER.toUpperCase();
        }
        return LIZ.equals(str);
    }
}
