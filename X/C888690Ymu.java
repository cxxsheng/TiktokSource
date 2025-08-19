package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ymu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888690Ymu implements InterfaceC1351250l9s {
    public final C888660Ymr a;
    public InterfaceC2264641Ddj b;
    public final C888700Ymv c;
    public final C882430Yco d;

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
    public final /* synthetic */ boolean isHasMore() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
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
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        this.a.clearNotifyListener(this.c);
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        this.b = detailFragmentPanel;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a.addNotifyListener(this.c);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Ymv] */
    public C888690Ymu(C888660Ymr model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        this.c = new InterfaceC410620Fwf() { // from class: X.0Ymv
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                C888690Ymu c888690Ymu = this.a;
                InterfaceC2264641Ddj interfaceC2264641Ddj = c888690Ymu.b;
                if (interfaceC2264641Ddj != null) {
                    interfaceC2264641Ddj.onLoadMoreResult(c888690Ymu.d.getAwemeList(), this.a.a.isHasMore());
                }
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                C888690Ymu c888690Ymu = this.a;
                InterfaceC2264641Ddj interfaceC2264641Ddj = c888690Ymu.b;
                if (interfaceC2264641Ddj != null) {
                    interfaceC2264641Ddj.onLoadMoreResult(c888690Ymu.d.getAwemeList(), this.a.a.isHasMore());
                }
            }
        };
        AbstractC888670Yms abstractC888670Yms = model.a;
        Intrinsics.checkNotNull(abstractC888670Yms, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchGoodFeedModel");
        this.d = (C882430Yco) abstractC888670Yms;
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.d.loadMoreList(new Object[0]);
    }
}
