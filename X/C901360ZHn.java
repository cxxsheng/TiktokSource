package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901360ZHn implements InterfaceC1351250l9s {
    public final AbstractC901320ZHj<?> a;

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadLatest() {
        return false;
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
        return 9;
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
    public final /* synthetic */ boolean isHasMore() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        return new Object();
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        return this.a.LJIIJJI();
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        return this.a.d;
    }

    public C901360ZHn(AbstractC901320ZHj<?> moduleListModel) {
        Intrinsics.checkNotNullParameter(moduleListModel, "moduleListModel");
        this.a = moduleListModel;
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        AbstractC901320ZHj<?> abstractC901320ZHj = this.a;
        abstractC901320ZHj.getClass();
        abstractC901320ZHj.b = detailFragmentPanel;
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        C1183850gns<?> c1183850gns;
        C0ZIA c0zia;
        C901330ZHk c901330ZHk;
        C1183850gns<?> c1183850gns2;
        C0ZIA c0zia2;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (i != 1) {
            if (i == 4 && (c901330ZHk = this.a.a) != null && (c1183850gns2 = c901330ZHk.LJI) != null && (c0zia2 = c901330ZHk.LIZLLL) != null) {
                c0zia2.iP(c1183850gns2);
                return;
            }
            return;
        }
        C901330ZHk c901330ZHk2 = this.a.a;
        if (c901330ZHk2 == null || (c1183850gns = c901330ZHk2.LJI) == null || (c0zia = c901330ZHk2.LIZLLL) == null) {
            return;
        }
        c0zia.Rx(c1183850gns);
    }
}
