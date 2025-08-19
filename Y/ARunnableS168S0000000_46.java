package Y;

import com.ss.android.ugc.aweme.main.MainPageFragment;

/* loaded from: classes42.dex */
public class ARunnableS168S0000000_46 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                MainPageFragment.lambda$reportBottomTab$6();
                break;
            case 1:
                MainPageFragment.lambda$initBubbleGuideHelper$11();
                break;
            case 2:
                MainPageFragment.lambda$dismissAllBottomBubble$8();
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS168S0000000_46(int i) {
        this.$t = i;
    }
}
