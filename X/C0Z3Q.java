package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z3Q, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z3Q implements InterfaceC1351250l9s, InterfaceC1351320l9z {
    public final AbstractC1023460cdB<?, ?> a;
    public final C1334590kj0 b;

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadLatest() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadMore() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean deleteItemByUid(String str) {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 18;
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
        C1334590kj0 c1334590kj0 = this.b;
        Intrinsics.checkNotNull(c1334590kj0);
        return c1334590kj0.isLoading();
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        C1334590kj0 c1334590kj0 = this.b;
        if (c1334590kj0 != null) {
            c1334590kj0.unBindView();
        }
        C1334590kj0 c1334590kj02 = this.b;
        if (c1334590kj02 != null) {
            c1334590kj02.unBindModel();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0kj0] */
    public C0Z3Q(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        if (abstractC1023460cdB != null) {
            this.a = abstractC1023460cdB;
            this.b = new BaseListPresenter<AbstractC1023460cdB<?, ?>>() { // from class: X.0kj0
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
                public final void onSuccess() {
                    if (this.mModel instanceof InterfaceC1334580kiz) {
                        K k = this.mView;
                        if (k instanceof C0LMC) {
                            Intrinsics.checkNotNull(k, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel");
                            T t2 = this.mModel;
                            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.ISearchId");
                            C1994307ko.Yk1(((AbstractC1970207gv) k).getContext()).setSearchId(((InterfaceC1334580kiz) t2).LJIIIIZZ());
                        }
                    }
                    super.onSuccess();
                }

                @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
                public final void onFailed(Exception exc) {
                    super.onFailed(exc);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VisionSearchPresenter:");
                    sb.append(exc);
                    CrashlyticsWrapper.log(6, "VisionSearchHelper", StringBuilderCache.release(sb));
                }
            };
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

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        C1334590kj0 c1334590kj0 = this.b;
        Intrinsics.checkNotNull(c1334590kj0);
        c1334590kj0.LJJ(detailFragmentPanel);
        C1334590kj0 c1334590kj02 = this.b;
        Intrinsics.checkNotNull(c1334590kj02);
        c1334590kj02.LJJJJL(detailFragmentPanel);
        C1334590kj0 c1334590kj03 = this.b;
        Intrinsics.checkNotNull(c1334590kj03);
        c1334590kj03.bindModel(this.a);
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(aid);
        if (awemeById == null && (awemeById = AwemeService.LJIJI().LLIIJI(aid)) == null) {
            return false;
        }
        C1334590kj0 c1334590kj0 = this.b;
        Intrinsics.checkNotNull(c1334590kj0);
        return c1334590kj0.LJJJJLL(awemeById);
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C1334590kj0 c1334590kj0 = this.b;
        Intrinsics.checkNotNull(c1334590kj0);
        c1334590kj0.sendRequest(Integer.valueOf(i));
    }
}
