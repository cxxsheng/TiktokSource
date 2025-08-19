package X;

import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.api.PoiToastApi;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.helper.MiddlePageStatus;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.location.SubmitListener;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedMiddlePagePoiToastOptimizationInfoExp;
import com.ss.android.ugc.aweme.search.event.PushSearchPoiToastEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178660gfV {
    public static int LIZIZ;
    public static String LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static MiddlePageStatus LIZ = MiddlePageStatus.UNKNOWN;
    public static final C1178670gfW LJI = new SubmitListener() { // from class: X.0gfW
        @Override // com.ss.android.ugc.aweme.location.SubmitListener
        public final void onSubmit(LocationResult locationResult) throws JSONException {
            Intrinsics.checkNotNullParameter(locationResult, "locationResult");
            long jCurrentTimeMillis = System.currentTimeMillis();
            SearchFeedMiddlePagePoiToastOptimizationInfoExp searchFeedMiddlePagePoiToastOptimizationInfoExp = SearchFeedMiddlePagePoiToastOptimizationInfoExp.INSTANCE;
            int feedMiddlePageAppearFetchPoiToastInterval = searchFeedMiddlePagePoiToastOptimizationInfoExp.getConfig().getFeedMiddlePageAppearFetchPoiToastInterval() * 1000;
            int feedMiddlePageDisappearFetchPoiToastInterval = searchFeedMiddlePagePoiToastOptimizationInfoExp.getConfig().getFeedMiddlePageDisappearFetchPoiToastInterval() * 1000;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onsubmit, status is ");
            sb.append(C1178660gfV.LIZ);
            C1181130gjU.LIZJ("POI Toast Pull", StringBuilderCache.release(sb));
            if (C1178660gfV.LIZ != MiddlePageStatus.APPEAR && C1178660gfV.LIZ != MiddlePageStatus.RESUME && C1178660gfV.LIZ != MiddlePageStatus.COMPONENT_LOADED) {
                if (C1178660gfV.LIZ == MiddlePageStatus.DISAPPEAR) {
                    if (feedMiddlePageDisappearFetchPoiToastInterval == 0 || jCurrentTimeMillis - C1178660gfV.LJFF > feedMiddlePageDisappearFetchPoiToastInterval) {
                        C1178660gfV.LIZLLL("search_result", "location_change", true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (feedMiddlePageAppearFetchPoiToastInterval != 0 && jCurrentTimeMillis - C1178660gfV.LJ <= feedMiddlePageAppearFetchPoiToastInterval) {
                return;
            }
            C1178660gfV.LIZLLL("middle_page", "location_change", false);
        }
    };

    public static long LIZIZ() {
        long locationServerTime;
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-search_feed_middle_page_poi_toast_timestamp", "coyn");
        try {
            SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
            TokenCert tokenCertWith = TokenCert.Companion.with("bpea-search_feed_middle_page_poi_toast_timestamp");
            tokenCertWith.auth("coyn");
            LocationResult locationFromCache = instance.getLocationFromCache(tokenCertWith);
            if (locationFromCache != null) {
                locationServerTime = locationFromCache.getLocationServerTime();
            } else {
                locationServerTime = 0;
            }
            return locationServerTime;
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    public static boolean LIZ(SearchEnterParam searchEnterParam) {
        if (!ComplianceServiceProvider.businessService().isGuestMode() && SearchFeedMiddlePagePoiToastOptimizationInfoExp.INSTANCE.getConfig().getEnable() && Intrinsics.areEqual(C1168060gOP.LIZIZ(searchEnterParam).LJIJI(), "feed")) {
            return true;
        }
        return false;
    }

    public static void LIZJ(MiddlePageStatus middlePageStatus) throws JSONException {
        Intrinsics.checkNotNullParameter(middlePageStatus, "middlePageStatus");
        switch (C1169470gQg.LIZ[middlePageStatus.ordinal()]) {
            case 1:
                LIZ = MiddlePageStatus.CREATED;
                if (LIZIZ == 0) {
                    C1181130gjU.LIZJ("POI Toast Pull", "add submit listener");
                    boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-search_feed_middle_page_poi_toast_subscribe", "nclf");
                    try {
                        SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
                        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-search_feed_middle_page_poi_toast_subscribe");
                        tokenCertWith.auth("nclf");
                        instance.addSubmitNotification(tokenCertWith, LJI);
                    } finally {
                        if (zTransmitTokenInfo) {
                            BPEATransmit.restore();
                        }
                    }
                }
                LIZIZ++;
                return;
            case 2:
                LIZ = MiddlePageStatus.COMPONENT_LOADED;
                long jLIZIZ = LIZIZ();
                int lastLocateSucceedToFetchPoiToastInterval = SearchFeedMiddlePagePoiToastOptimizationInfoExp.INSTANCE.getConfig().getLastLocateSucceedToFetchPoiToastInterval() * 1000;
                if (jLIZIZ != 0) {
                    if (jLIZIZ <= 0) {
                        return;
                    }
                    if (lastLocateSucceedToFetchPoiToastInterval != 0 && System.currentTimeMillis() - jLIZIZ >= lastLocateSucceedToFetchPoiToastInterval) {
                        return;
                    }
                }
                LIZLLL("middle_page", "first_enter", false);
                return;
            case 3:
                if (LIZ != MiddlePageStatus.DESTROY && LIZ != MiddlePageStatus.UNKNOWN && LIZ != MiddlePageStatus.CREATED) {
                    LIZ = MiddlePageStatus.RESUME;
                    long jLIZIZ2 = LIZIZ();
                    int lastLocateSucceedToFetchPoiToastInterval2 = SearchFeedMiddlePagePoiToastOptimizationInfoExp.INSTANCE.getConfig().getLastLocateSucceedToFetchPoiToastInterval() * 1000;
                    if (jLIZIZ2 != 0) {
                        if (jLIZIZ2 <= 0) {
                            return;
                        }
                        if (lastLocateSucceedToFetchPoiToastInterval2 != 0 && System.currentTimeMillis() - jLIZIZ2 >= lastLocateSucceedToFetchPoiToastInterval2) {
                            return;
                        }
                    }
                    LIZLLL("middle_page", "back_to_foreground", false);
                    return;
                }
                return;
            case 4:
                if (LIZ != MiddlePageStatus.DESTROY && LIZ != MiddlePageStatus.UNKNOWN && LIZ != MiddlePageStatus.CREATED) {
                    LIZ = MiddlePageStatus.APPEAR;
                    SearchFeedMiddlePagePoiToastOptimizationInfoExp searchFeedMiddlePagePoiToastOptimizationInfoExp = SearchFeedMiddlePagePoiToastOptimizationInfoExp.INSTANCE;
                    if (System.currentTimeMillis() - LIZLLL < searchFeedMiddlePagePoiToastOptimizationInfoExp.getConfig().getFeedMiddlePagePoiToastValidInterval() * 1000) {
                        String str = LIZJ;
                        if (str == null) {
                            return;
                        }
                        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                            C1181130gjU.LIZJ("POI Toast Pull", "send toast to fe");
                            EventBusWrapper.post(new PushSearchPoiToastEvent(str, true));
                            return;
                        } else {
                            C1181130gjU.LIZJ("POI Toast Pull", "forbidden send caused by no permission");
                            return;
                        }
                    }
                    long jLIZIZ3 = LIZIZ();
                    int lastLocateSucceedToFetchPoiToastInterval3 = searchFeedMiddlePagePoiToastOptimizationInfoExp.getConfig().getLastLocateSucceedToFetchPoiToastInterval() * 1000;
                    if (jLIZIZ3 != 0) {
                        if (jLIZIZ3 <= 0) {
                            return;
                        }
                        if (lastLocateSucceedToFetchPoiToastInterval3 != 0 && System.currentTimeMillis() - jLIZIZ3 >= lastLocateSucceedToFetchPoiToastInterval3) {
                            return;
                        }
                    }
                    LIZLLL("middle_page", "cache_expired", false);
                    return;
                }
                return;
            case 5:
                LIZ = MiddlePageStatus.DISAPPEAR;
                return;
            case 6:
                LIZ = MiddlePageStatus.MULTIPAGE_DISAPPEAR;
                int i = LIZIZ;
                if (i > 0) {
                    LIZIZ = i - 1;
                }
                if (LIZIZ != 0) {
                    return;
                }
                LIZ = MiddlePageStatus.DESTROY;
                C1181130gjU.LIZJ("POI Toast Pull", "remove submit listener");
                SimpleLocationHelper.Companion.getINSTANCE().removeSubmitNotification(LJI);
                return;
            default:
                return;
        }
    }

    public static void LIZLLL(String str, String str2, final boolean z) throws JSONException {
        int i;
        if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
            C1181130gjU.LIZJ("POI Toast Pull", "forbidden request caused by no permission");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("toast_request_from", str);
            jSONObject.put("toast_request_reason", str2);
            if (C1IUN.LIZJ.LLLZLL()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("start_session", i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.poi149", "repoitoa", "java/lang/Exception", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C1181130gjU.LIZJ("POI Toast Pull", "request from " + str + ", shouldCache " + z);
        if (Intrinsics.areEqual(str, "middle_page")) {
            LJ = System.currentTimeMillis();
        } else {
            LJFF = System.currentTimeMillis();
        }
        PoiToastApi.LIZ.getClass();
        PoiToastApi value = PoiToastApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        value.getPoiToastInfo("90400", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).continueWith(new Continuation() { // from class: X.0gfU
            @Override // bolts.Continuation
            public final Object then(Task<SuggestWordResponse> task) {
                List<TypeWords> listLIZ;
                TypeWords typeWords;
                List<Word> listLIZLLL;
                Word word;
                Params params;
                CommentExtraInfo extraInfo;
                String toastInfo;
                if (task.isCompleted() && !task.isFaulted() && !task.isCancelled()) {
                    C1181130gjU.LIZJ("POI Toast Pull", "request success");
                    SuggestWordResponse result = task.getResult();
                    if (result != null && (listLIZ = result.LIZ()) != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (listLIZLLL = typeWords.LIZLLL()) != null && (word = (Word) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL)) != null && (params = word.getParams()) != null && (extraInfo = params.getExtraInfo()) != null && (toastInfo = extraInfo.getToastInfo()) != null) {
                        if (z) {
                            MiddlePageStatus middlePageStatus = C1178660gfV.LIZ;
                            C1178660gfV.LIZJ = toastInfo;
                            C1178660gfV.LIZLLL = System.currentTimeMillis();
                            return toastInfo;
                        }
                        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                            C1181130gjU.LIZJ("POI Toast Pull", "send toast to fe");
                            EventBusWrapper.post(new PushSearchPoiToastEvent(toastInfo, false));
                            return toastInfo;
                        }
                        C1181130gjU.LIZJ("POI Toast Pull", "forbidden send caused by no permission");
                        return toastInfo;
                    }
                    return null;
                }
                C1181130gjU.LIZJ("POI Toast Pull", "request failed");
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
