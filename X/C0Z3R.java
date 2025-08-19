package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.b;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0Z3R, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0Z3R<MODEL extends b, PRESENTER extends BaseListPresenter<MODEL>> implements InterfaceC1351250l9s {
    public MODEL mModel;
    public PRESENTER mPresenter;

    @Override // X.InterfaceC1351250l9s
    public /* synthetic */ boolean cannotLoadLatest() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public /* synthetic */ boolean cannotLoadMore() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean deleteItemByUid(String str) {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public int getPageType(int i) {
        return -1;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean inOriginState() {
        return true;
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
    public /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public Object getViewModel() {
        return this.mModel;
    }

    @Override // X.InterfaceC1351250l9s
    public boolean isDataEmpty() {
        return this.mModel.isDataEmpty();
    }

    @Override // X.InterfaceC1351250l9s
    public boolean isLoading() {
        return this.mPresenter.isLoading();
    }

    public final boolean LIZ() {
        if (this.mPresenter != null && this.mModel != null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public void unInit() {
        this.mPresenter.unBindView();
        this.mPresenter.unBindModel();
    }

    @Override // X.InterfaceC1351250l9s
    public void bindView(InterfaceC2264641Ddj interfaceC2264641Ddj) {
        this.mPresenter.LJJ(interfaceC2264641Ddj);
        this.mPresenter.LJJJJL(interfaceC2264641Ddj);
        this.mPresenter.bindModel(this.mModel);
    }

    @Override // X.InterfaceC1351250l9s
    public boolean deleteItem(String str) {
        String str2;
        String name;
        boolean zLJJJJLL = this.mPresenter.LJJJJLL(C21629519e6.LJIIJJI(str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete aweme: ");
        sb.append(str);
        if (zLJJJJLL) {
            str2 = " success";
        } else {
            str2 = " failed";
        }
        sb.append(str2);
        if (this.mPresenter.getModel() == null) {
            name = "null";
        } else {
            name = this.mPresenter.getModel().getClass().getName();
        }
        sb.append(name);
        CrashlyticsWrapper.log(6, "DeleteAweme", StringBuilderCache.release(sb));
        return zLJJJJLL;
    }

    @Override // X.InterfaceC1351250l9s
    public void request(int i, FeedParam feedParam, int i2, boolean z) {
        this.mPresenter.sendRequest(Integer.valueOf(i));
    }
}
