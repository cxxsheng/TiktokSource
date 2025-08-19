package X;

import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0jNH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282680jNH {
    public static double LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jDumpAppCPUTime = PerfMonitorManager.getInstance().dumpAppCPUTime();
        try {
            Thread.sleep(360L);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.cpu5.exc8.CpuLoadCollector", "collectSpeed", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
        return (((PerfMonitorManager.getInstance().dumpAppCPUTime() - jDumpAppCPUTime) * 1000.0d) / (System.currentTimeMillis() - jCurrentTimeMillis)) / CommonMonitorUtil.getScClkTck(100L);
    }
}
