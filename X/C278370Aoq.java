package X;

import android.os.SystemClock;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.performance.scrollstall.ScrollState;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Aoq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278370Aoq {
    public final IPerformanceManager LIZ;
    public final C278380Aor LIZIZ = new C278380Aor();
    public final C278380Aor LIZJ = new C278380Aor();
    public final C278380Aor LIZLLL = new C278380Aor();
    public final C278380Aor LJ = new C278380Aor();
    public final IHostPerformanceMonitor LJFF = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ.LIZJ();
    public final ExecutorService LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new SimpleThreadFactory("scroll_stall_thread"));
    public long LJII = -1;
    public long LJIIIIZZ = -1;
    public long LJIIIZ = -1;
    public long LJIIJ = -1;
    public long LJIIJJI = -1;
    public int LJIIL = -1;
    public final C278330Aom LJIILIIL = new InterfaceC935650aLY() { // from class: X.0Aom
        @Override // X.InterfaceC935650aLY
        public final void LIZ(int i, long j, long j2) {
        }

        @Override // X.InterfaceC935650aLY
        public final void LIZIZ(final double d, final JSONObject jSONObject) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            final C278370Aoq c278370Aoq = this.LIZ;
            final long j = jUptimeMillis - c278370Aoq.LJIIIIZZ;
            c278370Aoq.LJI.submit(new Runnable() { // from class: X.0Aos
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    C278380Aor c278380Aor = c278370Aoq.LIZIZ;
                    ScrollState scrollState = ScrollState.DRAG;
                    c278380Aor.getClass();
                    Intrinsics.checkNotNullParameter(scrollState, "scrollState");
                    c278380Aor.LIZ = scrollState.getValue();
                    C278370Aoq c278370Aoq2 = c278370Aoq;
                    c278370Aoq2.LIZIZ.LIZ(c278370Aoq2.LJFF.getCpuRate());
                    C278370Aoq c278370Aoq3 = c278370Aoq;
                    c278370Aoq3.LIZIZ.LJIIZILJ = c278370Aoq3.LJFF.getGpuUsage();
                    c278370Aoq.LIZIZ.LIZJ(d, jSONObject);
                    c278370Aoq.LIZIZ.LIZIZ(j);
                    c278370Aoq.LIZ(scrollState);
                }
            });
        }
    };
    public final C278320Aol LJIILJJIL = new InterfaceC935650aLY() { // from class: X.0Aol
        @Override // X.InterfaceC935650aLY
        public final void LIZ(int i, long j, long j2) {
        }

        @Override // X.InterfaceC935650aLY
        public final void LIZIZ(final double d, final JSONObject jSONObject) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            final C278370Aoq c278370Aoq = this.LIZ;
            final long j = jUptimeMillis - c278370Aoq.LJIIIZ;
            c278370Aoq.LJI.submit(new Runnable() { // from class: X.0Aot
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    C278380Aor c278380Aor = c278370Aoq.LIZJ;
                    ScrollState scrollState = ScrollState.FLING;
                    c278380Aor.getClass();
                    Intrinsics.checkNotNullParameter(scrollState, "scrollState");
                    c278380Aor.LIZ = scrollState.getValue();
                    C278370Aoq c278370Aoq2 = c278370Aoq;
                    c278370Aoq2.LIZJ.LIZ(c278370Aoq2.LJFF.getCpuRate());
                    C278370Aoq c278370Aoq3 = c278370Aoq;
                    c278370Aoq3.LIZJ.LJIIZILJ = c278370Aoq3.LJFF.getGpuUsage();
                    c278370Aoq.LIZJ.LIZJ(d, jSONObject);
                    c278370Aoq.LIZJ.LIZIZ(j);
                    c278370Aoq.LIZ(scrollState);
                }
            });
        }
    };
    public final C278340Aon LJIILL = new InterfaceC935650aLY() { // from class: X.0Aon
        @Override // X.InterfaceC935650aLY
        public final void LIZ(int i, long j, long j2) {
        }

        @Override // X.InterfaceC935650aLY
        public final void LIZIZ(final double d, final JSONObject jSONObject) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            final C278370Aoq c278370Aoq = this.LIZ;
            final long j = jUptimeMillis - c278370Aoq.LJII;
            c278370Aoq.LJI.submit(new Runnable() { // from class: X.0Aou
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    C278380Aor c278380Aor = c278370Aoq.LIZLLL;
                    ScrollState scrollState = ScrollState.FULL;
                    c278380Aor.getClass();
                    Intrinsics.checkNotNullParameter(scrollState, "scrollState");
                    c278380Aor.LIZ = scrollState.getValue();
                    C278370Aoq c278370Aoq2 = c278370Aoq;
                    c278370Aoq2.LIZLLL.LIZ(c278370Aoq2.LJFF.getCpuRate());
                    C278370Aoq c278370Aoq3 = c278370Aoq;
                    c278370Aoq3.LIZLLL.LJIIZILJ = c278370Aoq3.LJFF.getGpuUsage();
                    c278370Aoq.LIZLLL.LIZJ(d, jSONObject);
                    c278370Aoq.LIZLLL.LIZIZ(j);
                    c278370Aoq.LIZ(scrollState);
                }
            });
        }
    };
    public final C278350Aoo LJIILLIIL = new InterfaceC935650aLY() { // from class: X.0Aoo
        @Override // X.InterfaceC935650aLY
        public final void LIZ(int i, long j, long j2) {
        }

        @Override // X.InterfaceC935650aLY
        public final void LIZIZ(final double d, final JSONObject jSONObject) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            final C278370Aoq c278370Aoq = this.LIZ;
            final long j = jUptimeMillis - c278370Aoq.LJIIJ;
            c278370Aoq.LJI.submit(new Runnable() { // from class: X.0Aov
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    C278380Aor c278380Aor = c278370Aoq.LJ;
                    ScrollState scrollState = ScrollState.SCROLL_FINISHED;
                    c278380Aor.getClass();
                    Intrinsics.checkNotNullParameter(scrollState, "scrollState");
                    c278380Aor.LIZ = scrollState.getValue();
                    C278370Aoq c278370Aoq2 = c278370Aoq;
                    c278370Aoq2.LJ.LIZ(c278370Aoq2.LJFF.getCpuRate());
                    C278370Aoq c278370Aoq3 = c278370Aoq;
                    c278370Aoq3.LJ.LJIIZILJ = c278370Aoq3.LJFF.getGpuUsage();
                    c278370Aoq.LJ.LIZJ(d, jSONObject);
                    c278370Aoq.LJ.LIZIZ(j);
                    c278370Aoq.LIZ(scrollState);
                }
            });
        }
    };

    public final void LIZIZ() {
        IPerformanceManager iPerformanceManager = this.LIZ;
        if (iPerformanceManager != null) {
            iPerformanceManager.stopMonitorFps(ScrollState.DRAG.getValue(), this.LJIILIIL);
        }
        IPerformanceManager iPerformanceManager2 = this.LIZ;
        if (iPerformanceManager2 != null) {
            iPerformanceManager2.releaseFpsMonitor(ScrollState.DRAG.getValue());
        }
    }

    public final void LIZJ() {
        IPerformanceManager iPerformanceManager = this.LIZ;
        if (iPerformanceManager != null) {
            iPerformanceManager.stopMonitorFps(ScrollState.FULL.getValue(), this.LJIILL);
        }
        IPerformanceManager iPerformanceManager2 = this.LIZ;
        if (iPerformanceManager2 != null) {
            iPerformanceManager2.releaseFpsMonitor(ScrollState.FULL.getValue());
        }
    }

    public final void LIZLLL() {
        try {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0Aop
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    IPerformanceManager iPerformanceManager = this.a.LIZ;
                    if (iPerformanceManager != null) {
                        iPerformanceManager.stopMonitorFps(ScrollState.SCROLL_FINISHED.getValue(), this.a.LJIILLIIL);
                    }
                    IPerformanceManager iPerformanceManager2 = this.a.LIZ;
                    if (iPerformanceManager2 != null) {
                        iPerformanceManager2.releaseFpsMonitor(ScrollState.SCROLL_FINISHED.getValue());
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pe.scr61.liv752", "stoscr1fin1mo", "java/lang/Throwable", ProfileManager.VERSION);
            IPerformanceManager iPerformanceManager = this.LIZ;
            if (iPerformanceManager != null) {
                iPerformanceManager.stopMonitorFps(ScrollState.SCROLL_FINISHED.getValue(), this.LJIILLIIL);
            }
            IPerformanceManager iPerformanceManager2 = this.LIZ;
            if (iPerformanceManager2 != null) {
                iPerformanceManager2.releaseFpsMonitor(ScrollState.SCROLL_FINISHED.getValue());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Aom] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Aol] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Aon] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Aoo] */
    public C278370Aoq(IPerformanceManager iPerformanceManager) {
        this.LIZ = iPerformanceManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdk.performance.scrollstall.ScrollState r11) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C278370Aoq.LIZ(com.bytedance.android.livesdk.performance.scrollstall.ScrollState):void");
    }
}
