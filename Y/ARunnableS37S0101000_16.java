package Y;

import X.C0QXO;
import com.ss.android.vesdk.VEListener;

/* loaded from: classes9.dex */
public class ARunnableS37S0101000_16 implements Runnable {
    public final int $t;
    public int i1;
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

    public static final void run$0(ARunnableS37S0101000_16 aRunnableS37S0101000_16) {
        C0QXO c0qxo = (C0QXO) aRunnableS37S0101000_16.l0;
        c0qxo.e.setVisibility(aRunnableS37S0101000_16.i1);
    }

    public static final void run$1(ARunnableS37S0101000_16 aRunnableS37S0101000_16) {
        ((VEListener.VECallListener) aRunnableS37S0101000_16.l0).onDone(aRunnableS37S0101000_16.i1);
    }

    public ARunnableS37S0101000_16(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
