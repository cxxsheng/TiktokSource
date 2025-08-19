package Y;

import X.C10ZV;
import X.C788130Up6;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;

/* loaded from: classes33.dex */
public class ARunnableS162S0000000_38 implements Runnable {
    public final int $t;

    public static final void run$5(ARunnableS162S0000000_38 aRunnableS162S0000000_38) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                UserPresenter.lambda$showUpdateSignatureToast$8();
                break;
            case 2:
                UserPresenter.lambda$showUpdateCoverToast$9();
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                C10ZV.x1;
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS162S0000000_38(int i) {
        this.$t = i;
    }

    public static final void run$0(ARunnableS162S0000000_38 aRunnableS162S0000000_38) {
        ThreadUtils.runOnUiThread(new ARunnableS162S0000000_38(3));
    }

    public static final void run$3(ARunnableS162S0000000_38 aRunnableS162S0000000_38) {
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, mainActivityLifecycleOwner);
            if (iScrollSwitchAbility != null) {
                iScrollSwitchAbility.g41("page_profile");
            } else {
                PandaLog.LIZIZ("ProfilePageFragmentV2", "get IScrollSwitchAbility null");
            }
        }
    }
}
