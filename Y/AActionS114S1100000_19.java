package Y;

import X.C0V5M;
import android.widget.TextView;
import androidx.lifecycle.MediatorLiveData;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountEmailPasswordContainerFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.face2face.viewmodel.F2fFollowWaitViewModel;
import io.reactivex.functions.Action;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes13.dex */
public class AActionS114S1100000_19 implements Action {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Action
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

    public static final void run$0(AActionS114S1100000_19 aActionS114S1100000_19) {
        ((TextView) aActionS114S1100000_19.l1).setText(aActionS114S1100000_19.s0);
    }

    public static final void run$2(AActionS114S1100000_19 aActionS114S1100000_19) {
        F2fFollowWaitViewModel f2fFollowWaitViewModel = (F2fFollowWaitViewModel) aActionS114S1100000_19.l1;
        TypeIntrinsics.asMutableMap(f2fFollowWaitViewModel.a).remove(aActionS114S1100000_19.s0);
    }

    public static final void run$3(AActionS114S1100000_19 aActionS114S1100000_19) {
        com.ss.android.ugc.aweme.im.face2face.group.model.F2fFollowWaitViewModel f2fFollowWaitViewModel = (com.ss.android.ugc.aweme.im.face2face.group.model.F2fFollowWaitViewModel) aActionS114S1100000_19.l1;
        TypeIntrinsics.asMutableMap(f2fFollowWaitViewModel.a).remove(aActionS114S1100000_19.s0);
    }

    public static final void run$1(AActionS114S1100000_19 aActionS114S1100000_19) {
        MediatorLiveData<String> mediatorLiveData;
        DuxAccountActionButton duxAccountActionButtonTW = ((AccountEmailPasswordContainerFragment) aActionS114S1100000_19.l1).tW();
        if (duxAccountActionButtonTW != null) {
            duxAccountActionButtonTW.setState(AccountActionState.NORMAL);
        }
        C0V5M c0v5m = ((AccountEmailPasswordContainerFragment) aActionS114S1100000_19.l1).S;
        if (c0v5m != null && (mediatorLiveData = c0v5m.b) != null) {
            mediatorLiveData.setValue(aActionS114S1100000_19.s0);
        }
    }

    public AActionS114S1100000_19(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
