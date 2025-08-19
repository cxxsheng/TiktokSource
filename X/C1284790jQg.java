package X;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.AbsMonitor;
import com.bytedance.monitor.collector.MonitorJni;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0jQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284790jQg extends AbsMonitor {
    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LJII(int i) {
    }

    public static void LJIIIZ() {
        try {
            if (!PerfMonitorManager.soLoaded) {
                return;
            }
            MonitorJni.doEnableLock();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.AtraceMonitor", "enableLock", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final Pair<String, ?> LIZIZ() {
        String strDoDumpAtrace;
        try {
            if (!PerfMonitorManager.soLoaded) {
                return null;
            }
            String str = this.LIZ;
            if (!PerfMonitorManager.soLoaded) {
                strDoDumpAtrace = null;
            } else {
                strDoDumpAtrace = MonitorJni.doDumpAtrace();
            }
            return new Pair<>(str, strDoDumpAtrace);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.AtraceMonitor", "dumpInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public C1284790jQg(int i) {
        super(i, "atrace_event");
    }

    public final void LJIIIIZZ(long j) {
        try {
            if (!PerfMonitorManager.soLoaded) {
                return;
            }
            MonitorJni.doEnableAtrace(this.LIZJ, j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.AtraceMonitor", "enableAtrace", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final Pair<String, ?> LIZJ(long j, long j2) {
        String strDoDumpAtraceRange;
        try {
            if (!PerfMonitorManager.soLoaded) {
                return null;
            }
            String str = this.LIZ;
            if (!PerfMonitorManager.soLoaded) {
                strDoDumpAtraceRange = null;
            } else {
                strDoDumpAtraceRange = MonitorJni.doDumpAtraceRange(j, j2);
            }
            return new Pair<>(str, strDoDumpAtraceRange);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.AtraceMonitor", "dumpInfosRange", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LIZLLL(long j, long j2, long j3) {
        try {
            if (!PerfMonitorManager.soLoaded) {
                return;
            }
            if (j2 - j > 250) {
                j2 = j + 250;
            }
            MonitorJni.doDumpAtraceRangeToALog(j, j2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.AtraceMonitor", "dumpInfosToALog", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
