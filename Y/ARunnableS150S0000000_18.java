package Y;

/* loaded from: classes11.dex */
public class ARunnableS150S0000000_18 implements Runnable {
    public final int $t;

    public static final void run$0(ARunnableS150S0000000_18 aRunnableS150S0000000_18) {
    }

    public static final void run$1(ARunnableS150S0000000_18 aRunnableS150S0000000_18) {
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

    public ARunnableS150S0000000_18(int i) {
        this.$t = i;
    }
}
