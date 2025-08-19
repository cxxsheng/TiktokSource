package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.MonitorJni;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jU0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286850jU0 implements InterfaceC1286960jUB {
    public long LIZ;
    public long LIZIZ;
    public volatile boolean LIZJ;

    @Override // X.InterfaceC1286960jUB
    public final long LIZIZ() {
        return 0L;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LIZJ() {
        return 0L;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LIZLLL() {
        return 0L;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LJ() {
        return 0L;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LJIIIIZZ() {
        return 0L;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LJFF() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1286960jUB
    public final long LJII() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1286960jUB
    public final long getTotalBytes() {
        return LJI() + 0;
    }

    @Override // X.InterfaceC1286960jUB
    public final void init() throws Exception {
        LJIIIZ(this.LIZJ);
    }

    @Override // X.InterfaceC1286960jUB
    public final long LJI() throws Exception {
        LJIIIZ(this.LIZJ);
        return this.LIZIZ + this.LIZ;
    }

    @Override // X.InterfaceC1286960jUB
    public final void LIZ(final boolean z) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jUI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                this.b.LJIIIZ(z);
                this.b.LIZJ = z;
            }
        });
    }

    public final void LJIIIZ(boolean z) throws Exception {
        long jFetchTrafficStats;
        if (PerfMonitorManager.isSoLoaded()) {
            try {
                boolean zLIZ = C464340I2r.LIZ(512);
                if (C464340I2r.LIZ(256) || zLIZ) {
                    jFetchTrafficStats = MonitorJni.fetchTrafficStats(true);
                } else {
                    jFetchTrafficStats = 0;
                }
                if (!z) {
                    this.LIZ += jFetchTrafficStats;
                } else {
                    this.LIZIZ += jFetchTrafficStats;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.stat.SocketHookTrafficStatisticsImpl", "updateNetData", "java/lang/Exception", ProfileManager.VERSION);
                if (!ApmContext.isDebugMode()) {
                    EnsureManager.ensureNotReachHere(e, "apm_traffic");
                    return;
                }
                throw e;
            }
        }
    }
}
