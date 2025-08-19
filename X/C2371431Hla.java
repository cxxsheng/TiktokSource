package X;

import android.content.Context;
import android.os.BatteryManager;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.reflect.Method;

/* renamed from: X.1Hla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371431Hla {
    public static Class<?> LIZ;
    public static Class<?> LIZIZ;
    public static Method LIZJ;
    public static Method LIZLLL;
    public static Method LJ;
    public static Method LJFF;
    public static Class<?> LJI;
    public static Method LJII;

    public static int LIZ(Context context) {
        int intProperty = 0;
        if (context == null) {
            return 0;
        }
        try {
            BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");
            if (batteryManager != null) {
                intProperty = batteryManager.getIntProperty(4);
                return intProperty;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.log.dev6", "gpowcap3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return intProperty;
    }

    public static int LIZIZ(Context context) {
        if (context != null) {
            try {
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager != null) {
                    return powerManager.isPowerSaveMode() ? 1 : 0;
                }
                return -1;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.dev6", "ispowsamod1", "java/lang/Exception", ProfileManager.VERSION);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d("DeviceMonitorUtils", "isPowerSaveMode:" + e);
                    return -1;
                }
                return -1;
            }
        }
        return -1;
    }
}
