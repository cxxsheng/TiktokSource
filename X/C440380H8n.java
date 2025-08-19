package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;

/* renamed from: X.0H8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440380H8n {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static String LIZJ;
    public static Method LIZLLL;

    public static boolean LIZIZ() {
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                LIZ = true;
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.uti.rom4", "ismiu", "java/lang/Exception", ProfileManager.VERSION);
        }
        return LIZ;
    }

    public static String LIZ(String str) {
        String str2;
        String line = "";
        BufferedReader bufferedReader = null;
        try {
            if (LIZLLL == null) {
                LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class);
            }
            str2 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL, null, new Object[]{str});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.uti.rom4", "getSystemPropertyByReflect", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            str2 = "";
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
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
                processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                IOUtils.closeQuietly(bufferedReader2);
                return line;
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.apm6.uti.rom4", "gsyspro1", "java/lang/Throwable", ProfileManager.VERSION);
                    return line;
                } finally {
                    IOUtils.closeQuietly(bufferedReader);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
