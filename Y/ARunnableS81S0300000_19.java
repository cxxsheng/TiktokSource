package Y;

import X.C0VPM;
import X.C801540VPp;
import android.widget.FrameLayout;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.account.saas.depend.LogoutParam;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleHelper;

/* loaded from: classes13.dex */
public class ARunnableS81S0300000_19 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void run$0(ARunnableS81S0300000_19 aRunnableS81S0300000_19) {
        C801540VPp.LIZJ((C0VPM) aRunnableS81S0300000_19.l2, (LogoutParam) aRunnableS81S0300000_19.l0, (AvoidRestartData) aRunnableS81S0300000_19.l1);
    }

    public static final void run$1(ARunnableS81S0300000_19 aRunnableS81S0300000_19) {
        HpSpecactDecoupleHelper.AnonymousClass1 anonymousClass1 = (HpSpecactDecoupleHelper.AnonymousClass1) aRunnableS81S0300000_19.l0;
        AbsFragment absFragment = (AbsFragment) aRunnableS81S0300000_19.l1;
        FrameLayout frameLayout = (FrameLayout) aRunnableS81S0300000_19.l2;
        HpSpecactDecoupleHelper.this.getClass();
        HpSpecactDecoupleHelper.LIZIZ(absFragment, frameLayout);
    }

    public ARunnableS81S0300000_19(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
