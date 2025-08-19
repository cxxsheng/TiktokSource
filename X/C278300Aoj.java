package X;

import android.os.SystemClock;
import com.bytedance.android.livesdk.performance.scrollstall.ScrollState;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aoj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278300Aoj {
    public int LIZ;
    public IPerformanceManager LIZIZ;
    public C278370Aoq LIZJ;
    public final C275860Akn LIZLLL;

    public C278300Aoj() {
        C275860Akn value = C275870Ako.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LIZLLL = value;
    }

    public final void LIZ(int i, int i2, long j) {
        C278370Aoq c278370Aoq;
        C278370Aoq c278370Aoq2;
        C278370Aoq c278370Aoq3;
        C278370Aoq c278370Aoq4;
        C278370Aoq c278370Aoq5;
        C278370Aoq c278370Aoq6;
        C278370Aoq c278370Aoq7;
        C278370Aoq c278370Aoq8;
        C278370Aoq c278370Aoq9;
        C278370Aoq c278370Aoq10;
        if (i == this.LIZ) {
            return;
        }
        if (i == 1) {
            C063V.LIZ(true);
            C278370Aoq c278370Aoq11 = this.LIZJ;
            if (c278370Aoq11 != null) {
                c278370Aoq11.LJIIJJI = j;
                c278370Aoq11.LJIIL = i2;
            }
            if (this.LIZLLL.LIZLLL() && (c278370Aoq10 = this.LIZJ) != null) {
                c278370Aoq10.LJII = SystemClock.uptimeMillis();
                IPerformanceManager iPerformanceManager = c278370Aoq10.LIZ;
                if (iPerformanceManager != null) {
                    iPerformanceManager.startMonitorFps(ScrollState.FULL.getValue());
                }
            }
            if (this.LIZLLL.LJ() && (c278370Aoq9 = this.LIZJ) != null) {
                c278370Aoq9.LJIIJ = SystemClock.uptimeMillis();
                IPerformanceManager iPerformanceManager2 = c278370Aoq9.LIZ;
                if (iPerformanceManager2 != null) {
                    iPerformanceManager2.startMonitorFps(ScrollState.SCROLL_FINISHED.getValue());
                }
            }
            if (this.LIZLLL.LIZIZ() && (c278370Aoq8 = this.LIZJ) != null) {
                c278370Aoq8.LJIIIIZZ = SystemClock.uptimeMillis();
                IPerformanceManager iPerformanceManager3 = c278370Aoq8.LIZ;
                if (iPerformanceManager3 != null) {
                    iPerformanceManager3.startMonitorFps(ScrollState.DRAG.getValue());
                }
            }
        } else if (i == 2) {
            if (this.LIZLLL.LIZIZ() && (c278370Aoq7 = this.LIZJ) != null) {
                c278370Aoq7.LIZIZ();
            }
            if (this.LIZLLL.LIZJ() && (c278370Aoq6 = this.LIZJ) != null) {
                c278370Aoq6.LJIIIZ = SystemClock.uptimeMillis();
                IPerformanceManager iPerformanceManager4 = c278370Aoq6.LIZ;
                if (iPerformanceManager4 != null) {
                    iPerformanceManager4.startMonitorFps(ScrollState.FLING.getValue());
                }
            }
        } else if (i == 0) {
            if (this.LIZ == 1) {
                if (this.LIZLLL.LIZIZ() && (c278370Aoq5 = this.LIZJ) != null) {
                    c278370Aoq5.LIZIZ();
                }
                if (this.LIZLLL.LJ() && (c278370Aoq4 = this.LIZJ) != null) {
                    c278370Aoq4.LIZLLL();
                }
                if (this.LIZLLL.LIZLLL() && (c278370Aoq3 = this.LIZJ) != null) {
                    c278370Aoq3.LIZJ();
                }
                C063V.LIZ(false);
            }
            if (this.LIZ == 2) {
                if (this.LIZLLL.LIZJ() && (c278370Aoq2 = this.LIZJ) != null) {
                    IPerformanceManager iPerformanceManager5 = c278370Aoq2.LIZ;
                    if (iPerformanceManager5 != null) {
                        iPerformanceManager5.stopMonitorFps(ScrollState.FLING.getValue(), c278370Aoq2.LJIILJJIL);
                    }
                    IPerformanceManager iPerformanceManager6 = c278370Aoq2.LIZ;
                    if (iPerformanceManager6 != null) {
                        iPerformanceManager6.releaseFpsMonitor(ScrollState.FLING.getValue());
                    }
                }
                if (this.LIZLLL.LIZLLL() && (c278370Aoq = this.LIZJ) != null) {
                    c278370Aoq.LIZJ();
                }
                C063V.LIZ(false);
            }
        }
        this.LIZ = i;
    }
}
