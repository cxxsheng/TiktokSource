package X;

import com.bytedance.android.ad.rewarded.pitaya.RewardAdDayLevelFeatureUtils;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18rY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21458118rY {
    public static AbstractC21454518qy LIZ() {
        return (AbstractC21454518qy) BDAServiceManager.getService(AbstractC21454518qy.class, null);
    }

    public static JSONObject LIZIZ(C21433118nW c21433118nW, VideoCacheModel videoCacheModel) {
        Integer first;
        Integer first2;
        String requestId;
        Integer numValueOf;
        String type;
        Integer numLJFF;
        Integer numLIZJ;
        Integer numLIZ;
        Boolean boolLJIIIIZZ;
        Map<String, String> map;
        String str;
        Pair<Integer, String> rewardInfo;
        ExcitingAdParamsModel adParamsModel;
        String rewardInfo2;
        Pair<Integer, String> rewardInfo3;
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        VideoAd videoAd = videoCacheModel.getVideoAd();
        String str2 = RewardAdDayLevelFeatureUtils.LIZIZ;
        int iLIZIZ = RewardAdDayLevelFeatureUtils.LIZIZ("WATCH_FIRST_AD_TIMES", str2);
        int iLIZIZ2 = RewardAdDayLevelFeatureUtils.LIZIZ("WATCH_ONE_MORE_AD_TIMES", str2);
        int iLIZIZ3 = RewardAdDayLevelFeatureUtils.LIZIZ("WATCH_ONE_MORE_PANEL_TIMES", str2);
        int iLIZIZ4 = RewardAdDayLevelFeatureUtils.LIZIZ("CLICK_ONE_MORE_NEXT_TIMES", str2);
        Boolean boolLJII = null;
        if (videoAd != null && (adParamsModel = videoAd.getAdParamsModel()) != null && (rewardInfo2 = adParamsModel.getRewardInfo()) != null && (rewardInfo3 = ExtensionsKt.getRewardInfo(rewardInfo2)) != null) {
            first = rewardInfo3.getFirst();
        } else {
            first = null;
        }
        if (c21433118nW != null && (map = c21433118nW.LIZ) != null && (str = (String) ((ConcurrentHashMap) map).get("reward_info")) != null && (rewardInfo = ExtensionsKt.getRewardInfo(str)) != null) {
            first2 = rewardInfo.getFirst();
        } else {
            first2 = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (videoAd != null) {
            requestId = videoAd.getRequestId();
        } else {
            requestId = null;
        }
        ExtensionsKt.safePut(jSONObject, "req_id", requestId);
        ExtensionsKt.safePut(jSONObject, "current_amount", first);
        ExtensionsKt.safePut(jSONObject, "next_amount", first2);
        if (first != null && first2 != null && first.intValue() != 0) {
            ExtensionsKt.safePut(jSONObject, "amount_multiple", Float.valueOf(first2.intValue() / first.intValue()));
        }
        ExtensionsKt.safePut(jSONObject, "show_times", Integer.valueOf(videoCacheModel.getShowTimes()));
        ExtensionsKt.safePut(jSONObject, "show_times_without_change", Integer.valueOf(videoCacheModel.getShowTimesWithoutChangeAd()));
        if (videoAd != null) {
            numValueOf = Integer.valueOf(videoAd.getImageMode());
        } else {
            numValueOf = null;
        }
        ExtensionsKt.safePut(jSONObject, "image_mode", numValueOf);
        if (videoAd != null) {
            type = videoAd.getType();
        } else {
            type = null;
        }
        ExtensionsKt.safePut(jSONObject, "type", type);
        ExtensionsKt.safePut(jSONObject, "single_ad_stay_time", Long.valueOf(ExtensionsKt.millisecondsToSeconds(System.currentTimeMillis() - RewardAdDayLevelFeatureUtils.LJ)));
        ExtensionsKt.safePut(jSONObject, "all_ad_stay_time", Long.valueOf(ExtensionsKt.millisecondsToSeconds(System.currentTimeMillis() - RewardAdDayLevelFeatureUtils.LIZLLL)));
        ExtensionsKt.safePut(jSONObject, "today_first_ad_show", Integer.valueOf(iLIZIZ));
        ExtensionsKt.safePut(jSONObject, "today_next_ad_show", Integer.valueOf(iLIZIZ2));
        ExtensionsKt.safePut(jSONObject, "today_ad_show", Integer.valueOf(iLIZIZ + iLIZIZ2));
        ExtensionsKt.safePut(jSONObject, "today_next_ad_ctr", Float.valueOf(iLIZIZ4 / iLIZIZ3));
        ExtensionsKt.safePut(jSONObject, "today_next_panel_show", Integer.valueOf(iLIZIZ3));
        ExtensionsKt.putAll(jSONObject, (JSONObject) RewardAdDayLevelFeatureUtils.LJFF.getValue());
        AbstractC21454518qy abstractC21454518qyLIZ = LIZ();
        if (abstractC21454518qyLIZ != null) {
            numLJFF = abstractC21454518qyLIZ.LJFF();
        } else {
            numLJFF = null;
        }
        ExtensionsKt.safePut(jSONObject, "ohr_status", numLJFF);
        AbstractC21454518qy abstractC21454518qyLIZ2 = LIZ();
        if (abstractC21454518qyLIZ2 != null) {
            numLIZJ = abstractC21454518qyLIZ2.LIZJ();
        } else {
            numLIZJ = null;
        }
        ExtensionsKt.safePut(jSONObject, "har_status", numLIZJ);
        AbstractC21454518qy abstractC21454518qyLIZ3 = LIZ();
        if (abstractC21454518qyLIZ3 != null) {
            numLIZ = abstractC21454518qyLIZ3.LIZ();
        } else {
            numLIZ = null;
        }
        ExtensionsKt.safePut(jSONObject, "battery_level", numLIZ);
        AbstractC21454518qy abstractC21454518qyLIZ4 = LIZ();
        if (abstractC21454518qyLIZ4 != null) {
            boolLJIIIIZZ = abstractC21454518qyLIZ4.LJIIIIZZ();
        } else {
            boolLJIIIIZZ = null;
        }
        ExtensionsKt.safePut(jSONObject, "is_wifi", boolLJIIIIZZ);
        AbstractC21454518qy abstractC21454518qyLIZ5 = LIZ();
        if (abstractC21454518qyLIZ5 != null) {
            boolLJII = abstractC21454518qyLIZ5.LJII();
        }
        ExtensionsKt.safePut(jSONObject, "is_charging", boolLJII);
        return jSONObject;
    }
}
