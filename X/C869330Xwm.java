package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelFragment;
import com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelState;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869330Xwm extends ViewModel implements InterfaceC869340Xwn {
    public final MutableLiveData<Pair<InterfaceC1342440kvf, BottomSheetPanelState>> a = new MutableLiveData<>();

    public final void Yk1(BottomSheetPanelFragment panel, BottomSheetPanelState newState) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.a.postValue(TuplesKt.to(panel, newState));
    }
}
