package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* renamed from: X.0Z3A, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z3A implements InterfaceC1351250l9s, InterfaceC1351320l9z {
    public final AbstractC1023460cdB a;
    public final C0Z3C b = new BaseListPresenter<C1213590hZq>() { // from class: X.0Z3C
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
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment fragment) {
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
    public final boolean isLoading() {
        return isLoading();
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        AbstractC1023460cdB abstractC1023460cdB = this.a;
        if (abstractC1023460cdB != null) {
            return abstractC1023460cdB.isDataEmpty();
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        unBindView();
        unBindModel();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Z3C] */
    public C0Z3A(AbstractC1023460cdB abstractC1023460cdB) {
        this.a = abstractC1023460cdB;
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj interfaceC2264641Ddj) {
        LJJ(interfaceC2264641Ddj);
        LJJJJL(interfaceC2264641Ddj);
        bindModel(this.a);
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String str) {
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById == null && (awemeById = AwemeService.LJIJI().LLIIJI(str)) == null) {
            return false;
        }
        return LJJJJLL(awemeById);
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        sendRequest(Integer.valueOf(i));
    }
}
