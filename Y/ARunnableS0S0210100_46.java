package Y;

import X.AbstractC2206101BFt;
import X.C1298000jlz;
import X.C1BFM;
import X.C1BGL;
import X.C1BGN;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ARunnableS0S0210100_46 implements Runnable {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS0S0210100_46 aRunnableS0S0210100_46) {
        C1BGN this$0 = (C1BGN) aRunnableS0S0210100_46.l0;
        C1BGL this$1 = (C1BGL) aRunnableS0S0210100_46.l1;
        long j = aRunnableS0S0210100_46.j3;
        boolean z = aRunnableS0S0210100_46.z2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        if (Intrinsics.areEqual(this$0.a, Boolean.TRUE)) {
            Iterator it = ((ArrayList) this$1.LJI).iterator();
            while (it.hasNext()) {
                AbstractC2206101BFt abstractC2206101BFt = (AbstractC2206101BFt) it.next();
                abstractC2206101BFt.LIZLLL(new ARunnableS45S1200000_46(abstractC2206101BFt, this$1, "startMustDetect", 0));
            }
            if (!this$1.LJIIIIZZ) {
                C1BGL.LJFF(j, new ARunnableS0S0210100_46(j, this$0, this$1, z, 1));
            }
        }
    }

    public static final void run$1(ARunnableS0S0210100_46 aRunnableS0S0210100_46) {
        boolean z;
        C1BGN this$0 = (C1BGN) aRunnableS0S0210100_46.l0;
        C1BGL this$1 = (C1BGL) aRunnableS0S0210100_46.l1;
        boolean z2 = aRunnableS0S0210100_46.z2;
        long j = aRunnableS0S0210100_46.j3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        if (Intrinsics.areEqual(this$0.a, Boolean.TRUE)) {
            if (!this$1.LJIIL && (!z2 || C1BFM.LIZJ)) {
                this$1.LJIIJJI();
            }
            if (j > 0) {
                z = true;
            } else {
                z = false;
            }
            this$1.LJ("onViewAttached", z, new C1298000jlz(this$1.LIZ));
        }
    }

    public ARunnableS0S0210100_46(long j, C1BGN c1bgn, C1BGL c1bgl, boolean z, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = c1bgn;
            this.l1 = c1bgl;
            this.z2 = z;
            this.j3 = j;
            return;
        }
        this.l0 = c1bgn;
        this.l1 = c1bgl;
        this.j3 = j;
        this.z2 = z;
    }
}
