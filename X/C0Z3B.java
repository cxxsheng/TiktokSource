package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.detail.DetailSearchTopicListModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z3B, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z3B implements InterfaceC1351250l9s, InterfaceC1351320l9z {
    public final AbstractC1023460cdB<?, ?> a;
    public final C0Z3H b = new BaseListPresenter<AbstractC1023460cdB<?, ?>>() { // from class: X.0Z3H
        @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onSuccess() {
            super.onSuccess();
        }

        @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onFailed(Exception exc) {
            super.onFailed(exc);
        }
    };

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadMore() {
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
    public final boolean inOriginState() {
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

    @Override // X.InterfaceC1351320l9z
    public final boolean shouldSetRefreshListener() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        return this.a;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        AbstractC1023460cdB<?, ?> abstractC1023460cdB = this.a;
        Intrinsics.checkNotNull(abstractC1023460cdB);
        return abstractC1023460cdB.isDataEmpty();
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        C0Z3H c0z3h = this.b;
        Intrinsics.checkNotNull(c0z3h);
        return c0z3h.isLoading();
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        C0Z3H c0z3h = this.b;
        if (c0z3h != null) {
            c0z3h.unBindView();
        }
        C0Z3H c0z3h2 = this.b;
        if (c0z3h2 != null) {
            c0z3h2.unBindModel();
        }
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.a == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Z3H] */
    public C0Z3B(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        this.a = abstractC1023460cdB instanceof DetailSearchTopicListModel ? abstractC1023460cdB : new DetailSearchTopicListModel();
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        C0Z3H c0z3h = this.b;
        Intrinsics.checkNotNull(c0z3h);
        c0z3h.LJJ(detailFragmentPanel);
        C0Z3H c0z3h2 = this.b;
        Intrinsics.checkNotNull(c0z3h2);
        c0z3h2.LJJJJL(detailFragmentPanel);
        C0Z3H c0z3h3 = this.b;
        Intrinsics.checkNotNull(c0z3h3);
        c0z3h3.bindModel(this.a);
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(aid);
        if (awemeById == null && (awemeById = AwemeService.LJIJI().LLIIJI(aid)) == null) {
            return false;
        }
        C0Z3H c0z3h = this.b;
        Intrinsics.checkNotNull(c0z3h);
        return c0z3h.LJJJJLL(awemeById);
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C0Z3H c0z3h = this.b;
        Intrinsics.checkNotNull(c0z3h);
        c0z3h.sendRequest(Integer.valueOf(i), feedParam.getChallengeId());
    }
}
