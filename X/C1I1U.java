package X;

import android.os.Build;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.ss.android.ugc.aweme.legoImp.task.block.BlockCheckFilterAB;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.1I1U, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I1U {
    public static volatile C1I1U LJIIIZ;
    public volatile int LIZJ;
    public boolean LIZLLL;
    public volatile boolean LJ;
    public int LJII;
    public long LJIIIIZZ;
    public int LJFF = 60;
    public float LJI = 17.0f;
    public final C2380631I1a LIZ = new C2380631I1a();
    public final C2372431HnC LIZIZ = new C2372431HnC();

    public static C1I1U LIZJ() {
        if (LJIIIZ == null) {
            synchronized (C1I1U.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new C1I1U();
                }
            }
        }
        return LJIIIZ;
    }

    public final void LIZ() {
        if (this.LJ) {
            return;
        }
        this.LIZLLL = ((Boolean) BlockCheckFilterAB.LIZ.getValue()).booleanValue();
        synchronized (C1I1U.class) {
            this.LJ = true;
            MainThreadMonitor.LJJII.LJJI = new C1I1V(this);
        }
    }

    public final void LIZIZ() {
        if (this.LIZJ != 0 || Build.VERSION.SDK_INT < 24) {
            return;
        }
        int i = C1289940jYz.LIZIZ;
        float f = C1289940jYz.LIZ;
        synchronized (C1I1U.class) {
            if (this.LIZJ != 0) {
                return;
            }
            this.LJFF = i;
            this.LJI = f;
            if (f <= 0.0f || i < 0) {
                this.LIZJ = -1;
            } else {
                C1268590j0Y c1268590j0YLIZ = C1268590j0Y.LIZ();
                if (!c1268590j0YLIZ.LIZLLL) {
                    c1268590j0YLIZ.LIZLLL = true;
                    ThreadMethodProxy.start(c1268590j0YLIZ.LIZ);
                }
                this.LIZJ = 1;
            }
        }
    }
}
