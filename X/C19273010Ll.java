package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.AcquaintanceStatus;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19273010Ll {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (TextUtils.equals(str, C19272510Lg.LIZ())) {
            return "anchor";
        }
        return "guest";
    }

    public static String LIZ(Long l) {
        long value = AcquaintanceStatus.Friends.getValue();
        if (l != null && l.longValue() == value) {
            return "friends";
        }
        long value2 = AcquaintanceStatus.Private.getValue();
        if (l != null && l.longValue() == value2) {
            return "private";
        }
        long value3 = AcquaintanceStatus.Couples.getValue();
        if (l == null || l.longValue() != value3) {
            long value4 = AcquaintanceStatus.Bosom.getValue();
            if (l != null) {
                if (l.longValue() != value4) {
                    if (l.longValue() == 8) {
                        return "call";
                    }
                    return "";
                }
                return "double";
            }
            return "";
        }
        return "double";
    }

    public static void LJFF(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_name", str);
        eventMapBuilderNewBuilder.appendParam("sub_tab_name", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_share_video_sub_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "mobShareVideoSubTabShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams r5, com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab r6) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19273010Ll.LJI(com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams, com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab):void");
    }

    public static void LIZJ(String type, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("room_id", str);
        eventMapBuilderNewBuilder.appendParam("room_type", str2);
        eventMapBuilderNewBuilder.appendParam("status", "request");
        eventMapBuilderNewBuilder.appendParam("request_aweme_ids", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("co_play_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "mobFeedShareRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJII(String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "co_play");
        eventMapBuilderNewBuilder.appendParam("anchor_id", str2);
        eventMapBuilderNewBuilder.appendParam("live_room_id", str3);
        eventMapBuilderNewBuilder.appendParam("room_id", str4);
        eventMapBuilderNewBuilder.appendParam("is_host", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_live_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "onCoPlayLiveItemShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String type, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("room_id", str);
        eventMapBuilderNewBuilder.appendParam("room_type", str2);
        eventMapBuilderNewBuilder.appendParam("status", "failed");
        eventMapBuilderNewBuilder.appendParam("request_aweme_ids", str3);
        eventMapBuilderNewBuilder.appendParam("logid", "");
        eventMapBuilderNewBuilder.appendParam("error_code", str4);
        eventMapBuilderNewBuilder.appendParam("error_msg", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("co_play_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "mobFeedShareRequestFailure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJ(String type, String str, String str2, String str3, String str4, List list) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("room_id", str);
        eventMapBuilderNewBuilder.appendParam("room_type", str2);
        eventMapBuilderNewBuilder.appendParam("status", "success");
        eventMapBuilderNewBuilder.appendParam("logid", str4);
        eventMapBuilderNewBuilder.appendParam("request_aweme_ids", str3);
        if (list != null && !list.isEmpty()) {
            eventMapBuilderNewBuilder.appendParam("filtered_aweme_ids", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("co_play_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "mobFeedShareRequestSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "0");
    }

    public static void LJIIIIZZ(boolean z, String toUId, String conversationId, String enterFrom, String anchorId, String roomId, long j, String userType, String eventPage) {
        Intrinsics.checkNotNullParameter(toUId, "toUId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_event_page", "");
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("anchor_id", anchorId);
        eventMapBuilderNewBuilder.appendParam("room_id", roomId);
        eventMapBuilderNewBuilder.appendParam("privacy_status", LIZ(Long.valueOf(j)));
        eventMapBuilderNewBuilder.appendParam("platform", "chat_merge");
        eventMapBuilderNewBuilder.appendParam("invite_type", "message");
        eventMapBuilderNewBuilder.appendParam("user_type", LIZIZ(userType));
        eventMapBuilderNewBuilder.appendParam("event_page", eventPage);
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        eventMapBuilderNewBuilder.appendParam("conversation_id", conversationId);
        if (z) {
            eventMapBuilderNewBuilder.appendParam("to_user_id", toUId);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_invite", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "onSharePanelInvite", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
