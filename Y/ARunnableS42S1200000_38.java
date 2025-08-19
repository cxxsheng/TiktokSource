package Y;

import X.C19358710hi;
import X.C19460310y6;
import X.CallableC19358610hh;
import java.util.Map;

/* loaded from: classes33.dex */
public class ARunnableS42S1200000_38 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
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

    public static final void run$0(ARunnableS42S1200000_38 aRunnableS42S1200000_38) {
        CallableC19358610hh callableC19358610hh = (CallableC19358610hh) aRunnableS42S1200000_38.l1;
        C19358710hi c19358710hi = (C19358710hi) aRunnableS42S1200000_38.l2;
        String str = aRunnableS42S1200000_38.s0;
        callableC19358610hh.getClass();
        Map<Integer, String> map = C19460310y6.LIZ;
        String str2 = c19358710hi.LIZ;
        int i = callableC19358610hh.c.b.d;
        if (i == -1) {
            i = c19358710hi.LJIIJJI;
        }
        C19460310y6.LJIILL(i, c19358710hi.LIZLLL, str2, c19358710hi.LJI, str);
    }

    public static final void run$1(ARunnableS42S1200000_38 aRunnableS42S1200000_38) {
        CallableC19358610hh callableC19358610hh = (CallableC19358610hh) aRunnableS42S1200000_38.l1;
        C19358710hi c19358710hi = (C19358710hi) aRunnableS42S1200000_38.l2;
        String str = aRunnableS42S1200000_38.s0;
        callableC19358610hh.getClass();
        Map<Integer, String> map = C19460310y6.LIZ;
        String str2 = c19358710hi.LIZ;
        int i = callableC19358610hh.c.b.d;
        if (i == -1) {
            i = c19358710hi.LJIIJJI;
        }
        C19460310y6.LJIILL(i, c19358710hi.LIZLLL, str2, c19358710hi.LJI, str);
    }

    public ARunnableS42S1200000_38(CallableC19358610hh callableC19358610hh, C19358710hi c19358710hi, String str, int i) {
        this.$t = i;
        this.l1 = callableC19358610hh;
        this.l2 = c19358710hi;
        this.s0 = str;
    }
}
