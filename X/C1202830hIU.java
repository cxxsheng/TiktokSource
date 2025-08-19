package X;

import Y.AObserverS256S0100000_26;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;

/* renamed from: X.0hIU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202830hIU extends BaseAiInputPresenter {
    public final void b0() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C1202310hHe> mutableLiveData2;
        MutableLiveData<C1202310hHe> mutableLiveData3;
        C1202310hHe value;
        C1202650hIC c1202650hICZ;
        InterfaceC1202820hIT interfaceC1202820hIT;
        C1203040hIp c1203040hIpV = V();
        if (c1203040hIpV != null && (mutableLiveData3 = c1203040hIpV.d) != null && (value = mutableLiveData3.getValue()) != null && value.LIZ() && (c1202650hICZ = Z()) != null && (interfaceC1202820hIT = c1202650hICZ.a) != null) {
            interfaceC1202820hIT.setText("");
        }
        C1203040hIp c1203040hIpV2 = V();
        if (c1203040hIpV2 != null && (mutableLiveData2 = c1203040hIpV2.d) != null) {
            mutableLiveData2.setValue(null);
        }
        C1202270hHa c1202270hHaY = Y();
        if (c1202270hHaY != null && (mutableLiveData = c1202270hHaY.g) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<C1201590hGU> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        MutableLiveData<C1202310hHe> mutableLiveData;
        C1203040hIp c1203040hIpV = V();
        if (c1203040hIpV != null && (mutableLiveData = c1203040hIpV.d) != null) {
            mutableLiveData.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 80));
        }
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData2 = c1202650hICZ.o) != null) {
            nextLiveData2.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 81));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData = c1202650hICZ2.r) != null) {
            nextLiveData.observe(QPresenterKt.getActivity(this), new AObserverS256S0100000_26(this, 82));
        }
    }
}
