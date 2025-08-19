package Y;

import com.ss.android.ugc.playerkit.radar.SimRadar;

/* loaded from: classes36.dex */
public class ARunnableS16S2100000_40 implements Runnable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    public static final void run$0(ARunnableS16S2100000_40 aRunnableS16S2100000_40) {
        SimRadar.lambda$warnScan$2(aRunnableS16S2100000_40.s0, aRunnableS16S2100000_40.s1, (Object[]) aRunnableS16S2100000_40.l2);
    }

    public static final void run$1(ARunnableS16S2100000_40 aRunnableS16S2100000_40) {
        SimRadar.lambda$keyScan$0(aRunnableS16S2100000_40.s0, aRunnableS16S2100000_40.s1, (Object[]) aRunnableS16S2100000_40.l2);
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

    public ARunnableS16S2100000_40(String str, String str2, Object[] objArr, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = objArr;
    }
}
