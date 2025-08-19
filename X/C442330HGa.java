package X;

import android.os.Build;
import android.os.SystemProperties;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: X.0HGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442330HGa {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final C442340HGb LIZJ = new AbstractC442360HGd<Boolean>() { // from class: X.0HGb
        @Override // X.AbstractC442360HGd
        public final Boolean LIZ(Object[] objArr) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
                return Boolean.valueOf("harmony".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0])));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dev4.ut.RomUtils$1", "c", "java/lang/Throwable", ProfileManager.VERSION);
                return Boolean.FALSE;
            }
        }
    };

    public static boolean LJII() {
        return LIZJ.LIZIZ(new Object[0]).booleanValue();
    }

    public static String LIZJ() {
        if ((C0HUB.LIZ & 2) == 2) {
            String strLIZ = C442350HGc.LIZ();
            if (TextUtils.isEmpty(strLIZ)) {
                String strLIZ2 = LIZ();
                C442350HGc.LIZIZ(strLIZ2);
                return strLIZ2;
            }
            return strLIZ;
        }
        return LIZ();
    }

    public static boolean LJFF() {
        if (!"oppo".equalsIgnoreCase(Build.MANUFACTURER)) {
            String str = Build.BRAND;
            if (!"oppo".equalsIgnoreCase(str) && !"realme".equalsIgnoreCase(str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static String LIZIZ() throws IOException {
        String strLIZLLL = LIZLLL("ro.build.version.emui");
        if (strLIZLLL != null) {
            if (strLIZLLL.toLowerCase().contains("emotionui") || strLIZLLL.toLowerCase().contains("magicui")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZLLL);
                sb.append("_");
                sb.append(Build.DISPLAY);
                return StringBuilderCache.release(sb);
            }
            return "";
        }
        return "";
    }

    public static boolean LJI() {
        String str = Build.DISPLAY;
        if (StringUtils.isEmpty(str) || !str.contains("Flyme")) {
            if (!StringUtils.isEmpty(Build.USER) && Build.USER.equals("flyme")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("honor")) {
            String str2 = Build.MANUFACTURER;
            if ((TextUtils.isEmpty(str2) || !str2.toLowerCase().startsWith("honor")) && !"HONOR".equalsIgnoreCase(str2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LJIIIZ() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("huawei")) {
            String str2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith("huawei")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJIIJ() {
        if (!LIZIZ) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                    LIZ = true;
                    LIZIZ = true;
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.ut.rom4", "ismiu", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZIZ = true;
        }
        return LIZ;
    }

    public static boolean LJ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            String str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"ro.build.version.emui"});
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Honor# oldHonor device, version is");
                sb.append(str);
                C21655719iK.LIZ(StringBuilderCache.release(sb));
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ut.rom4", "hasHWVersion", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Honor# ");
            sb2.append(e.getMessage());
            C21655719iK.LIZIZ(StringBuilderCache.release(sb2), e);
        }
        return false;
    }

    public static String LIZ() {
        String strRelease;
        boolean z;
        boolean z2;
        try {
            strRelease = "";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.ut.rom4", "com_ss_android_deviceregister_utils_RomUtils__getRomInfo$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (LJIIJ()) {
            if (!LJIIJ()) {
                return "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("miui_");
            sb.append(LIZLLL("ro.miui.ui.version.name"));
            sb.append("_");
            sb.append(Build.VERSION.INCREMENTAL);
            return StringBuilderCache.release(sb);
        }
        if (LJI()) {
            String str = Build.DISPLAY;
            if (str == null || !str.toLowerCase().contains("flyme")) {
                return "";
            }
            return str;
        }
        if (LJFF()) {
            if (!LJFF()) {
                return "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("coloros_");
            sb2.append(LIZLLL("ro.build.version.opporom"));
            sb2.append("_");
            sb2.append(Build.DISPLAY);
            return StringBuilderCache.release(sb2);
        }
        String strLIZIZ = LIZIZ();
        if (!TextUtils.isEmpty(strLIZIZ)) {
            return strLIZIZ;
        }
        boolean z3 = false;
        try {
            z = !TextUtils.isEmpty((String) C0H94.LIZ("ro.vivo.os.build.display.id"));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.dev4.ut.rom4", "isVIVO", "java/lang/Throwable", ProfileManager.VERSION);
            z = false;
        }
        if (z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C0H94.LIZ("ro.vivo.os.build.display.id"));
            sb3.append("_");
            sb3.append(C0H94.LIZ("ro.vivo.product.version"));
            return StringBuilderCache.release(sb3);
        }
        String str2 = Build.DISPLAY;
        if (!StringUtils.isEmpty(str2) && str2.toLowerCase().contains("amigo")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str2);
            sb4.append("_");
            sb4.append(LIZLLL("ro.gn.sv.version"));
            return StringBuilderCache.release(sb4);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(Build.MANUFACTURER);
        sb5.append(Build.BRAND);
        String strRelease2 = StringBuilderCache.release(sb5);
        if (!TextUtils.isEmpty(strRelease2)) {
            String lowerCase = strRelease2.toLowerCase();
            if (lowerCase.contains("360") || lowerCase.contains("qiku")) {
                z3 = true;
            }
        }
        if (z3) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(LIZLLL("ro.build.uiversion"));
            sb6.append("_");
            sb6.append(str2);
            return StringBuilderCache.release(sb6);
        }
        if (true ^ StringUtils.isEmpty(LIZLLL("ro.letv.release.version"))) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("eui_");
            sb7.append(LIZLLL("ro.letv.release.version"));
            sb7.append("_");
            sb7.append(str2);
            strRelease = StringBuilderCache.release(sb7);
        }
        if (!TextUtils.isEmpty(strRelease)) {
            return strRelease;
        }
        return Build.DISPLAY;
    }

    public static String LIZLLL(String str) throws IOException {
        BufferedReader bufferedReader;
        if (Build.VERSION.SDK_INT <= 23) {
            return SystemProperties.get(str);
        }
        String line = "";
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getprop ");
            sb.append(str);
            Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb));
            bufferedReader = new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream()), 1024);
            try {
                line = bufferedReader.readLine();
                processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                try {
                    bufferedReader.close();
                    return line;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.ut.rom4", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                    C21655719iK.LIZIZ("Exception while closing InputStream", e);
                    return line;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.dev4.ut.rom4", "gsyspro1", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Unable to read sysprop ");
                    sb2.append(str);
                    C21655719iK.LIZIZ(StringBuilderCache.release(sb2), th);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            return line;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.ut.rom4", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                            C21655719iK.LIZIZ("Exception while closing InputStream", e2);
                            return line;
                        }
                    }
                    return line;
                } catch (Throwable th2) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            throw th2;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.dev4.ut.rom4", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                            C21655719iK.LIZIZ("Exception while closing InputStream", e3);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }
}
