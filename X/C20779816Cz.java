package X;

import Y.AConsumerS129S0100000_42;
import android.os.SystemClock;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.ui.bottom.widget.helper.PoiFeedHelper;
import com.ss.android.ugc.aweme.feed.utils.TradeDouDurationManager;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.bean.PoiAwemeFeedExtraParams;
import com.ss.android.ugc.aweme.poi.bean.PoiFeedPoiRankReqStruct;
import com.ss.android.ugc.aweme.poi.dou.api.PoiDouDiscountApi;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedPoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveySourceType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS65S0100100_42;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.16Cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20779816Cz extends C0Z3G<Aweme, PoiAwemeFeedResponse> {
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public long h;
    public final List<Aweme> i;
    public final CopyOnWriteArrayList<PoiRankFeedPoiStruct> j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f4262m;
    public final boolean n;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((PoiAwemeFeedResponse) t2).getHasMore() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        if (this.n && this.j.size() > 0 && ((ArrayList) this.i).size() == 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.h = 0L;
        PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct = null;
        resetLoadingStatus(null);
        String str = this.a;
        String str2 = this.b;
        int i = this.c;
        String str3 = this.d;
        String str4 = this.e;
        String str5 = this.f;
        String str6 = this.g;
        this.k = true;
        PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct2 = new PoiFeedPoiRankReqStruct(null, null, str2, str5, str6);
        if (this.n) {
            poiFeedPoiRankReqStruct = new PoiFeedPoiRankReqStruct(null, str4, str2, str5, str6);
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        String json = GsonProtectorUtils.toJson(gsonBuilder.create(), new PoiAwemeFeedExtraParams(SimpleLocationHelper.Companion.isLocationEnabled(), 0, str3, poiFeedPoiRankReqStruct, poiFeedPoiRankReqStruct2, null, "", null, "", 0, TagRateSurveySourceType.TAG_RATE_SURVEY_SOURCE_TYPE_COMMENT_LIST.getValue(), 0));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        PoiDouDiscountApi.LIZ.getClass();
        PoiDouDiscountApi poiDouDiscountApiLIZ = C1908610zeq.LIZ();
        long j = this.h;
        Intrinsics.checkNotNull(json);
        poiDouDiscountApiLIZ.requestPoiTradeGoodsFoodsRecommendAwemeList(i, str, j, 5, json).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS65S0100100_42(this, jElapsedRealtime, 3), 82), new AConsumerS129S0100000_42((Function1) new ALambdaS65S0100100_42(this, jElapsedRealtime, 4), 82));
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        int iMin;
        Observable<PoiAwemeFeedResponse> observableRequestIPPoiRankRecommendAwemeList;
        String poiId;
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = this.n;
        if (z && this.k) {
            return;
        }
        PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct = null;
        if (z) {
            PoiContentSetting.LIZ.getClass();
            C0KNV c0knv = (C0KNV) SettingsManager.getInstance().getValueSafely("poi_content_setting", C0KNV.class, null);
            if (c0knv != null) {
                iMin = c0knv.LJIIIZ();
            } else {
                iMin = 5;
            }
            if (this.l) {
                int size = 10 - this.j.size();
                if (size <= 1) {
                    iMin = 1;
                } else {
                    iMin = Math.min(size, iMin);
                }
            }
        } else {
            iMin = 20;
        }
        String str = this.a;
        String str2 = this.b;
        int i = this.c;
        String str3 = this.d;
        String str4 = this.e;
        String str5 = this.f;
        String str6 = this.g;
        this.k = true;
        resetLoadingStatus(null);
        PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct2 = new PoiFeedPoiRankReqStruct(null, null, str2, str5, str6);
        if (this.n) {
            poiFeedPoiRankReqStruct = new PoiFeedPoiRankReqStruct(null, str4, str2, str5, str6);
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        String json = GsonProtectorUtils.toJson(gsonBuilder.create(), new PoiAwemeFeedExtraParams(SimpleLocationHelper.Companion.isLocationEnabled(), 0, str3, poiFeedPoiRankReqStruct, poiFeedPoiRankReqStruct2, null, "", null, "", 0, TagRateSurveySourceType.TAG_RATE_SURVEY_SOURCE_TYPE_COMMENT_LIST.getValue(), 0));
        int i2 = this.f4262m;
        PoiRankFeedResStruct.Companion.getClass();
        if (i2 != PoiRankFeedResStruct.RANK_TYPE_IP_SCENE && this.f4262m != PoiRankFeedResStruct.RANK_TYPE_IP_BRAND) {
            PoiDouDiscountApi.LIZ.getClass();
            PoiDouDiscountApi poiDouDiscountApiLIZ = C1908610zeq.LIZ();
            long j = this.h;
            Intrinsics.checkNotNull(json);
            observableRequestIPPoiRankRecommendAwemeList = poiDouDiscountApiLIZ.requestPoiTradeGoodsFoodsRecommendAwemeList(i, str, j, iMin, json);
        } else {
            JSONArray jSONArray = new JSONArray();
            Iterator it = new ArrayList(this.j).iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int i4 = i3 + 1;
                PoiRankFeedPoiStruct poiRankFeedPoiStruct = (PoiRankFeedPoiStruct) it.next();
                if (i3 >= 100) {
                    break;
                }
                SimplePoiInfoStruct poiInfo = poiRankFeedPoiStruct.getPoiInfo();
                if (poiInfo != null && (poiId = poiInfo.getPoiId()) != null) {
                    jSONArray.put(poiId);
                }
                i3 = i4;
            }
            PoiDouDiscountApi.LIZ.getClass();
            PoiDouDiscountApi poiDouDiscountApiLIZ2 = C1908610zeq.LIZ();
            long j2 = this.h;
            Intrinsics.checkNotNull(json);
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            observableRequestIPPoiRankRecommendAwemeList = poiDouDiscountApiLIZ2.requestIPPoiRankRecommendAwemeList(i, str, string, j2, iMin, json);
        }
        observableRequestIPPoiRankRecommendAwemeList.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 402), 82), new AConsumerS129S0100000_42((Function1) new ALambdaS924S0100000_40(this, 209), 82));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0128  */
    @Override // X.C0G80
    /* renamed from: LJIIZILJ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse r19) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20779816Cz.handleData(com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse):void");
    }

    public final void LJIJJ(int i, String str, String str2, String str3, Long l) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("request_id", str);
        eventMapBuilderNewBuilder.appendParam("result", str2);
        eventMapBuilderNewBuilder.appendParam("error_msg", str3);
        eventMapBuilderNewBuilder.appendParam("total_duration", l);
        eventMapBuilderNewBuilder.appendParam("is_preload_request", "0");
        eventMapBuilderNewBuilder.appendParam("aweme_count", i);
        String str4 = TradeDouDurationManager.LIZ;
        eventMapBuilderNewBuilder.appendParam("scene_type", this.c);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("dou_discount_feed_network_status", mapBuilder);
    }

    public C20779816Cz(int i, String poiId, String awemeId, String cityCode, String rankCode, String extra, String transExtra) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        Intrinsics.checkNotNullParameter(rankCode, "rankCode");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(transExtra, "transExtra");
        this.a = poiId;
        this.b = awemeId;
        this.c = i;
        this.d = cityCode;
        this.e = rankCode;
        this.f = extra;
        this.g = transExtra;
        this.i = new ArrayList();
        this.j = new CopyOnWriteArrayList<>();
        PoiRankFeedResStruct.Companion.getClass();
        this.f4262m = PoiRankFeedResStruct.RANK_TYPE_DATA;
        this.n = PoiFeedHelper.LIZJ(i);
    }
}
