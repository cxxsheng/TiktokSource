package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.privatedomain.model.PoiVisitStoreAwemeListModel;

/* renamed from: X.16Em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20783716Em extends BaseListPresenter<PoiVisitStoreAwemeListModel> {
    public C0Z31 a;
    public boolean b;

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            c0z31.Sn(this.b);
        }
        this.b = false;
        super.onSuccess();
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ
    public final void showLoading() {
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            c0z31.Sn(this.b);
        }
        super.showLoading();
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            c0z31.Sn(this.b);
        }
        this.b = false;
        super.onFailed(exc);
    }
}
