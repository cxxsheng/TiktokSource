package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRefreshMessage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678330tfQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, Aweme card, AlienCardTemplateRefreshMessage msg, String result) {
        String str2;
        String str3;
        FeedCardTemplateInfo feedCardTemplateInfo;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(result, "result");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String aid = card.getAid();
        String str4 = "";
        if (aid == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("enter_from", str);
        FeedEventCardInfo feedEventCardInfo = card.feedEventCardInfo;
        if (feedEventCardInfo == null || (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) == null || (str2 = feedCardTemplateInfo.feedCardUuid) == null) {
            str2 = "";
        }
        linkedHashMap.put("feed_card_uuid", str2);
        FeedEventCardInfo feedEventCardInfo2 = card.feedEventCardInfo;
        if (feedEventCardInfo2 == null || (str3 = feedEventCardInfo2.businessId) == null) {
            str3 = "";
        }
        linkedHashMap.put("business_id", str3);
        if (msg.LJFF) {
            str4 = "enter_front";
        } else {
            AlienCardTemplateRefreshMessage.AlienCardEventCastType alienCardEventCastType = msg.LIZ;
            if (alienCardEventCastType == AlienCardTemplateRefreshMessage.AlienCardEventCastType.UNICAST) {
                str4 = "unicast";
            } else if (alienCardEventCastType == AlienCardTemplateRefreshMessage.AlienCardEventCastType.MULTICAST) {
                str4 = "multicast";
            }
        }
        linkedHashMap.put("request_type", str4);
        linkedHashMap.put("result", result);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_card_bytelink_detail_result", linkedHashMap, "com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRealTimeTracker", "com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRealTimeTracker", "trackDetailResult", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/alien_card/real_time/AlienCardTemplateRefreshMessage;Ljava/lang/String;)V", "0");
    }
}
