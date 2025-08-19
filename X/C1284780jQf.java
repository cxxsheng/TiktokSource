package X;

import android.system.Os;
import android.system.OsConstants;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.AbsMonitor;
import com.bytedance.monitor.collector.MonitorJni;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.monitor.util.thread.AsyncTaskType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0jQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284780jQf extends AbsMonitor {
    public int LJFF;
    public boolean LJI;
    public final C1284890jQq LJII;

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LIZ() {
        this.LIZIZ = -1;
        try {
            if (!PerfMonitorManager.soLoaded) {
                return;
            }
            MonitorJni.doDestroy();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.ProcMonitor", "des", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final synchronized Pair<String, String> LIZIZ() {
        try {
            if (!PerfMonitorManager.soLoaded) {
                return null;
            }
            return new Pair<>(this.LIZ, MonitorJni.getProcInfos());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.ProcMonitor", "dumpInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LJFF() {
        this.LIZIZ = 1;
        try {
            if (!PerfMonitorManager.soLoaded) {
                return;
            }
            C1284900jQr c1284900jQr = this.LJ;
            if (c1284900jQr != null) {
                c1284900jQr.LJIIIZ(this.LJII);
            }
            MonitorJni.doStop();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.ProcMonitor", "sto", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LJ() {
        super.LJ();
        try {
            if (!PerfMonitorManager.soLoaded) {
                return;
            }
            boolean z = this.LJI;
            if (z) {
                this.LJFF = 5000;
            } else {
                this.LJFF = 1000;
            }
            MonitorJni.keepProcHyperOpen(z);
            MonitorJni.doStart();
            C1284900jQr c1284900jQr = this.LJ;
            if (c1284900jQr != null) {
                C1284890jQq c1284890jQq = this.LJII;
                long j = this.LJFF;
                if (c1284890jQq != null) {
                    try {
                        C460230HuU c460230HuULIZIZ = c1284900jQr.LIZIZ(c1284890jQq);
                        c460230HuULIZIZ.LIZ(c1284890jQq);
                        c460230HuULIZIZ.LIZJ(c460230HuULIZIZ.scheduleWithFixedDelay(c1284890jQq, 0L, j, TimeUnit.MILLISECONDS), c1284890jQq.hashCode(), true);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.mon.uti.thr2.AsyncTaskManager", "scheduleWithFixedDelay", "java/lang/Throwable", ProfileManager.VERSION);
                        c1284900jQr.LIZ(th, "Apm-Async-task-removeTask");
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.mon.collector.ProcMonitor", "st", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C1284780jQf(int i) {
        super(i, "proc_monitor");
        this.LJFF = 1000;
        this.LJI = true;
        this.LJII = new C1284890jQq(AsyncTaskType.LIGHT_WEIGHT, new Runnable() { // from class: X.0jR0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.a) {
                    try {
                    } finally {
                    }
                    if (!PerfMonitorManager.soLoaded) {
                        return;
                    }
                    MonitorJni.doCollect();
                }
            }
        }, "collect-proc");
    }

    public static long LJIIIIZZ(int i) {
        try {
            if (!PerfMonitorManager.soLoaded) {
                return -1L;
            }
            long jDoGetCpuTime = MonitorJni.doGetCpuTime(i);
            if (C1286620jTd.LIZIZ == -1) {
                long jSysconf = C1286620jTd.LIZ;
                if (jSysconf <= 0) {
                    jSysconf = Os.sysconf(OsConstants._SC_CLK_TCK);
                    if (jSysconf <= 0) {
                        jSysconf = 100;
                    }
                    C1286620jTd.LIZ = jSysconf;
                }
                C1286620jTd.LIZIZ = 1000 / jSysconf;
            }
            return jDoGetCpuTime * C1286620jTd.LIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.ProcMonitor", "getCpuTime", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LJII(int i) {
        try {
            if (!PerfMonitorManager.soLoaded) {
                return;
            }
            LJFF();
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        this.LJFF = 1000;
                        MonitorJni.setBufferSize(400);
                    }
                } else {
                    this.LJFF = 1000;
                    MonitorJni.setBufferSize(CameraPositionSearchWaitTime.DEFAULT);
                }
                LJ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.ProcMonitor", "ucon", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final synchronized Pair<String, String> LIZJ(long j, long j2) {
        try {
            if (!PerfMonitorManager.soLoaded) {
                return null;
            }
            return new Pair<>(this.LIZ, MonitorJni.getProcInfoTimeRange(j, j2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.ProcMonitor", "dumpInfosRange", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LIZLLL(long j, long j2, long j3) {
        try {
            if (PerfMonitorManager.soLoaded && !this.LJI) {
                MonitorJni.dumpProcInfoTimeRangeToALog(j - j3, j2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.ProcMonitor", "dumpInfosToALog", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
