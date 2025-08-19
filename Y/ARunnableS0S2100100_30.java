package Y;

import X.C944180aZJ;
import X.InterfaceC944200aZL;

/* loaded from: classes25.dex */
public class ARunnableS0S2100100_30 implements Runnable {
    public final int $t;
    public long j3;
    public Object l2;
    public String s0;
    public String s1;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS0S2100100_30 aRunnableS0S2100100_30) {
        C944180aZJ.LIZIZ(aRunnableS0S2100100_30.j3, aRunnableS0S2100100_30.s0, aRunnableS0S2100100_30.s1, (InterfaceC944200aZL) aRunnableS0S2100100_30.l2);
    }

    public static final void run$1(ARunnableS0S2100100_30 aRunnableS0S2100100_30) {
        C944180aZJ.LIZIZ(aRunnableS0S2100100_30.j3, aRunnableS0S2100100_30.s0, aRunnableS0S2100100_30.s1, (InterfaceC944200aZL) aRunnableS0S2100100_30.l2);
    }

    public static final void run$2(ARunnableS0S2100100_30 aRunnableS0S2100100_30) {
        C944180aZJ.LIZIZ(aRunnableS0S2100100_30.j3, aRunnableS0S2100100_30.s0, aRunnableS0S2100100_30.s1, (InterfaceC944200aZL) aRunnableS0S2100100_30.l2);
    }

    public ARunnableS0S2100100_30(long j, String str, String str2, InterfaceC944200aZL interfaceC944200aZL, int i) {
        this.$t = i;
        this.s0 = str;
        this.j3 = j;
        this.s1 = str2;
        this.l2 = interfaceC944200aZL;
    }
}
