package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import java.util.HashMap;

/* renamed from: X.0drl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070940drl {
    public static HashMap LIZ(Aweme aweme, String str) {
        HashMap map = new HashMap();
        map.put("enter_from", str);
        if (aweme != null) {
            if (aweme.isForwardAweme() && aweme.getForwardItem() != null) {
                aweme = aweme.getForwardItem();
            }
            map.put("author_id", aweme.getAuthorUid());
            map.put("group_id", aweme.getAid());
        }
        return map;
    }

    public static HashMap<String, String> LIZJ(Aweme aweme, String str) {
        HashMap<String, String> map = new HashMap<>();
        if (aweme != null && aweme.getAwemeType() == 13) {
            map.put("page_type", str);
            map.put("is_reposted", ProfileManager.VERSION);
            map.put("repost_comment_id", aweme.getForwardCommentId());
            map.put("from_group_id", aweme.getFromGroupId());
            map.put("from_user_id", aweme.getFromUserId());
            if (!TextUtils.isEmpty(aweme.getForwardGroupId())) {
                map.put("forward_group_id", aweme.getForwardGroupId());
            }
            if (!TextUtils.isEmpty(aweme.getForwardUserId())) {
                map.put("forward_user_id", aweme.getForwardUserId());
            }
        }
        return map;
    }

    public static EventJsonBuilder LIZIZ(EventJsonBuilder eventJsonBuilder, Aweme aweme, String str) {
        if (eventJsonBuilder == null) {
            eventJsonBuilder = new EventJsonBuilder();
        }
        if (aweme != null && aweme.getAwemeType() == 13) {
            eventJsonBuilder.addValuePair("page_type", str);
            eventJsonBuilder.addValuePair("is_reposted", ProfileManager.VERSION);
            eventJsonBuilder.addValuePair("repost_comment_id", aweme.getForwardCommentId());
            eventJsonBuilder.addValuePair("from_group_id", aweme.getFromGroupId());
            if (!TextUtils.isEmpty(aweme.getForwardGroupId())) {
                eventJsonBuilder.addValuePair("forward_group_id", aweme.getForwardGroupId());
            }
            if (!TextUtils.isEmpty(aweme.getForwardUserId())) {
                eventJsonBuilder.addValuePair("forward_user_id", aweme.getForwardUserId());
            }
        }
        return eventJsonBuilder;
    }

    public static void LIZLLL(String str, Aweme aweme, String str2, String str3, FeedLiveShareParams feedLiveShareParams) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(LIZ(aweme, str));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) LIZJ(aweme, str2));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) PoiServiceImpl.LLJJJJLIIL().LJLLI(aweme));
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        if (!TextUtils.isEmpty(null)) {
            eventMapBuilderNewBuilder.appendParam("from_group_id", (String) null);
        }
        if ("homepage_country".equals(str) && aweme.getAuthor() != null) {
            eventMapBuilderNewBuilder.appendParam("country_name", aweme.getAuthor().getRegion());
        }
        if (feedLiveShareParams != null) {
            if (!TextUtils.isEmpty(feedLiveShareParams.getWatchType())) {
                eventMapBuilderNewBuilder.appendParam("watch_type", feedLiveShareParams.getWatchType());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getRoomId())) {
                eventMapBuilderNewBuilder.appendParam("co_play_room_id", feedLiveShareParams.getRoomId());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getAnchorId())) {
                eventMapBuilderNewBuilder.appendParam("co_play_anchor_id", feedLiveShareParams.getAnchorId());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getPrivacyStatus())) {
                eventMapBuilderNewBuilder.appendParam("co_play_privacy_status", feedLiveShareParams.getPrivacyStatus());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayUserType())) {
                eventMapBuilderNewBuilder.appendParam("co_play_user_type", feedLiveShareParams.getCoPlayUserType());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayBelongUserType())) {
                eventMapBuilderNewBuilder.appendParam("co_play_belong_user_type", feedLiveShareParams.getCoPlayBelongUserType());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_repost_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.forward.statistics.ForwardStatistics", "com.ss.android.ugc.aweme.forward.statistics.ForwardStatistics", "sendClickRepostButtonEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feedliveshare/model/FeedLiveShareParams;)V", ProfileManager.VERSION);
    }

    public static void LJ(String str, Aweme aweme, String str2, String str3, boolean z, boolean z2, FeedLiveShareParams feedLiveShareParams) {
        String str4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(LIZ(aweme, str));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) LIZJ(aweme, str2));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) PoiServiceImpl.LLJJJJLIIL().LJLLI(aweme));
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_success", str4);
        eventMapBuilderNewBuilder.appendParam("is_text_empty", z2 ? 1 : 0);
        String str5 = null;
        if (!TextUtils.isEmpty(null)) {
            eventMapBuilderNewBuilder.appendParam("from_group_id", (String) null);
        }
        if (aweme != null) {
            if (aweme.getAwemeType() == 13) {
                eventMapBuilderNewBuilder.appendParam("from_user_id", aweme.getFromUserId());
            }
            eventMapBuilderNewBuilder.appendParam("folder_id", aweme.getFolderId());
            if (aweme.isStory()) {
                if (aweme.getAwemeType() == 0) {
                    str5 = "fast_video";
                } else {
                    str5 = "fast_photo";
                }
            }
            eventMapBuilderNewBuilder.appendParam("fast_type", str5);
            IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
            if (iAdAppendLogServiceLJIIIIZZ != null) {
                iAdAppendLogServiceLJIIIIZZ.LIZJ(aweme, eventMapBuilderNewBuilder);
            }
        }
        if (feedLiveShareParams != null) {
            if (!TextUtils.isEmpty(feedLiveShareParams.getWatchType())) {
                eventMapBuilderNewBuilder.appendParam("watch_type", feedLiveShareParams.getWatchType());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getRoomId())) {
                eventMapBuilderNewBuilder.appendParam("co_play_room_id", feedLiveShareParams.getRoomId());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getAnchorId())) {
                eventMapBuilderNewBuilder.appendParam("co_play_anchor_id", feedLiveShareParams.getAnchorId());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getPrivacyStatus())) {
                eventMapBuilderNewBuilder.appendParam("co_play_privacy_status", feedLiveShareParams.getPrivacyStatus());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayUserType())) {
                eventMapBuilderNewBuilder.appendParam("co_play_user_type", feedLiveShareParams.getCoPlayUserType());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayBelongUserType())) {
                eventMapBuilderNewBuilder.appendParam("co_play_belong_user_type", feedLiveShareParams.getCoPlayBelongUserType());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(UGCMonitor.TYPE_REPOST, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.forward.statistics.ForwardStatistics", "com.ss.android.ugc.aweme.forward.statistics.ForwardStatistics", "sendRepostEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lcom/ss/android/ugc/aweme/feedliveshare/model/FeedLiveShareParams;)V", ProfileManager.VERSION);
    }
}
