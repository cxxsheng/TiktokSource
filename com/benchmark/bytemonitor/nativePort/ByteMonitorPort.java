package com.benchmark.bytemonitor.nativePort;

import com.GlobalProxyLancet;
import com.benchmark.bytemonitor.BatteryMonitor;

/* loaded from: classes46.dex */
public class ByteMonitorPort {
    public static volatile boolean LIZ;

    public static native void nativeInit(BatteryMonitor batteryMonitor);

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bytemonitor");
            LIZ = true;
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public static void LIZ(BatteryMonitor batteryMonitor) {
        try {
            if (LIZ) {
                nativeInit(batteryMonitor);
            }
        } catch (Exception unused) {
        }
    }
}
