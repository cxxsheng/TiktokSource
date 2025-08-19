package Y;

import X.AbstractC1017770cU0;
import X.AbstractC1017850cU8;

/* loaded from: classes17.dex */
public class ARunnableS38S0101000_23 implements Runnable {
    public final int $t;
    public int i1 = 0;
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

    public static final void run$0(ARunnableS38S0101000_23 aRunnableS38S0101000_23) {
        AbstractC1017770cU0 abstractC1017770cU0 = (AbstractC1017770cU0) aRunnableS38S0101000_23.l0;
        abstractC1017770cU0.e.scrollToPosition(aRunnableS38S0101000_23.i1);
    }

    public static final void run$1(ARunnableS38S0101000_23 aRunnableS38S0101000_23) {
        AbstractC1017850cU8 abstractC1017850cU8 = (AbstractC1017850cU8) aRunnableS38S0101000_23.l0;
        abstractC1017850cU8.f.scrollToPosition(aRunnableS38S0101000_23.i1);
    }

    public ARunnableS38S0101000_23(AbstractC1017850cU8 abstractC1017850cU8, int i) {
        this.$t = i;
        this.l0 = abstractC1017850cU8;
    }

    public ARunnableS38S0101000_23(AbstractC1017770cU0 abstractC1017770cU0, int i) {
        this.$t = i;
        this.l0 = abstractC1017770cU0;
    }
}
