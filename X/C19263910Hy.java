package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.10Hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19263910Hy extends C2244551CmQ<C108X, InterfaceC19263810Hx> implements InterfaceC1023640cdT {
    public C10I6 a;

    @Override // X.InterfaceC1023640cdT
    public final /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC1023640cdT
    public final /* synthetic */ void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemDeleted(int i) {
    }

    @Override // X.InterfaceC1023640cdT
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemInserted(List list, int i) {
    }

    @Override // X.InterfaceC1023640cdT
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x c21012084x) {
        return false;
    }

    @Override // X.C2244551CmQ
    public final void unBindView() {
        super.unBindView();
    }

    @Override // X.C2244551CmQ
    public final void showLoading() {
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType != 2) {
                    if (listQueryType == 4) {
                        ((C0XH9) this.mView).showLoadMoreLoading();
                        return;
                    }
                    return;
                }
                ((C0XH9) this.mView).showLoadLatestLoading();
                return;
            }
            ((C0XH9) this.mView).showLoading();
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        K k;
        T t2 = this.mModel;
        if (t2 != 0 && (k = this.mView) != 0) {
            if (((C108X) t2).f3862m) {
                ((InterfaceC19263810Hx) k).S00();
            } else {
                ((InterfaceC19263810Hx) k).Ux0();
            }
            int listQueryType = ((AbstractC1023460cdB) this.mModel).getListQueryType();
            boolean z = false;
            if (listQueryType != 1) {
                if (listQueryType != 2) {
                    if (listQueryType == 4) {
                        C0XH9 c0xh9 = (C0XH9) this.mView;
                        C108X c108x = (C108X) this.mModel;
                        List<Object> list = c108x.i;
                        if (c108x.l && !c108x.isNewDataEmpty()) {
                            z = true;
                        }
                        c0xh9.onLoadMoreResult(list, z);
                        return;
                    }
                    return;
                }
                ((C0XH9) this.mView).onLoadLatestResult(((C108X) this.mModel).i, !r0.isNewDataEmpty());
                return;
            }
            List<C106G> list2 = ((C108X) this.mModel).j;
            if (list2 != null && !((ArrayList) list2).isEmpty()) {
                C0XH9 c0xh92 = (C0XH9) this.mView;
                C108X c108x2 = (C108X) this.mModel;
                c0xh92.onRefreshResult(c108x2.i, c108x2.l);
            } else {
                ((C0XH9) this.mView).showLoadEmpty();
            }
            String str = ((C108X) this.mModel).n;
            if (this.a == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.a.oP(str);
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        K k;
        T t2 = this.mModel;
        if (t2 != 0 && (k = this.mView) != 0) {
            if (((C108X) t2).f3862m) {
                ((InterfaceC19263810Hx) k).S00();
            } else {
                ((InterfaceC19263810Hx) k).Ux0();
            }
            int listQueryType = ((AbstractC1023460cdB) this.mModel).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType != 2) {
                    if (listQueryType == 4) {
                        ((C0XH9) this.mView).showLoadMoreError(exc);
                        return;
                    }
                    return;
                }
                ((C0XH9) this.mView).showLoadLatestError(exc);
                return;
            }
            ((C0XH9) this.mView).showLoadError(exc);
        }
    }
}
