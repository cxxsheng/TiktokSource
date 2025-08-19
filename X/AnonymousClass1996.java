package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1996, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1996 {
    @JvmStatic
    public static final String LIZ(AwemeRawAd awemeRawAd) {
        Object objCreateFailure;
        AwemeAdData awemeAdData;
        String logExtra;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (awemeRawAd != null && (logExtra = awemeRawAd.getLogExtra()) != null) {
                linkedHashMap.put("log_extra", logExtra);
            }
            if (awemeRawAd != null && (awemeAdData = awemeRawAd.adData) != null) {
                linkedHashMap.put("shop_info", awemeAdData.getShopInfo());
                linkedHashMap.put("video_info", awemeAdData.getVideoInfo());
                linkedHashMap.put("video_id", awemeAdData.getVideoId());
                linkedHashMap.put("type", awemeAdData.getType());
                linkedHashMap.put(MiPushMessage.KEY_TITLE, awemeAdData.getTitle());
                linkedHashMap.put("source", awemeAdData.getSource());
                linkedHashMap.put("qpon_infos", awemeAdData.getQponInfos());
                linkedHashMap.put("product_infos", awemeAdData.getProductInfos());
                linkedHashMap.put("open_url", awemeAdData.getOpenUrl());
                linkedHashMap.put("live_room_info", awemeAdData.getLiveRoomInfo());
                linkedHashMap.put("live_room", Integer.valueOf(awemeAdData.getLiveRoom()));
                linkedHashMap.put("live_action_extra", awemeAdData.getLiveActionExtra());
                linkedHashMap.put("image_mode", Integer.valueOf(awemeAdData.getImageMode()));
                linkedHashMap.put("group_type", Integer.valueOf(awemeAdData.getGroupType()));
                linkedHashMap.put("external_action", Integer.valueOf(awemeAdData.getExternalAction()));
                linkedHashMap.put("customer_id", awemeAdData.getCustomerId());
                linkedHashMap.put("creative_id", awemeAdData.getCreativeId());
                linkedHashMap.put("avatar_url", awemeAdData.getAvatarUrl());
                linkedHashMap.put("aggregate_ab_params", awemeAdData.getAggregateAbParams());
                linkedHashMap.put("agg_params", awemeAdData.getAggParams());
                linkedHashMap.put("agg_open_url", awemeAdData.getAggOpenUrl());
                linkedHashMap.put("ad_qpons", awemeAdData.getMAdQpons());
                linkedHashMap.put("ad_id", awemeAdData.getAdId());
            }
            objCreateFailure = new Gson().toJson(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ad_data", linkedHashMap)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.pre162", "gen1qia1chu3pre1ind", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = "";
        }
        return (String) objCreateFailure;
    }
}
