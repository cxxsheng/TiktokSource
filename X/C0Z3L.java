package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* renamed from: X.0Z3L, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z3L implements InterfaceC1351250l9s {
    public final AbstractC1023460cdB a;
    public final BaseListPresenter b = new BaseListPresenter();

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
        return this.b.isLoading();
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        this.b.unBindView();
        this.b.unBindModel();
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment fragment) {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public C0Z3L(AbstractC1023460cdB abstractC1023460cdB) {
        this.a = abstractC1023460cdB;
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj interfaceC2264641Ddj) {
        this.b.LJJ(interfaceC2264641Ddj);
        this.b.LJJJJL(interfaceC2264641Ddj);
        this.b.bindModel(this.a);
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String str) {
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById == null && (awemeById = AwemeService.LJIJI().LLIIJI(str)) == null) {
            return false;
        }
        return this.b.LJJJJLL(awemeById);
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        this.b.onSuccess();
    }
}
