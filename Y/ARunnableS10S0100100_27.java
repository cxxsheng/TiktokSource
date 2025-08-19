package Y;

import X.C1263120irj;
import X.C1274830jAc;
import X.C1281840jLv;
import com.ss.android.ugc.aweme.memory.MemoryStateRig;

/* loaded from: classes21.dex */
public class ARunnableS10S0100100_27 implements Runnable {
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

    public static final void run$0(ARunnableS10S0100100_27 aRunnableS10S0100100_27) {
        ((C1274830jAc) aRunnableS10S0100100_27.l0).LJIIIIZZ = C1281840jLv.LIZ(aRunnableS10S0100100_27.j1);
    }

    public static final void run$1(ARunnableS10S0100100_27 aRunnableS10S0100100_27) {
        MemoryStateRig.LJI((C1263120irj) aRunnableS10S0100100_27.l0, aRunnableS10S0100100_27.j1 * 1000, false, MemoryStateRig.ReportType.LOOP);
    }

    public ARunnableS10S0100100_27(Object obj, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
