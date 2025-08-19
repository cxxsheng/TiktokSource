package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Z2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897400Z2h extends C0Z3R<C895820YyP, C897360Z2d> implements InterfaceC1351280l9v {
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

    public C897400Z2h(AbstractC1023460cdB abstractC1023460cdB) {
        this.mModel = abstractC1023460cdB instanceof C895820YyP ? abstractC1023460cdB : new C895820YyP(null);
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean init(Fragment fragment) {
        this.mPresenter = new C0Z3F<C895820YyP, SearchLiveStruct>() { // from class: X.0Z2d
            @Override // X.C0Z3F
            public final List<Aweme> getAwemeList() {
                T t2 = this.mModel;
                if (t2 != 0) {
                    return ((SearchLiveModel) t2).getAwemeList();
                }
                return new ArrayList();
            }

            @Override // X.C0Z3F
            public final List<SearchLiveStruct> getItems() {
                T t2 = this.mModel;
                if (t2 != 0) {
                    return ((AbstractC1023460cdB) t2).getItems();
                }
                return new ArrayList();
            }

            @Override // X.C0Z3F
            public final String LJJJLZIJ(SearchLiveStruct searchLiveStruct) {
                Aweme liveAweme;
                SearchLiveStruct searchLiveStruct2 = searchLiveStruct;
                if (searchLiveStruct2 != null) {
                    liveAweme = searchLiveStruct2.getLiveAweme();
                } else {
                    liveAweme = null;
                }
                return C16EO.LIZIZ(liveAweme);
            }
        };
        return true;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        this.mPresenter.sendRequest(Integer.valueOf(i), feedParam.getSearchKeyword());
    }
}
