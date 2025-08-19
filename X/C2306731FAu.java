package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleRecord;
import com.ss.android.ugc.aweme.commerce.mall.homepage.model.CompensationSource;
import com.ss.android.ugc.aweme.commerce.mall.homepage.model.RequestSource;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallAbstractBubbleResult;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBadgeFailReason;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1FAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306731FAu {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(MallBubbleMessage message) {
        MallBubbleRecord next;
        String strValueOf;
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator<MallBubbleRecord> it = C1FB0.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                MallBubbleRecord mallBubbleRecord = next;
                if (mallBubbleRecord.getMsgType() == message.getMsgType() && mallBubbleRecord.getMsgSubType() == message.getMsgSubType()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        MallBubbleRecord mallBubbleRecord2 = next;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message.getMsgType());
        sb.append('_');
        sb.append(message.getMsgSubType());
        linkedHashMap.put("bubble", StringBuilderCache.release(sb));
        linkedHashMap.put("bubble_type", String.valueOf(message.getMsgType()));
        linkedHashMap.put("bubble_sub_type", String.valueOf(message.getMsgSubType()));
        linkedHashMap.put("bubble_text", message.getText());
        linkedHashMap.put("every_day_show_times", String.valueOf(message.getEveryDayShowTimes()));
        linkedHashMap.put("max_show_time", String.valueOf(message.getMaxShowTimes()));
        linkedHashMap.put("show_seconds", String.valueOf(message.getShowSeconds()));
        linkedHashMap.put("component_id", message.getBubbleComponentId());
        String strValueOf2 = "0";
        if (mallBubbleRecord2 == null) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(mallBubbleRecord2.getTodayShowCount());
            strValueOf2 = String.valueOf(mallBubbleRecord2.getTotalShowCount());
        }
        linkedHashMap.put("today_showed_times", strValueOf);
        linkedHashMap.put("total_showed_times", strValueOf2);
        return linkedHashMap;
    }

    public static void LIZIZ(MallBubbleMessage bubbleMessage, MallAbstractBubbleResult result) {
        Intrinsics.checkNotNullParameter(bubbleMessage, "bubbleMessage");
        Intrinsics.checkNotNullParameter(result, "result");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TMEAI");
        linkedHashMap.put("source", "message_split");
        linkedHashMap.put("result", result.getValue());
        linkedHashMap.putAll(LIZ(bubbleMessage));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_abstract_bubble", linkedHashMap, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallAbstractBubble", "(Lcom/ss/android/ugc/aweme/commerce/mall/homepage/bubble/MallBubbleMessage;Lcom/ss/android/ugc/aweme/commerce/sdk/bubble/MallAbstractBubbleResult;)V", "0");
    }

    public static void LJFF(String source, String badgeType, String badgeText) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(badgeText, "badgeText");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TMEAI");
        jSONObject.put("source", source);
        jSONObject.put("badge_type", badgeType);
        jSONObject.put("badge_text", badgeText);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, "called");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_hide_badge", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallDotHide", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(MallBubbleMessage bubbleMessage, RequestSource requestSource, CompensationSource compensationSource) {
        Intrinsics.checkNotNullParameter(bubbleMessage, "bubbleMessage");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        Intrinsics.checkNotNullParameter(compensationSource, "compensationSource");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TMEAI");
        linkedHashMap.put("source", requestSource.getSource());
        linkedHashMap.put("compensation_source", compensationSource.getSource());
        linkedHashMap.putAll(LIZ(bubbleMessage));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_try_show_bubble", linkedHashMap, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallBubbleTryShow", "(Lcom/ss/android/ugc/aweme/commerce/mall/homepage/bubble/MallBubbleMessage;Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/RequestSource;Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/CompensationSource;)V", "0");
    }

    public static void LJI(C2306751FAw request, String badgeType, String badgeText) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(badgeText, "badgeText");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TMEAI");
        jSONObject.put("source", request.LJ);
        jSONObject.put("badge_type", badgeType);
        jSONObject.put("badge_text", badgeText);
        jSONObject.put("compensation_source", request.LJII.getSource());
        jSONObject.put("component_id", request.LIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_try_show_badge", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallDotTryShow", "(Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/BadgeShowRequest;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(MallBubbleMessage bubbleMessage, String source, CompensationSource compensationSource, String failReason) {
        Intrinsics.checkNotNullParameter(bubbleMessage, "bubbleMessage");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(compensationSource, "compensationSource");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TMEAI");
        linkedHashMap.put("source", source);
        linkedHashMap.putAll(LIZ(bubbleMessage));
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, failReason);
        linkedHashMap.put("compensation_source", compensationSource.getSource());
        linkedHashMap.put("interceptor", "mall");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_fail_show_bubble", linkedHashMap, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallBubbleFailShow", "(Lcom/ss/android/ugc/aweme/commerce/mall/homepage/bubble/MallBubbleMessage;Ljava/lang/String;Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/CompensationSource;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJ(C2306751FAw request, String badgeType, String badgeText, MallBadgeFailReason reason) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(badgeText, "badgeText");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TMEAI");
        jSONObject.put("source", request.LJ);
        jSONObject.put("badge_type", badgeType);
        jSONObject.put("badge_text", badgeText);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason.getValue());
        jSONObject.put("compensation_source", request.LJII.getSource());
        jSONObject.put("component_id", request.LIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_mall_fail_show_badge", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabMobHelper", "reportMallDotFailShow", "(Lcom/ss/android/ugc/aweme/commerce/mall/homepage/model/BadgeShowRequest;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/commerce/sdk/bubble/MallBadgeFailReason;)V", "0");
    }
}
