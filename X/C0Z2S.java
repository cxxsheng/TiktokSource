package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* renamed from: X.0Z2S, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z2S extends C0Z3R<SearchLiveModel, C0Z20> implements InterfaceC1351280l9v {
    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 9;
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
    }

    public C0Z2S(AbstractC1023460cdB abstractC1023460cdB) {
        this.mModel = abstractC1023460cdB instanceof SearchLiveModel ? abstractC1023460cdB : new SearchLiveModel();
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean init(Fragment fragment) {
        this.mPresenter = new C0Z20(null);
        return true;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        this.mPresenter.sendRequest(Integer.valueOf(i), feedParam.getSearchKeyword());
    }
}
