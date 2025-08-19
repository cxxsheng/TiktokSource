package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeFeedTaskGuideService;
import com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardModel;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146630fpq {
    public static final C1146630fpq LIZ = new C1146630fpq();
    public static long LIZIZ = -1;

    public static String LIZIZ() {
        if (DowngradeFeedTaskGuideService.LIZ().isUseNewFeedCardFrame()) {
            return FeedTaskCardModel.LJII;
        }
        return FeedTaskGuideCardManager.LJ;
    }

    public static String LIZ() {
        if (DowngradeFeedTaskGuideService.LIZ().isUseNewFeedCardFrame()) {
            String str = FeedTaskCardModel.LJIIIIZZ;
            if (str != null) {
                return str;
            }
        } else {
            String str2 = FeedTaskGuideCardManager.LJFF;
            if (str2 != null) {
                return str2;
            }
        }
        return "";
    }

    public static void LJFF() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "feed_novel_card_revisit_recommendation");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("novel_bubble_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "onNovelBubbleClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LJI() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "feed_novel_card_revisit_recommendation");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("novel_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "onNovelBubbleShow", "(Ljava/lang/String;)V", "0");
    }

    public static void LJ(long j, String cardKey) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        String strLIZIZ = LIZIZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("card_key", cardKey);
        eventMapBuilderNewBuilder.appendParam("stay_time", j);
        eventMapBuilderNewBuilder.appendParam("log_id", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckycat_feed_task_card_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "onFeedTaskCardStayTime", "(Ljava/lang/String;J)V", "0");
    }

    public static void LJII(String enterMethod, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("novel_tab_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "onNovelTabEnter", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void onFeedTaskCardRemoveEvent(String cardKey, String reason) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("card_key", cardKey);
        eventMapBuilderNewBuilder.appendParam("remove_reason", reason);
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckycat_feed_task_card_remove", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "onFeedTaskCardRemoveEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void onFeedTaskConflictEvent(String cardKey, int i) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("card_key", cardKey);
        eventMapBuilderNewBuilder.appendParam("conflict_card_type", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckycat_feed_card_conflict", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "onFeedTaskConflictEvent", "(Ljava/lang/String;I)V", "0");
    }

    public final void onFeedTaskCardInsertEvent(String cardKey, boolean z, int i) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("card_key", cardKey);
        eventMapBuilderNewBuilder.appendParam("is_insert_again", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("insert_index", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckycat_feed_task_card_insert", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "onFeedTaskCardInsertEvent", "(Ljava/lang/String;ZI)V", "0");
    }

    public final void onPitayaPullFeedsCardEvent(JSONObject message, boolean z, String feedCardType) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(feedCardType, "feedCardType");
        try {
            String string = message.get("pitaya_trace_id").toString();
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String strLIZIZ = LIZIZ();
            Object obj = message.get(MiPushMessage.KEY_EXTRA);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("pitaya_trace_id", string);
            eventMapBuilderNewBuilder.appendParam("client_time", strValueOf);
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("pull_success", str);
            eventMapBuilderNewBuilder.appendParam("log_id", strLIZIZ);
            eventMapBuilderNewBuilder.appendParam("feed_card_type", feedCardType);
            eventMapBuilderNewBuilder.appendParam("ext_str", obj);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pitaya_pull_feeds_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "onPitayaPullFeedsCardEvent", "(Lorg/json/JSONObject;ZLjava/lang/String;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.tas7.fee203", "opipulfee2care", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("FeedTaskGuideCardMobHelper", O.C("onPitayaPullFeedsCard is called, error msg = ", th.getMessage()));
        }
    }

    public final void onFeedTaskCardShowStatusEvent(String cardKey, String status, String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(status, "status");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("card_key", cardKey);
        eventMapBuilderNewBuilder.appendParam("status", status);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("not_show_reason", str);
        eventMapBuilderNewBuilder.appendParam("is_pre_load", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("card_load_time", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("show_count", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckycat_feed_task_card_show_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "onFeedTaskCardShowStatusEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "0");
    }

    public final void onFeedTaskInsertServerEvent(String cardKey, String pageName, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("task_key", cardKey);
        eventMapBuilderNewBuilder.appendParam("page_name", pageName);
        eventMapBuilderNewBuilder.appendParam("log_id", LIZIZ());
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("type", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("object_name", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("object_id", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_task_insert_server", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "onFeedTaskInsertServerEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void onFeedTaskCardRequestEvent(String cardKey, boolean z, long j, boolean z2, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("card_key", cardKey);
        eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("is_retry", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("retry_times", i);
        eventMapBuilderNewBuilder.appendParam("error_code", i2);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckycat_feed_task_card_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardMobHelper", "onFeedTaskCardRequestEvent", "(Ljava/lang/String;ZJZIILjava/lang/String;)V", "0");
    }
}
