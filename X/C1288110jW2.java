package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.UUID;

/* renamed from: X.0jW2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288110jW2 {
    public static AbstractC1288080jVz LIZ;

    public static String LIZIZ() {
        try {
            String string = UUID.randomUUID().toString();
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            return "0000-1111-2222-3333-4444";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.gen.RomInfoHelper", "getRandomDeviceId", "java/lang/Throwable", ProfileManager.VERSION);
            return "0000-1111-2222-3333-4444";
        }
    }

    public static AbstractC1288080jVz LIZ() {
        C1288120jW3 c1288120jW3 = new C1288120jW3();
        if (!TextUtils.isEmpty(c1288120jW3.LIZIZ)) {
            String lowerCase = c1288120jW3.LIZIZ.toLowerCase(AbstractC1288080jVz.LIZ);
            if (lowerCase.startsWith("emotionui") || lowerCase.startsWith("magicui")) {
                return c1288120jW3;
            }
        }
        try {
            String str = Build.BRAND;
            if (!TextUtils.isEmpty(str)) {
                if (str.toLowerCase(AbstractC1288080jVz.LIZ).startsWith("huawei")) {
                    return c1288120jW3;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.gen.RomInfoHelper$Emui", "identify", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            String str2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str2)) {
                if (str2.toLowerCase(AbstractC1288080jVz.LIZ).startsWith("huawei")) {
                    return c1288120jW3;
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cr.gen.RomInfoHelper$Emui", "identify", "java/lang/Throwable", ProfileManager.VERSION);
        }
        AbstractC1288080jVz abstractC1288080jVz = new AbstractC1288080jVz() { // from class: X.0jW0
            public final String LIZIZ = C1288110jW2.LIZJ("ro.miui.ui.version.name");

            @Override // X.AbstractC1288080jVz
            public final String LIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("miui_");
                sb.append(this.LIZIZ);
                sb.append("_");
                sb.append(Build.VERSION.INCREMENTAL);
                return StringBuilderCache.release(sb);
            }
        };
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build");
            return abstractC1288080jVz;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.cr.gen.RomInfoHelper", "findClassByName", "java/lang/Throwable", ProfileManager.VERSION);
            C1288160jW7 c1288160jW7 = new C1288160jW7();
            if (!TextUtils.isEmpty(c1288160jW7.LIZIZ) && c1288160jW7.LIZIZ.toLowerCase(AbstractC1288080jVz.LIZ).contains("funtouch")) {
                return c1288160jW7;
            }
            AbstractC1288080jVz abstractC1288080jVz2 = new AbstractC1288080jVz() { // from class: X.0jW1
                public final String LIZIZ = C1288110jW2.LIZJ("ro.build.version.opporom");

                @Override // X.AbstractC1288080jVz
                public final String LIZ() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("coloros_");
                    sb.append(this.LIZIZ);
                    sb.append("_");
                    sb.append(Build.DISPLAY);
                    return StringBuilderCache.release(sb);
                }
            };
            String str3 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str3) && str3.toLowerCase(AbstractC1288080jVz.LIZ).contains("oppo")) {
                return abstractC1288080jVz2;
            }
            AbstractC1288080jVz abstractC1288080jVz3 = new AbstractC1288080jVz() { // from class: X.0jW8
            };
            String str4 = Build.DISPLAY;
            if (!TextUtils.isEmpty(str4) && str4.toLowerCase(AbstractC1288080jVz.LIZ).contains("flyme")) {
                return abstractC1288080jVz3;
            }
            if (!TextUtils.isEmpty(Build.USER) && Build.USER.equals("flyme")) {
                return abstractC1288080jVz3;
            }
            C1288130jW4 c1288130jW4 = new C1288130jW4();
            if (!TextUtils.isEmpty(c1288130jW4.LIZIZ)) {
                return c1288130jW4;
            }
            AbstractC1288080jVz abstractC1288080jVz4 = new AbstractC1288080jVz() { // from class: X.0jW9
            };
            StringBuilder sb = StringBuilderCache.get();
            String str5 = Build.BRAND;
            sb.append(str5);
            sb.append(str3);
            String strRelease = StringBuilderCache.release(sb);
            if (!TextUtils.isEmpty(strRelease) && strRelease.toLowerCase(AbstractC1288080jVz.LIZ).contains("sony")) {
                return abstractC1288080jVz4;
            }
            AbstractC1288080jVz abstractC1288080jVz5 = new AbstractC1288080jVz() { // from class: X.0jW5
                public final String LIZIZ = C1288110jW2.LIZJ("ro.gn.sv.version");

                @Override // X.AbstractC1288080jVz
                public final String LIZ() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(Build.DISPLAY);
                    sb2.append("_");
                    sb2.append(this.LIZIZ);
                    return StringBuilderCache.release(sb2);
                }
            };
            if (!TextUtils.isEmpty(str4) && str4.toLowerCase(AbstractC1288080jVz.LIZ).contains("amigo")) {
                return abstractC1288080jVz5;
            }
            AbstractC1288080jVz abstractC1288080jVz6 = new AbstractC1288080jVz() { // from class: X.0jW6
                public final String LIZIZ = C1288110jW2.LIZJ("ro.build.uiversion");

                @Override // X.AbstractC1288080jVz
                public final String LIZ() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LIZIZ);
                    sb2.append("_");
                    sb2.append(Build.DISPLAY);
                    return StringBuilderCache.release(sb2);
                }
            };
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str3);
            sb2.append(str5);
            String strRelease2 = StringBuilderCache.release(sb2);
            if (!TextUtils.isEmpty(strRelease2)) {
                String lowerCase2 = strRelease2.toLowerCase(AbstractC1288080jVz.LIZ);
                if (lowerCase2.contains("360") || lowerCase2.contains("qiku")) {
                    return abstractC1288080jVz6;
                }
            }
            return new AbstractC1288080jVz() { // from class: X.0jWA
            };
        }
    }

    public static String LIZJ(String str) {
        BufferedReader bufferedReader = null;
        String line = "";
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class, String.class), null, new Object[]{str, ""});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.gen.RomInfoHelper", "gsyspro1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getprop ");
            sb.append(str);
            Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb));
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream()), 1024);
            try {
                line = bufferedReader2.readLine();
                try {
                    processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                    C1265480ivX.LIZ(bufferedReader2);
                    return line;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.cr.gen.RomInfoHelper", "gsyspro1", "java/lang/Throwable", ProfileManager.VERSION);
                        return line;
                    } finally {
                        C1265480ivX.LIZ(bufferedReader);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
