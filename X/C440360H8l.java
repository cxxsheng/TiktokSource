package X;

import O.O;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;

/* renamed from: X.0H8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C440360H8l {
    public static final String[] LIZ = {"samsung", "nexus", "pixel"};

    public static boolean LJI() throws IOException {
        String strLIZJ = LIZJ("ro.vivo.os.build.display.id");
        if (!TextUtils.isEmpty(strLIZJ) && strLIZJ.toLowerCase(Locale.US).contains("funtouch")) {
            return true;
        }
        return false;
    }

    public static String LIZ() {
        String strC = "";
        if (!LJ()) {
            return "";
        }
        try {
            String strLIZJ = LIZJ("ro.build.version.opporom");
            if (TextUtils.isEmpty(strLIZJ)) {
                strLIZJ = LIZJ("ro.build.version.oplusrom");
            }
            if (TextUtils.isEmpty(strLIZJ)) {
                return "";
            }
            strC = O.C("coloros__", strLIZJ, "__", Build.DISPLAY);
            return strC;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.rom", "getColorOSVersion", "java/lang/Exception", ProfileManager.VERSION);
            return strC;
        }
    }

    public static boolean LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.MANUFACTURER);
        sb.append(Build.BRAND);
        String strRelease = StringBuilderCache.release(sb);
        if (TextUtils.isEmpty(strRelease)) {
            return false;
        }
        String lowerCase = strRelease.toLowerCase(Locale.getDefault());
        if (!lowerCase.contains("360") && !lowerCase.contains("qiku")) {
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str)) {
            if (str.toLowerCase().contains("oppo") || str.toLowerCase().contains("realme")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJFF() {
        String str = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.US).contains("flyme")) {
            if (!TextUtils.isEmpty(Build.USER) && Build.USER.toLowerCase(Locale.US).equals("flyme")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJII() {
        boolean z;
        try {
            z = !TextUtils.isEmpty(LIZJ("ro.miui.ui.version.name"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.rom", "isMiUI", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("RomUtil", e);
            z = false;
        }
        if (!z) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build");
                return true;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.sho2.rom", "isMiUI", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("RomUtil", e2);
            }
        }
        return z;
    }

    public static C0H6V LIZIZ() throws IOException {
        boolean z;
        String strRelease = "";
        if (LJII()) {
            if (LJII()) {
                String strLIZJ = LIZJ("ro.miui.ui.version.name");
                if (!TextUtils.isEmpty(strLIZJ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("miui");
                    sb.append(strLIZJ);
                    sb.append("__");
                    sb.append(Build.VERSION.INCREMENTAL);
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            return new C0H6V("miui", strRelease);
        }
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str) && str.contains("HUAWEI")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!TextUtils.isEmpty(str) && str.contains("HUAWEI")) {
                String strLIZJ2 = LIZJ("ro.build.version.emui");
                if (!TextUtils.isEmpty(strLIZJ2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZJ2);
                    sb2.append("__");
                    sb2.append(Build.DISPLAY);
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
            return new C0H6V("emui", strRelease);
        }
        if (LJ()) {
            return new C0H6V("coloros", LIZ());
        }
        if (LJI()) {
            if (LJI()) {
                String strLIZJ3 = LIZJ("ro.vivo.os.build.display.id");
                if (!TextUtils.isEmpty(strLIZJ3)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("funtouch__");
                    sb3.append(strLIZJ3);
                    sb3.append("__");
                    sb3.append(LIZJ("ro.vivo.product.version"));
                    strRelease = StringBuilderCache.release(sb3);
                }
            }
            return new C0H6V("funtouch", strRelease);
        }
        if (LJFF()) {
            if (LJFF()) {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2) && str2.toLowerCase(Locale.US).contains("flyme")) {
                    strRelease = str2;
                }
            }
            return new C0H6V("flyme", strRelease);
        }
        String str3 = Build.DISPLAY;
        if (!TextUtils.isEmpty(str3) && str3.toLowerCase(Locale.US).contains("amigo")) {
            if (!TextUtils.isEmpty(str3) && str3.toLowerCase(Locale.US).contains("amigo")) {
                String strLIZJ4 = LIZJ("ro.gn.sv.version");
                if (!TextUtils.isEmpty(strLIZJ4)) {
                    strRelease = strLIZJ4;
                }
            }
            return new C0H6V("amigo", strRelease);
        }
        if (LIZLLL()) {
            if (LIZLLL()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(LIZJ("ro.build.uiversion"));
                sb4.append("__");
                sb4.append(str3);
                strRelease = StringBuilderCache.release(sb4);
            }
            return new C0H6V("360s", strRelease);
        }
        try {
            if (Arrays.asList(LIZ).contains(Build.BRAND.toLowerCase(Locale.US))) {
                return new C0H6V("primary", Build.VERSION.RELEASE);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.rom", "isPrimaryRom", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            String strLIZJ5 = LIZJ("ro.vivo.os.build.display.id");
            if (!TextUtils.isEmpty(strLIZJ5)) {
                if (strLIZJ5.contains("OriginOS")) {
                    return new C0H6V("origin_os", Build.VERSION.RELEASE);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.sho2.rom", "isOriginOS", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            String strLIZJ6 = LIZJ("ro.build.version.emui");
            if (!TextUtils.isEmpty(strLIZJ6)) {
                if (strLIZJ6.contains("Magic")) {
                    return new C0H6V("Magic", Build.VERSION.RELEASE);
                }
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.ug.leg.sho2.rom", "isMagicUI", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("RomUtil", e3);
        }
        return new C0H6V("other", Build.DISPLAY);
    }

    public static String LIZJ(String str) throws IOException {
        BufferedReader bufferedReader;
        Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec;
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getprop ");
            sb.append(str);
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb));
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                    try {
                        bufferedReader.close();
                        return line;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.rom", "gsyspro1", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e("RomUtil", e);
                        return line;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.sho2.rom", "gsyspro1", "java/lang/Throwable", ProfileManager.VERSION);
                        if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec != null) {
                            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                return "";
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.sho2.rom", "gsyspro1", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.e("RomUtil", e2);
                                return "";
                            }
                        }
                        return "";
                    } catch (Throwable th2) {
                        if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec != null) {
                            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                throw th2;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.ug.leg.sho2.rom", "gsyspro1", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.e("RomUtil", e3);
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
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = null;
        }
    }

    public static String LJIIIIZZ(String str, String str2) {
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2).matcher(str);
            if (matcher.find()) {
                return matcher.group(0);
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.rom", "parseSpecificVersion", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("RomUtil", e);
            return "";
        }
    }
}
