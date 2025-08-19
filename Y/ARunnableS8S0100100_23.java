package Y;

import X.C1008660cFJ;
import X.C1B2O;
import com.ss.android.ugc.aweme.common.MobClickHelper;

/* loaded from: classes17.dex */
public class ARunnableS8S0100100_23 implements Runnable {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static final void run$0(ARunnableS8S0100100_23 aRunnableS8S0100100_23) {
        C1B2O c1b2o = (C1B2O) aRunnableS8S0100100_23.l0;
        long j = aRunnableS8S0100100_23.j1;
        MobClickHelper.onEvent(c1b2o.getContext(), "stay_time", c1b2o.d, j, 0L);
        c1b2o.vV(j);
    }

    public static final void run$1(ARunnableS8S0100100_23 aRunnableS8S0100100_23) {
        C1008660cFJ c1008660cFJ = (C1008660cFJ) aRunnableS8S0100100_23.l0;
        long j = aRunnableS8S0100100_23.j1;
        MobClickHelper.onEvent(c1008660cFJ.getContext(), "stay_time", c1008660cFJ.d, j, 0L);
        c1008660cFJ.vV(j);
    }

    public ARunnableS8S0100100_23(Object obj, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
