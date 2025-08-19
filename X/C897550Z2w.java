package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchInnerReRankModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897550Z2w extends C0Z3F<SearchInnerReRankModel, SearchMixFeed> {
    @Override // X.C0Z3F
    public final List<SearchMixFeed> getItems() {
        AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
        if (abstractC1023460cdB != null) {
            return abstractC1023460cdB.getItems();
        }
        return null;
    }

    @Override // X.C0Z3F
    public final List<Aweme> getAwemeList() {
        List items;
        AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
        if (abstractC1023460cdB != null) {
            items = abstractC1023460cdB.getItems();
        } else {
            items = null;
        }
        List<Aweme> listLJJZZI = C0YOB.LJJZZI(items);
        Intrinsics.checkNotNullExpressionValue(listLJJZZI, "getAwemes(...)");
        return listLJJZZI;
    }

    @Override // X.C0Z3F, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        K k;
        C0Z31 c0z31 = this.mPreLoadView;
        if (c0z31 != null) {
            c0z31.Sn(LJJLI());
        }
        boolean z = false;
        this.mRequesting = false;
        this.mIsPreLoad = false;
        T t2 = this.mModel;
        if (t2 == 0) {
            return;
        }
        int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
        if ((listQueryType != 1 && listQueryType != 4) || (k = this.mView) == 0) {
            return;
        }
        C0XH9 c0xh9 = (C0XH9) k;
        List<Aweme> awemeList = getAwemeList();
        if (((AbstractC1023460cdB) this.mModel).isHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
            z = true;
        }
        c0xh9.onLoadMoreResult(awemeList, z);
    }

    @Override // X.C0Z3F
    public final String LJJJLZIJ(SearchMixFeed searchMixFeed) {
        Aweme aweme;
        SearchMixFeed searchMixFeed2 = searchMixFeed;
        if (searchMixFeed2 != null && (aweme = searchMixFeed2.getAweme()) != null) {
            String strLIZIZ = C16EO.LIZIZ(aweme);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
            return strLIZIZ;
        }
        return "";
    }
}
