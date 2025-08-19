package Y;

import X.C20991216yR;

/* loaded from: classes39.dex */
public class ARunnableS2S0201100_43 implements Runnable {
    public final int $t;
    public int i2;
    public long j3;
    public Object l0;
    public Object l1;

    public static final void run$0(ARunnableS2S0201100_43 aRunnableS2S0201100_43) {
        C20991216yR.LLLILZLLLI(aRunnableS2S0201100_43.i2, aRunnableS2S0201100_43.j3, (C20991216yR) aRunnableS2S0201100_43.l0, (Object[]) aRunnableS2S0201100_43.l1);
    }

    public static final void run$1(ARunnableS2S0201100_43 aRunnableS2S0201100_43) {
        C20991216yR.LLLILZJ(aRunnableS2S0201100_43.i2, (C20991216yR) aRunnableS2S0201100_43.l0, aRunnableS2S0201100_43.j3, (Exception) aRunnableS2S0201100_43.l1);
    }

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

    public ARunnableS2S0201100_43(int i, long j, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.j3 = j;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
