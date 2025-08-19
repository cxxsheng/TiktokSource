package X;

import android.os.Message;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWJ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YWJ extends AbstractC1023460cdB<SearchAggregateCommodity, SearchCommodityAggregateResponse> implements C0LMX {
    public final C1182040gkx a;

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
        SearchCommodityAggregateResponse searchCommodityAggregateResponse = this.a.p;
        if (searchCommodityAggregateResponse != null) {
            return searchCommodityAggregateResponse.getHasMore();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015c  */
    @Override // X.C0LMX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> getAwemeList() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 851
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YWJ.getAwemeList():java.util.List");
    }

    public C0YWJ(C1182040gkx viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        String keyword;
        Intrinsics.checkNotNullParameter(params, "params");
        ECSearchParam eCSearchParam = this.a.d;
        if (eCSearchParam != null) {
            keyword = eCSearchParam.getKeyword();
        } else {
            keyword = null;
        }
        return !TextUtils.isEmpty(keyword);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        C0YWK c0ywk;
        Intrinsics.checkNotNullParameter(params, "params");
        ESCommonList eSCommonList = this.a.h;
        if (eSCommonList != null && (c0ywk = eSCommonList.f) != null) {
            c0ywk.loadMore();
        }
    }

    public final void LJIIJJI(SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        Message messageObtainMessage = this.mHandler.obtainMessage(0);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        if (searchCommodityAggregateResponse != null) {
            if (searchCommodityAggregateResponse.status_code != 0) {
                messageObtainMessage.obj = new Exception("server error");
            } else {
                messageObtainMessage.obj = searchCommodityAggregateResponse;
            }
            this.mHandler.sendMessage(messageObtainMessage);
            return;
        }
        messageObtainMessage.obj = new Exception("network error");
        this.mHandler.sendMessage(messageObtainMessage);
    }
}
