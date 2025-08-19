package X;

import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateFlowFeedApi;
import com.ss.android.ugc.aweme.poi.rate.model.PoiRateFlowFeedRequestParams;
import com.ss.android.ugc.aweme.poi.rate.model.PoiRateFlowFeedResponse;
import com.ss.android.ugc.aweme.poi.rate.model.PoiTagRateStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.166z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207642166z extends C0Z3G<Aweme, PoiRateFlowFeedResponse> {
    public final PoiRateFlowFeedApi a;

    public C207642166z() {
        this(0);
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        PoiRateFlowFeedResponse poiRateFlowFeedResponse = (PoiRateFlowFeedResponse) this.mData;
        if (poiRateFlowFeedResponse != null) {
            return poiRateFlowFeedResponse.getHasMore();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<PoiTagRateStruct> rates;
        ArrayList arrayList = new ArrayList();
        PoiRateFlowFeedResponse poiRateFlowFeedResponse = (PoiRateFlowFeedResponse) this.mData;
        if (poiRateFlowFeedResponse != null && (rates = poiRateFlowFeedResponse.getRates()) != null) {
            for (PoiTagRateStruct poiTagRateStruct : rates) {
                if (poiTagRateStruct.getAwemeInfo() != null) {
                    Aweme awemeInfo = poiTagRateStruct.getAwemeInfo();
                    Intrinsics.checkNotNull(awemeInfo);
                    arrayList.add(awemeInfo);
                }
            }
        }
        return arrayList;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2) {
            return true;
        }
        return false;
    }

    public C207642166z(int i) {
        PoiRateFlowFeedApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(PoiRateFlowFeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        PoiRateFlowFeedApi api = (PoiRateFlowFeedApi) objCreate;
        Intrinsics.checkNotNullParameter(api, "api");
        this.a = api;
        new ArrayList();
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        PoiRateFlowFeedRequestParams poiRateFlowFeedRequestParams;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if ((obj instanceof PoiRateFlowFeedRequestParams) && (poiRateFlowFeedRequestParams = (PoiRateFlowFeedRequestParams) obj) != null) {
            this.a.getRateFlowFeedResponse(poiRateFlowFeedRequestParams.getPoiId(), poiRateFlowFeedRequestParams.getLabelType(), poiRateFlowFeedRequestParams.getLabelId(), "", 0L, 20, 0).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.poi.rate.model.PoiRateFlowFeedResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<PoiTagRateStruct> rates;
        List<PoiTagRateStruct> listEmptyList;
        boolean hasMore;
        ?? r4 = (PoiRateFlowFeedResponse) obj;
        int i = this.mListQueryType;
        if (i != 1) {
            if (i == 4) {
                PoiRateFlowFeedResponse poiRateFlowFeedResponse = (PoiRateFlowFeedResponse) this.mData;
                int nextCursor = 0;
                if (poiRateFlowFeedResponse != null) {
                    if (r4 != 0) {
                        hasMore = r4.getHasMore();
                    } else {
                        hasMore = false;
                    }
                    poiRateFlowFeedResponse.setHasMore(hasMore);
                }
                PoiRateFlowFeedResponse poiRateFlowFeedResponse2 = (PoiRateFlowFeedResponse) this.mData;
                if (poiRateFlowFeedResponse2 != null) {
                    if (r4 != 0) {
                        nextCursor = r4.getNextCursor();
                    }
                    poiRateFlowFeedResponse2.setNextCursor(nextCursor);
                }
                PoiRateFlowFeedResponse poiRateFlowFeedResponse3 = (PoiRateFlowFeedResponse) this.mData;
                if (poiRateFlowFeedResponse3 != null && (rates = poiRateFlowFeedResponse3.getRates()) != null) {
                    if (r4 == 0 || (listEmptyList = r4.getRates()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    rates.addAll(listEmptyList);
                    return;
                }
                return;
            }
            return;
        }
        this.mData = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        PoiRateFlowFeedRequestParams poiRateFlowFeedRequestParams;
        long nextCursor;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if ((obj instanceof PoiRateFlowFeedRequestParams) && (poiRateFlowFeedRequestParams = (PoiRateFlowFeedRequestParams) obj) != null) {
            PoiRateFlowFeedApi poiRateFlowFeedApi = this.a;
            String poiId = poiRateFlowFeedRequestParams.getPoiId();
            int labelType = poiRateFlowFeedRequestParams.getLabelType();
            long labelId = poiRateFlowFeedRequestParams.getLabelId();
            PoiRateFlowFeedResponse poiRateFlowFeedResponse = (PoiRateFlowFeedResponse) this.mData;
            if (poiRateFlowFeedResponse != null) {
                nextCursor = poiRateFlowFeedResponse.getNextCursor();
            } else {
                nextCursor = 0;
            }
            poiRateFlowFeedApi.getRateFlowFeedResponse(poiId, labelType, labelId, "", nextCursor, 20, 0).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
        }
    }
}
