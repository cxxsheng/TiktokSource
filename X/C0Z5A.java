package X;

import com.ss.android.ugc.aweme.discover.presenter.SearchUserFragment;

/* renamed from: X.0Z5A, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z5A extends C0Z54<C0Z5H> {
    @Override // X.C0Z54, X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        return false;
    }

    public C0Z5A() {
        bindModel(new C0Z5H());
    }

    @Override // X.C0Z54
    public final void LJJLIIIJILLIZJL(String str) {
        T t2 = this.mModel;
        if (t2 != 0) {
            ((AbstractC897200Z1n) t2).LJJLIIJ(str);
        }
    }

    public final void LJJLIIIJJI(C0Z5J c0z5j) {
        super.sendRequest(Integer.valueOf(c0z5j.LIZ), c0z5j);
    }

    @Override // X.C0Z54, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        if (((AbstractC1023460cdB) this.mModel).getListQueryType() == 1) {
            C0Z56 c0z56 = this.a;
            if (c0z56 instanceof SearchUserFragment) {
                c0z56.Zj(null);
                this.a.xF();
            }
        }
        super.onFailed(exc);
    }
}
