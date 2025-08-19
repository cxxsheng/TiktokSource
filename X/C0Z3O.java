package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;

/* renamed from: X.0Z3O, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z3O extends BaseListPresenter<C1212440hXz> {
    public C0Z31 a;
    public boolean b;

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            c0z31.Sn(true);
        }
        this.b = false;
        if (this.mModel == 0) {
            return;
        }
        super.onSuccess();
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            c0z31.Sn(this.b);
        }
        return super.sendRequest(objArr);
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        C0Z31 c0z31 = this.a;
        if (c0z31 != null) {
            c0z31.Sn(true);
        }
        this.b = false;
        if (this.mModel == 0) {
            return;
        }
        super.onFailed(exc);
    }
}
