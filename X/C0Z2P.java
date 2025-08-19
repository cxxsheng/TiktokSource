package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;

/* renamed from: X.0Z2P, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z2P extends C0Z2Q implements InterfaceC1351280l9v {
    public final CachalotContext c;

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
    }

    @Override // X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 9;
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
    }

    public C0Z2P(C888660Ymr c888660Ymr) {
        this.a = c888660Ymr.a;
        this.c = c888660Ymr.b;
    }

    @Override // X.C0Z2Q, X.InterfaceC1351250l9s
    public final boolean init(Fragment fragment) {
        this.b = new C0Z2M(this.c);
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        SearchGeneralFeedPresenter searchGeneralFeedPresenter = this.b;
        if (searchGeneralFeedPresenter != null) {
            searchGeneralFeedPresenter.sendRequest(Integer.valueOf(i), feedParam.getSearchKeyword());
        }
    }
}
