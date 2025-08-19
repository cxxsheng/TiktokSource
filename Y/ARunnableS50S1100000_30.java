package Y;

import X.C1451060nkr;
import X.C1478810oTc;
import X.C1480470oWI;

/* loaded from: classes25.dex */
public class ARunnableS50S1100000_30 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static final void run$0(ARunnableS50S1100000_30 aRunnableS50S1100000_30) {
        C1451060nkr c1451060nkr = (C1451060nkr) aRunnableS50S1100000_30.l1;
        C1478810oTc.LIZIZ(c1451060nkr.c, aRunnableS50S1100000_30.s0);
    }

    public static final void run$1(ARunnableS50S1100000_30 aRunnableS50S1100000_30) {
        C1480470oWI c1480470oWI = (C1480470oWI) aRunnableS50S1100000_30.l1;
        c1480470oWI.getViewInterface().showToast(aRunnableS50S1100000_30.s0);
    }

    public ARunnableS50S1100000_30(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
