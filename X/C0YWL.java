package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BizData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.LoadMoreConfig;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWL, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YWL extends AbstractC1023460cdB<SearchAggregateCommodity, SearchCommodityAggregateResponse> implements C0LMX {
    public final C1183260gmv a;

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1023460cdB
    public final List<SearchAggregateCommodity> getItems() {
        List<SearchAggregateCommodity> items = this.a.getItems();
        if (items == null) {
            return new ArrayList();
        }
        return items;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        BizData bizDataLJJLIIIJLJLI;
        LoadMoreConfig loadMoreConfig;
        ECSearchCommodityResponse eCSearchCommodityResponse = this.a.h;
        if (eCSearchCommodityResponse == null || (bizDataLJJLIIIJLJLI = eCSearchCommodityResponse.LJJLIIIJLJLI()) == null || (loadMoreConfig = bizDataLJJLIIIJLJLI.getLoadMoreConfig()) == null || !loadMoreConfig.getHasMore()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0133  */
    @Override // X.C0LMX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> getAwemeList() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YWL.getAwemeList():java.util.List");
    }

    public C0YWL(C1183260gmv viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        String keyword;
        Intrinsics.checkNotNullParameter(params, "params");
        ECSearchParam eCSearchParam = this.a.c;
        if (eCSearchParam != null) {
            keyword = eCSearchParam.getKeyword();
        } else {
            keyword = null;
        }
        return !TextUtils.isEmpty(keyword);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        ESCommonList eSCommonList;
        C0YWK c0ywk;
        Intrinsics.checkNotNullParameter(params, "params");
        WeakReference<ESCommonList> weakReference = this.a.d;
        if (weakReference != null && (eSCommonList = weakReference.get()) != null && (c0ywk = eSCommonList.f) != null) {
            c0ywk.loadMore();
        }
    }
}
