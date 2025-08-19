package Y;

import com.ss.android.ugc.aweme.downgradeimpl.DowngradeTriggerServiceImpl;

/* loaded from: classes19.dex */
public class ARunnableS154S0000000_25 implements Runnable {
    public final int $t;

    public static final void run$0(ARunnableS154S0000000_25 aRunnableS154S0000000_25) {
    }

    public static final void run$2(ARunnableS154S0000000_25 aRunnableS154S0000000_25) {
    }

    public static final void run$3(ARunnableS154S0000000_25 aRunnableS154S0000000_25) {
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

    public ARunnableS154S0000000_25(int i) {
        this.$t = i;
    }

    public static final void run$1(ARunnableS154S0000000_25 aRunnableS154S0000000_25) {
        DowngradeTriggerServiceImpl.LJI().LIZJ();
    }
}
