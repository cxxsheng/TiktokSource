package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import org.json.JSONObject;

/* renamed from: X.0HI4, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HI4 {
    public static final String LIZ;
    public static final C0H92 LIZIZ;
    public static final String LIZJ;
    public static String LIZLLL;
    public static String LJ;
    public static boolean LJFF;
    public static final JSONObject LJI;
    public static Boolean LJII;

    public static boolean LJIIJJI() {
        String str = Build.MANUFACTURER;
        if (!StringUtils.isEmpty(str)) {
            return str.toLowerCase().contains("oppo");
        }
        return false;
    }

    static {
        String strLIZJ;
        String strValueOf = String.valueOf(Build.VERSION.SDK);
        LIZ = strValueOf;
        LIZIZ = new C0H92();
        LIZJ = strValueOf;
        try {
            strLIZJ = LIZJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.RomVersionParamHelper", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            strLIZJ = null;
        }
        if (StringUtils.isEmpty(strLIZJ)) {
            strLIZJ = LIZ;
        }
        LIZJ = strLIZJ;
        LJI = new JSONObject();
        LJII = null;
    }

    public static String LIZ() {
        JSONObject jSONObject = LJI;
        synchronized (jSONObject) {
            if (!LJFF) {
                LJ();
            }
            if (jSONObject.keys().hasNext()) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            return "";
        }
    }

    public static boolean LJFF() {
        try {
            if (TextUtils.isEmpty(LIZLLL("ro.build.version.opporom"))) {
                if (TextUtils.isEmpty(LIZLLL("ro.build.version.oplusrom"))) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.RomVersionParamHelper", "isColorOS", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJII() {
        LIZ();
        try {
            String strOptString = LJI.optString("version", "");
            if (TextUtils.isEmpty(strOptString)) {
                return false;
            }
            if (Integer.parseInt(strOptString.split("\\.")[0]) < 4) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.RomVersionParamHelper", "isGreaterThanHarmonyOs4", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJIIIZ() {
        try {
            return !TextUtils.equals(LIZIZ(), LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.ut.RomVersionParamHelper", "isMagic", "java/lang/Exception", ProfileManager.VERSION);
            C0HZA.LIZLLL(e.getMessage());
            return false;
        }
    }

    public static boolean LJIIJ() {
        if (!ToolUtils.isMiui()) {
            return false;
        }
        try {
            if (Integer.parseInt(LIZLLL("ro.miui.ui.version.name").substring(1)) < 12) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.ut.RomVersionParamHelper", "isMiui12", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String LIZIZ() {
        if (StringUtils.isEmpty(LJ)) {
            LJ = LIZLLL("ro.build.version.emui");
        }
        if (StringUtils.isEmpty(LJ)) {
            LJ = LIZLLL("ro.build.version.magic");
        }
        if (!StringUtils.isEmpty(LJ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJ);
            sb.append("_");
            sb.append(Build.DISPLAY);
            String lowerCase = StringBuilderCache.release(sb).toLowerCase();
            if (!StringUtils.isEmpty(lowerCase)) {
                return lowerCase.toLowerCase();
            }
        }
        return LIZ;
    }

    public static void LJ() {
        if (LJFF) {
            return;
        }
        try {
            if (LJIIIIZZ()) {
                String strLIZLLL = LIZLLL("hw_sc.build.os.apiversion");
                String strLIZLLL2 = LIZLLL("hw_sc.build.os.releasetype");
                String strLIZLLL3 = LIZLLL("hw_sc.build.platform.version");
                JSONObject jSONObject = LJI;
                jSONObject.put("api_version", strLIZLLL);
                jSONObject.put("release_type", strLIZLLL2);
                jSONObject.put("version", strLIZLLL3);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.RomVersionParamHelper", "initHarmonyOsVersion", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LJFF = true;
    }

    public static boolean LJI() {
        try {
            String strLIZLLL = LIZLLL("ro.build.version.emui");
            LIZLLL = strLIZLLL;
            boolean zIsEmpty = StringUtils.isEmpty(strLIZLLL);
            if (!zIsEmpty) {
                if (LIZLLL.toLowerCase().startsWith("magic")) {
                    LJ = LIZLLL.toLowerCase();
                    return false;
                }
                LIZLLL = LIZLLL.toLowerCase();
            }
            return !zIsEmpty;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.ut.RomVersionParamHelper", "isEMUI", "java/lang/Exception", ProfileManager.VERSION);
            C0HZA.LIZLLL(e.getMessage());
            return false;
        }
    }

    public static boolean LJIIIIZZ() {
        try {
            Boolean bool = LJII;
            if (bool != null) {
                return bool.booleanValue();
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
            Boolean boolValueOf = Boolean.valueOf("harmony".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0])));
            LJII = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.RomVersionParamHelper", "ishar1os", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJIIIIZZ("", "isn't harmony");
            return false;
        }
    }

    public static String LIZJ() {
        boolean z;
        if (LJI()) {
            if (StringUtils.isEmpty(LIZLLL)) {
                LIZLLL = LIZLLL("ro.build.version.emui");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZLLL);
            sb.append("_");
            sb.append(Build.DISPLAY);
            String lowerCase = StringBuilderCache.release(sb).toLowerCase();
            if (!StringUtils.isEmpty(lowerCase)) {
                return lowerCase.toLowerCase();
            }
            return LIZ;
        }
        if (LJIIIZ()) {
            return LIZIZ();
        }
        String strLIZLLL = LIZLLL("ro.vivo.os.build.display.id");
        if (!StringUtils.isEmpty(strLIZLLL) && strLIZLLL.toLowerCase().contains("funtouch")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LIZLLL("ro.vivo.os.build.display.id"));
            sb2.append("_");
            sb2.append(LIZLLL("ro.vivo.product.version"));
            return StringBuilderCache.release(sb2).toLowerCase();
        }
        String strLIZLLL2 = LIZLLL("ro.vivo.os.build.display.id");
        if (!StringUtils.isEmpty(strLIZLLL2) && strLIZLLL2.toLowerCase().contains("origin")) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(LIZLLL("ro.vivo.os.build.display.id"));
            sb3.append("_");
            sb3.append(LIZLLL("ro.vivo.product.version"));
            return StringBuilderCache.release(sb3).toLowerCase();
        }
        if (LJIIJJI()) {
            if (LJIIJJI()) {
                String strLIZLLL3 = LIZLLL("ro.build.version.opporom");
                if (TextUtils.isEmpty(strLIZLLL3)) {
                    strLIZLLL3 = LIZLLL("ro.build.version.oplusrom");
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("coloros_");
                sb4.append(strLIZLLL3);
                sb4.append("_");
                sb4.append(Build.DISPLAY);
                return StringBuilderCache.release(sb4).toLowerCase();
            }
            return LIZ;
        }
        if (ToolUtils.isMiui()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("miui_");
            sb5.append(LIZLLL("ro.miui.ui.version.name"));
            sb5.append("_");
            sb5.append(Build.VERSION.INCREMENTAL);
            return StringBuilderCache.release(sb5).toLowerCase();
        }
        return LIZ;
    }

    public static String LIZLLL(String str) {
        return LIZIZ.LIZ(str);
    }
}
