package Y;

import X.C1BS2;
import com.ss.android.ugc.aweme.ability.EzHomePage;

/* loaded from: classes28.dex */
public class ARunnableS159S0000000_33 implements Runnable {
    public final int $t;

    public static final void run$0(ARunnableS159S0000000_33 aRunnableS159S0000000_33) {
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

    public ARunnableS159S0000000_33(int i) {
        this.$t = i;
    }

    public static final void run$1(ARunnableS159S0000000_33 aRunnableS159S0000000_33) {
        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
        if (iMFViewPagerAbility != null) {
            iMFViewPagerAbility.Z1();
        }
    }
}
