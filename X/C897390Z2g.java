package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.model.SearchLiveList;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897390Z2g extends C0Z3R<AbstractC1023460cdB<SearchLiveStruct, SearchLiveList>, BaseListPresenter<AbstractC1023460cdB<SearchLiveStruct, SearchLiveList>>> implements InterfaceC1351280l9v {
    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 preLoadView) {
        Intrinsics.checkNotNullParameter(preLoadView, "preLoadView");
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 9;
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.mPresenter = new C0Z3F<C895810YyO, SearchLiveStruct>() { // from class: X.0Z2e
            @Override // X.C0Z3F
            public final List<Aweme> getAwemeList() {
                List<Aweme> mutableList;
                C895810YyO c895810YyO = (C895810YyO) this.mModel;
                if (c895810YyO == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c895810YyO.getAwemeList())) == null) {
                    return new ArrayList();
                }
                return mutableList;
            }

            @Override // X.C0Z3F
            public final List<SearchLiveStruct> getItems() {
                List<SearchLiveStruct> items;
                AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
                if (abstractC1023460cdB == null || (items = abstractC1023460cdB.getItems()) == null) {
                    return new ArrayList();
                }
                return items;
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
                String strLIZIZ = C16EO.LIZIZ(liveAweme);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
                return strLIZIZ;
            }

            @Override // X.C0Z3F, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                super.onFailed(exc);
                C895810YyO c895810YyO = (C895810YyO) this.mModel;
                if (c895810YyO != null && !c895810YyO.e) {
                    c895810YyO.e = true;
                }
            }
        };
        return true;
    }

    public C897390Z2g(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        AbstractC1023460cdB<?, ?> abstractC1023460cdB2 = abstractC1023460cdB;
        this.mModel = abstractC1023460cdB2 instanceof C895810YyO ? abstractC1023460cdB2 : new C895810YyO(null, "", "", "", "keyword");
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Object searchKeyword = feedParam.getSearchKeyword();
        PRESENTER presenter = this.mPresenter;
        Intrinsics.checkNotNull(presenter);
        presenter.sendRequest(Integer.valueOf(i), searchKeyword);
    }
}
