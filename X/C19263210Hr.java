package X;

import com.bytedance.keva.Keva;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.10Hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19263210Hr extends C2244551CmQ<C108X, InterfaceC19263610Hv> implements C10I0 {
    public InterfaceC19263510Hu a;
    public final Keva b;
    public int c;

    @Override // X.C10I0
    public final C108X LJJJIL() {
        return (C108X) this.mModel;
    }

    public C19263210Hr() {
        Keva repo = Keva.getRepo("openplatform_video_mount");
        this.b = repo;
        this.c = repo.getInt("talent_promote_bubble_view_show_times", 0);
    }

    @Override // X.C2244551CmQ
    public final void showLoading() {
        InterfaceC19263510Hu interfaceC19263510Hu;
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType == 4 && (interfaceC19263510Hu = this.a) != null) {
                    interfaceC19263510Hu.showLoadMoreLoading();
                    return;
                }
                return;
            }
            ((InterfaceC19263610Hv) this.mView).showLoading();
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        InterfaceC19263510Hu interfaceC19263510Hu;
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
            boolean z = false;
            if (listQueryType != 1) {
                if (listQueryType == 4 && (interfaceC19263510Hu = this.a) != null) {
                    C108X c108x = (C108X) this.mModel;
                    List<? extends Object> list = c108x.i;
                    if (c108x.l && !c108x.isNewDataEmpty()) {
                        z = true;
                    }
                    interfaceC19263510Hu.onLoadMoreResult(list, z);
                    return;
                }
                return;
            }
            List<C106G> list2 = ((C108X) this.mModel).j;
            if ((list2 == null || ((ArrayList) list2).isEmpty()) && ((ArrayList) ((C108X) this.mModel).k).isEmpty()) {
                ((InterfaceC19263610Hv) this.mView).showLoadEmpty();
                return;
            }
            InterfaceC19263610Hv interfaceC19263610Hv = (InterfaceC19263610Hv) this.mView;
            C108X c108x2 = (C108X) this.mModel;
            interfaceC19263610Hv.R30(c108x2.k, c108x2.i);
        }
    }

    @Override // X.C10I0
    public final boolean LJIL(int i) {
        return sendRequest(Integer.valueOf(i));
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        InterfaceC19263510Hu interfaceC19263510Hu;
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType == 4 && (interfaceC19263510Hu = this.a) != null) {
                    interfaceC19263510Hu.showLoadMoreError(exc);
                    return;
                }
                return;
            }
            ((InterfaceC19263610Hv) this.mView).showLoadError(exc);
        }
    }
}
