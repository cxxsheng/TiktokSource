package Y;

import X.C789040UqZ;

/* loaded from: classes13.dex */
public class ARunnableS40S1000000_19 implements Runnable {
    public final int $t;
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

    public static final void run$0(ARunnableS40S1000000_19 aRunnableS40S1000000_19) {
        C789040UqZ.LIZIZ(aRunnableS40S1000000_19.s0);
    }

    public static final void run$1(ARunnableS40S1000000_19 aRunnableS40S1000000_19) {
        C789040UqZ.LIZ(aRunnableS40S1000000_19.s0);
    }

    public ARunnableS40S1000000_19(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
