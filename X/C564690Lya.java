package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;

/* renamed from: X.0Lya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564690Lya extends BaseListPresenter<C2262431DaA> {
    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ
    public final void showLoading() {
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            if (((AbstractC1023460cdB) t2).getListQueryType() == Integer.MAX_VALUE) {
                ((C0XH9) this.mView).showLoadMoreLoading();
            } else {
                super.showLoading();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C2244551CmQ
    /* renamed from: bindView */
    public final void LJJ(InterfaceC2239708jI interfaceC2239708jI) {
        this.mView = interfaceC2239708jI;
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        if (this.mModel == 0) {
            return false;
        }
        if (objArr.length >= 2 && objArr[1] == null) {
            objArr = new Object[]{objArr[0]};
        }
        if (isLoading()) {
            Object obj = objArr[0];
            if ((obj instanceof Integer) && ((Integer) obj).intValue() != ((AbstractC1023460cdB) this.mModel).getListQueryType()) {
                int iIntValue = ((Integer) objArr[0]).intValue();
                T t2 = this.mModel;
                if (iIntValue == Integer.MAX_VALUE && t2.sendRequest(objArr)) {
                    showLoading();
                    return true;
                }
            }
            return false;
        }
        if (!this.mModel.sendRequest(objArr)) {
            return false;
        }
        showLoading();
        return true;
    }
}
