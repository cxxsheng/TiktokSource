package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.npth_repair.monitor.SignalMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0itv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264480itv {
    public static void LIZ(File file) {
        try {
            String absolutePath = new File(file, "signal_monitor.txt").getAbsolutePath();
            synchronized (C1264520itz.class) {
                if ((C1264550iu2.LIZ.LIZLLL & 4) != 0) {
                    SignalMonitor.LIZIZ().LIZ(absolutePath);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.RepairInfo", "dumpSignalMonitorInfo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
