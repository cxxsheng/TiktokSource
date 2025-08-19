package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetPanelFragment;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetPanelState;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869300Xwj extends ViewModel implements InterfaceC868560XvX {
    public final MutableLiveData<Pair<InterfaceC1342330kvU, BottomSheetPanelState>> a;
    public final MutableLiveData b;

    @Override // X.InterfaceC868560XvX
    public final LiveData<Pair<InterfaceC1342330kvU, BottomSheetPanelState>> zp0() {
        return this.b;
    }

    public C869300Xwj() {
        MutableLiveData<Pair<InterfaceC1342330kvU, BottomSheetPanelState>> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
    }

    public final void Yk1(BottomSheetPanelFragment panel, BottomSheetPanelState newState) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.a.postValue(TuplesKt.to(panel, newState));
    }
}
