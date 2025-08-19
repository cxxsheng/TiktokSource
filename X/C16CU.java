package X;

import Y.AContinuationS687S0100000_42;
import bolts.Task;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.api.PoiFeedApi;
import com.ss.android.ugc.aweme.poi.bean.PoiAwemeFeedExtraParams;
import com.ss.android.ugc.aweme.poi.bean.PoiFeedPoiRankReqStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedPoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveySourceType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16CU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16CU extends C0Z3G<Aweme, PoiAwemeFeedResponse> {
    public boolean a;
    public final List<Aweme> b;
    public final String c;
    public final String d;
    public final String e;
    public int f;
    public int g;
    public final String h;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.a;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AwemeService.LJIJI().LLIIIZ(((Aweme) it.next()).m838clone());
        }
        return this.b;
    }

    public C16CU(FeedParam param) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = true;
        this.b = new ArrayList();
        this.c = param.getPoiFeedParam().getRankCode();
        this.d = param.getPoiFeedParam().getRankId();
        this.e = param.getPoiFeedParam().getRankPois();
        Integer nextCursor = param.getPoiFeedParam().getNextCursor();
        if (nextCursor != null) {
            iIntValue = nextCursor.intValue();
        } else {
            iIntValue = 0;
        }
        this.f = iIntValue;
        String strLIZJ = C1006140cBF.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getCurrentCityCode(...)");
        this.h = strLIZJ;
    }

    public final void LJIIZILJ(PoiAwemeFeedResponse poiAwemeFeedResponse) {
        boolean z;
        String strValueOf;
        PoiRankFeedResStruct poiRankFeedResStructLJJLL;
        List<PoiRankFeedPoiStruct> rank_pois;
        Object next;
        if (poiAwemeFeedResponse != null) {
            List<Aweme> awemes = poiAwemeFeedResponse.getAwemes();
            this.mIsNewDataEmpty = awemes.isEmpty();
            if (poiAwemeFeedResponse.getHasMore() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.a = z;
            this.f = poiAwemeFeedResponse.getNextCursor();
            if (this.mIsNewDataEmpty) {
                return;
            }
            if (this.mListQueryType == 1) {
                ((ArrayList) this.b).clear();
            }
            for (Aweme aweme : awemes) {
                if (aweme.getSimplePoiInfoStruct() == null && (poiRankFeedResStructLJJLL = poiAwemeFeedResponse.LJJLL()) != null && (rank_pois = poiRankFeedResStructLJJLL.getRank_pois()) != null) {
                    Iterator<T> it = rank_pois.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            List<String> itemIds = ((PoiRankFeedPoiStruct) next).getItemIds();
                            if (itemIds != null && CollectionsKt___CollectionsKt.contains(itemIds, aweme.getAid())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    PoiRankFeedPoiStruct poiRankFeedPoiStruct = (PoiRankFeedPoiStruct) next;
                    if (poiRankFeedPoiStruct != null) {
                        SimplePoiInfoStruct poiInfo = poiRankFeedPoiStruct.getPoiInfo();
                        if (poiInfo != null) {
                            poiInfo.setPoiServiceButtonStruct(poiRankFeedPoiStruct.getPoiServiceButton());
                        }
                        SimplePoiInfoStruct poiInfo2 = poiRankFeedPoiStruct.getPoiInfo();
                        if (poiInfo2 != null) {
                            poiInfo2.setRankUrl(poiRankFeedPoiStruct.getRankUrl());
                        }
                        SimplePoiInfoStruct poiInfo3 = poiRankFeedPoiStruct.getPoiInfo();
                        if (poiInfo3 != null) {
                            poiInfo3.setIndex(poiRankFeedPoiStruct.getRankIndex());
                        }
                        aweme.setSimplePoiInfoStruct(poiRankFeedPoiStruct.getPoiInfo());
                    }
                }
                SimplePoiInfoStruct simplePoiInfoStruct = aweme.getSimplePoiInfoStruct();
                if (simplePoiInfoStruct != null) {
                    SimplePoiInfoStruct simplePoiInfoStruct2 = aweme.getSimplePoiInfoStruct();
                    if (simplePoiInfoStruct2 == null || (strValueOf = simplePoiInfoStruct2.getIndex()) == null) {
                        int i = this.g + 1;
                        this.g = i;
                        strValueOf = String.valueOf(i);
                    }
                    simplePoiInfoStruct.setIndex(strValueOf);
                }
                ((ArrayList) this.b).add(aweme);
            }
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        PoiFeedApi.LIZ.getPoiAwemeFeed(15, this.f, 20, null, GsonProtectorUtils.toJson(gsonBuilder.create(), new PoiAwemeFeedExtraParams(SimpleLocationHelper.Companion.isLocationEnabled(), 0, this.h, new PoiFeedPoiRankReqStruct(this.d, this.c, null, null, null), null, null, "", null, "", 0, TagRateSurveySourceType.TAG_RATE_SURVEY_SOURCE_TYPE_COMMENT_LIST.getValue(), 0)), "", "", "", "", "", "", "", "").continueWith(new AContinuationS687S0100000_42(this, 7)).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        PoiFeedApi.LIZ.getPoiAwemeFeed(15, this.f, 20, null, GsonProtectorUtils.toJson(gsonBuilder.create(), new PoiAwemeFeedExtraParams(SimpleLocationHelper.Companion.isLocationEnabled(), 0, this.h, new PoiFeedPoiRankReqStruct(this.d, this.c, null, null, null), null, null, "", null, "", 0, TagRateSurveySourceType.TAG_RATE_SURVEY_SOURCE_TYPE_COMMENT_LIST.getValue(), 0)), "", "", "", "", "", "", "", "").continueWith(new AContinuationS687S0100000_42(this, 8)).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
    }
}
