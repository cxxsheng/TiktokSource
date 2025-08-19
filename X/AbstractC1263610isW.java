package X;

import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0isW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1263610isW {
    public static String TAG = "sysmonitor";
    public static boolean isLoad;
    public static boolean printHookLog;

    public static void enablePrintHookLog() {
        printHookLog = true;
    }

    public void print(String str) {
    }

    public void start(int i, String str) {
    }

    public void stop() {
    }

    public static synchronized boolean loadLibrary() {
        if (isLoad) {
            return true;
        }
        try {
            ByteHook.ConfigBuilder configBuilder = new ByteHook.ConfigBuilder();
            configBuilder.LIZIZ = ByteHook.Mode.AUTOMATIC.getValue();
            configBuilder.LIZJ = printHookLog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ByteHookLancet_init(configBuilder.build());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("sysmonitor");
            isLoad = true;
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sysmonitor.monitors.bas12", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
