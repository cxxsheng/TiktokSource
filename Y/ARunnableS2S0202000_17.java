package Y;

import X.C0SWB;
import X.C0SWH;
import X.C0SWV;
import android.graphics.Rect;

/* loaded from: classes10.dex */
public class ARunnableS2S0202000_17 implements Runnable {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS2S0202000_17 aRunnableS2S0202000_17) {
        ((C0SWH) aRunnableS2S0202000_17.l0).LJIILL(aRunnableS2S0202000_17.i2, aRunnableS2S0202000_17.i3, (C0SWV) aRunnableS2S0202000_17.l1);
    }

    public static final void run$2(ARunnableS2S0202000_17 aRunnableS2S0202000_17) {
        ((C0SWB) aRunnableS2S0202000_17.l0).LJIIL(aRunnableS2S0202000_17.i2, aRunnableS2S0202000_17.i3, (C0SWV) aRunnableS2S0202000_17.l1);
    }

    public static final void run$0(ARunnableS2S0202000_17 aRunnableS2S0202000_17) {
        C0SWH c0swh = (C0SWH) aRunnableS2S0202000_17.l0;
        int i = aRunnableS2S0202000_17.i2;
        int i2 = aRunnableS2S0202000_17.i3;
        int[] iArr = (int[]) aRunnableS2S0202000_17.l1;
        c0swh.getClass();
        if (i != 0 && i2 != 0 && iArr != null) {
            int i3 = iArr[1];
            c0swh.f2200J = new Rect(0, i3, i, i2 + i3);
        }
    }

    public static final void run$3(ARunnableS2S0202000_17 aRunnableS2S0202000_17) {
        C0SWB c0swb = (C0SWB) aRunnableS2S0202000_17.l0;
        int i = aRunnableS2S0202000_17.i2;
        int i2 = aRunnableS2S0202000_17.i3;
        int[] iArr = (int[]) aRunnableS2S0202000_17.l1;
        c0swb.getClass();
        if (i != 0 && i2 != 0 && iArr != null) {
            int i3 = iArr[1];
            c0swb.B = new Rect(0, i3, i, i2 + i3);
        }
    }

    public ARunnableS2S0202000_17(Object obj, int i, int i2, Object obj2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.i2 = i;
        this.i3 = i2;
        this.l1 = obj2;
    }
}
