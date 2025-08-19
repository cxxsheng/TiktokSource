package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.UriUtilKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877950YPm {
    public static final C877950YPm LIZ = new C877950YPm();

    public static Map LIZ(Aweme aweme) {
        String authorUid;
        String productId;
        String aid;
        String productId2;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("enter_from", "general_search");
        pairArr[1] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
        String creativeIdStr = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        pairArr[2] = TuplesKt.to("author_id", authorUid);
        if (aweme != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            productId = awemeRawAdLIZIZ4.getProductId();
        } else {
            productId = null;
        }
        pairArr[3] = TuplesKt.to("commodity_id", productId);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[4] = TuplesKt.to("group_id", aid);
        if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            productId2 = awemeRawAdLIZIZ3.getProductId();
        } else {
            productId2 = null;
        }
        pairArr[5] = TuplesKt.to("product_id", productId2);
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        pairArr[6] = TuplesKt.to("log_extra", logExtra);
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        }
        pairArr[7] = TuplesKt.to("value", creativeIdStr);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static String LIZIZ(Aweme aweme, String str, String str2) {
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_id", str2);
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                creativeId = awemeRawAdLIZIZ.getCreativeId();
            } else {
                creativeId = null;
            }
            jSONObject.put("search_result_id", creativeId);
            jSONObject.put("search_method", "video_card");
            Result.m1866constructorimpl(jSONObject.put("search_keyword", str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.log.ads22", "buseap", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static void LIZJ(String keyWord, int i, Aweme aweme, String searchId) {
        AwemeRawAd awemeRawAdLIZIZ;
        String openUrl;
        String str;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        String logExtra = null;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (openUrl = awemeRawAdLIZIZ.getOpenUrl()) != null && UriUtilKt.LIZJ(openUrl)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                logExtra = awemeRawAdLIZIZ2.getLogExtra();
            }
            linkedHashMap.put("log_extra", logExtra);
            LIZ.getClass();
            linkedHashMap.put("search_params", LIZIZ(aweme, keyWord, searchId));
            if (i == 0) {
                str = "shopping_cart";
            } else {
                str = "open_url";
            }
            linkedHashMap.put("ecom_entrance_form", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("product_entrance_click", (Map<String, String>) MapsKt__MapsKt.plus(linkedHashMap, LIZ(aweme)), "com.ss.android.ugc.aweme.commercialize.log.AdSearchEcommerceLog", "com.ss.android.ugc.aweme.commercialize.log.AdSearchEcommerceLog", "logEcomEntranceClick", "(ILcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    public static void LIZLLL(String keyWord, int i, Aweme aweme, String searchId) {
        AwemeRawAd awemeRawAdLIZIZ;
        String openUrl;
        String str;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        String logExtra = null;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (openUrl = awemeRawAdLIZIZ.getOpenUrl()) != null && UriUtilKt.LIZJ(openUrl)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                logExtra = awemeRawAdLIZIZ2.getLogExtra();
            }
            linkedHashMap.put("log_extra", logExtra);
            LIZ.getClass();
            linkedHashMap.put("search_params", LIZIZ(aweme, keyWord, searchId));
            if (i == 0) {
                str = "shopping_cart";
            } else {
                str = "video_cart_tag";
            }
            linkedHashMap.put("ecom_entrance_form", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("product_entrance_show", (Map<String, String>) MapsKt__MapsKt.plus(linkedHashMap, LIZ(aweme)), "com.ss.android.ugc.aweme.commercialize.log.AdSearchEcommerceLog", "com.ss.android.ugc.aweme.commercialize.log.AdSearchEcommerceLog", "logEcomEntranceShow", "(ILcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }
}
