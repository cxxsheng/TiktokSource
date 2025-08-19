package Y;

import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.ActiveStatusFriendViewModel;
import io.reactivex.ObservableEmitter;
import io.reactivex.functions.Action;
import java.util.ArrayList;

/* loaded from: classes54.dex */
public class AActionS574S0100000_8 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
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

    public static final void run$1(AActionS574S0100000_8 aActionS574S0100000_8) {
        ((ObservableEmitter) aActionS574S0100000_8.l0).onComplete();
    }

    public static final void run$0(AActionS574S0100000_8 aActionS574S0100000_8) {
        ActiveStatusFriendViewModel activeStatusFriendViewModel = (ActiveStatusFriendViewModel) aActionS574S0100000_8.l0;
        activeStatusFriendViewModel.A = ActiveStatusFriendViewModel.yl1(activeStatusFriendViewModel.x, activeStatusFriendViewModel.u);
        activeStatusFriendViewModel.B = ActiveStatusFriendViewModel.yl1(activeStatusFriendViewModel.x, activeStatusFriendViewModel.v);
        ((ArrayList) activeStatusFriendViewModel.A).addAll(activeStatusFriendViewModel.y);
        ((ArrayList) activeStatusFriendViewModel.B).addAll(activeStatusFriendViewModel.z);
        if (activeStatusFriendViewModel.f10735t == 1) {
            activeStatusFriendViewModel.f1555m.postValue(activeStatusFriendViewModel.A);
        } else {
            activeStatusFriendViewModel.f1555m.postValue(activeStatusFriendViewModel.B);
        }
        ((ActiveStatusFriendViewModel) aActionS574S0100000_8.l0).refresh();
    }

    public AActionS574S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
