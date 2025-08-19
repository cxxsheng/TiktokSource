package X;

import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView;
import com.ss.android.ugc.aweme.im.service.service.ExtDetailChatOperator;

/* renamed from: X.1DdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264441DdP extends C2244551CmQ<C410300Fw9, IBatchDetailView> {
    @Override // X.C2244551CmQ
    public final void showLoading() {
        ((IBatchDetailView) this.mView).onBatchDetailLoading();
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        T t2;
        if (this.mView != 0 && (t2 = this.mModel) != 0 && t2.getData() != null) {
            ((IBatchDetailView) this.mView).onBatchDetailSuccess(((BatchDetailList) this.mModel.getData()).getItems(), ((BatchDetailList) this.mModel.getData()).getVerificationFilterList());
            return;
        }
        K k = this.mView;
        if (k == 0) {
            return;
        }
        ((IBatchDetailView) k).onBatchDetailFailed(new ApiException(ExtDetailChatOperator.CC.getERROR_CODE_NO_DATA()));
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        K k = this.mView;
        if (k != 0) {
            ((IBatchDetailView) k).onBatchDetailFailed(exc);
        }
    }
}
