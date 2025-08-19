package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedPresenter;
import com.ss.ugc.android.cachalot.core.model.FeedModel;

/* renamed from: X.0Z2Q, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0Z2Q implements InterfaceC1351250l9s {
    public AbstractC888670Yms a;
    public SearchGeneralFeedPresenter b;

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadMore() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String str) {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean deleteItemByUid(String str) {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean inOriginState() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public boolean init(Fragment fragment) {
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
        return this.b.isLoading();
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        this.b.unBindView();
        this.b.unBindModel();
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(final InterfaceC2264641Ddj interfaceC2264641Ddj) {
        this.b.LJJ(new C0Z51() { // from class: X.0Z2R
            @Override // X.C0Z51
            public final void showLoadEmpty() {
                interfaceC2264641Ddj.showLoadEmpty();
            }

            @Override // X.C0Z51
            public final void showLoadLatestLoading() {
                interfaceC2264641Ddj.showLoadLatestLoading();
            }

            @Override // X.C0Z51
            public final void showLoadMoreLoading() {
                interfaceC2264641Ddj.showLoadMoreLoading();
            }

            @Override // X.C0Z51
            public final void showLoading() {
                interfaceC2264641Ddj.showLoading();
            }

            @Override // X.C0Z51
            public final void showLoadError(Exception exc) {
                interfaceC2264641Ddj.showLoadError(exc);
            }

            @Override // X.C0Z51
            public final void showLoadLatestError(Exception exc) {
                interfaceC2264641Ddj.showLoadLatestError(exc);
            }

            @Override // X.C0Z51
            public final void showLoadMoreError(Exception exc) {
                interfaceC2264641Ddj.showLoadError(exc);
            }

            @Override // X.C0Z51
            public final void ED(boolean z, FeedModel feedModel) {
                interfaceC2264641Ddj.onLoadMoreResult(feedModel.getFlatList(), z);
            }

            @Override // X.C0Z51
            public final void NV0(boolean z, FeedModel feedModel) {
                interfaceC2264641Ddj.onRefreshResult(feedModel.getFlatList(), z);
            }

            @Override // X.C0Z51
            public final void Vf0(boolean z, FeedModel feedModel) {
                interfaceC2264641Ddj.onLoadLatestResult(feedModel.getFlatList(), z);
            }
        });
        this.b.bindModel(this.a);
    }
}
