package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20213113wE implements InterfaceC1351250l9s, InterfaceC1351280l9v {
    public final AbstractC1023460cdB<Aweme, List<Aweme>> a;
    public InterfaceC2264641Ddj b;

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadMore() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean deleteItemByUid(String str) {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return i - 1;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean inOriginState() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        return this.a;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        return this.a.isDataEmpty();
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isHasMore() {
        return this.a.isHasMore();
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        InterfaceC19895112m2 interfaceC19895112m2;
        InterfaceC2264641Ddj interfaceC2264641Ddj = this.b;
        if ((interfaceC2264641Ddj instanceof IBaseListFragmentPanel) && (interfaceC19895112m2 = (InterfaceC19895112m2) interfaceC2264641Ddj) != null) {
            C19252910Ds.LIZ().LJIILL = Integer.valueOf(interfaceC19895112m2.getCurIndex());
        }
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(final InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        this.b = detailFragmentPanel;
        this.a.addNotifyListener(new InterfaceC410620Fwf() { // from class: X.13wF
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                if (this.a.a.getListQueryType() == 4) {
                    detailFragmentPanel.onLoadMoreResult((List) this.a.a.getData(), this.a.a.isHasMore());
                }
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                if (this.a.a.getListQueryType() == 4) {
                    detailFragmentPanel.showLoadMoreError(exc);
                }
            }
        });
    }

    public C20213113wE(AbstractC1023460cdB model, FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (i == 4 && this.a.isHasMore()) {
            AbstractC1023460cdB<Aweme, List<Aweme>> abstractC1023460cdB = this.a;
            if ((abstractC1023460cdB instanceof C10G5) && abstractC1023460cdB != null) {
                abstractC1023460cdB.sendRequest(4);
            }
        }
    }
}
