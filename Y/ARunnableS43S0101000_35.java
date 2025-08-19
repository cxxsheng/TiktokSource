package Y;

import com.ss.android.vesdk.listener.VERetCallback;

/* loaded from: classes30.dex */
public class ARunnableS43S0101000_35 implements Runnable {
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

    public static final void run$0(ARunnableS43S0101000_35 aRunnableS43S0101000_35) {
        VERetCallback vERetCallback = (VERetCallback) aRunnableS43S0101000_35.l0;
        int i = aRunnableS43S0101000_35.i1;
        if (vERetCallback != null) {
            vERetCallback.onDone(i);
        }
    }

    public static final void run$1(ARunnableS43S0101000_35 aRunnableS43S0101000_35) {
        VERetCallback vERetCallback = (VERetCallback) aRunnableS43S0101000_35.l0;
        int i = aRunnableS43S0101000_35.i1;
        if (vERetCallback != null) {
            vERetCallback.onDone(i);
        }
    }

    public ARunnableS43S0101000_35(VERetCallback vERetCallback, int i, int i2) {
        this.$t = i2;
        this.l0 = vERetCallback;
        this.i1 = i;
    }
}
