package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tQK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1668970tQK {
    public static String LIZ = "slide";

    public static void LJIIJ(boolean z) {
        String str;
        if (z) {
            str = "click";
        } else {
            str = "slide";
        }
        LIZ = str;
    }

    public static void LIZIZ(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("small_window_enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fullscreen_small_window", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "enterFloatWinFullScreen", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String clickPosition) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("floating_setting_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "floatSettingGuideClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LJFF(String clickPosition) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_open_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobSettingGuideClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LJI(String clickPosition) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("click_position", clickPosition);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_guide_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobSmallWindowGuideClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LJII(String clickPosition) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("click_position", clickPosition);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hover_window_open_guide_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobSmallWindowPermissionsGuideClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LJIILIIL(boolean z) {
        String str;
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("to_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_small_window_mode_setting", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "switchMsgFloatWinSetting", "(Z)V", "0");
    }

    public static void LIZ(String eventType, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("event_type", eventType);
        eventMapBuilder.appendParam("small_window_enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_small_window_mode", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "dismissFloatWin", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(Long l, String str) {
        long jLongValue;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("small_window_enter_method", str);
        eventMapBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilder.appendParam("duration", jLongValue);
        eventMapBuilder.appendParam("small_window_type", "portrait");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_mode_duration", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "floatWinDuration", "(Ljava/lang/Long;Ljava/lang/String;)V", "0");
    }

    public static void LJ(String toastStatus, String str, String str2) {
        Intrinsics.checkNotNullParameter(toastStatus, "toastStatus");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("enter_method", str2);
        eventMapBuilder.appendParam("toast_status", toastStatus);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_status_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobPiPToastStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIIIZZ(Aweme aweme, String str, String str2) {
        if (aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            if (str == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("small_window_enter_method", str);
            eventMapBuilderNewBuilder.appendParam("is_small_window", 1);
            eventMapBuilderNewBuilder.appendParam("small_window_type", "portrait");
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_video_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobSmallWindowVideoPlay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    public static void LJIIIZ(Aweme aweme, String eventName, String str) {
        String aid;
        User author;
        String uid;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilder.appendParam("is_small_window", 1);
        eventMapBuilder.appendParam("small_window_enter_method", str);
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("group_id", aid);
        if (aweme != null && (author = aweme.getAuthor()) != null && (uid = author.getUid()) != null) {
            str2 = uid;
        }
        eventMapBuilder.appendParam("author_id", str2);
        eventMapBuilder.appendParam("small_window_type", "portrait");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobVideoNextOrPre", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJJI(Aweme aweme, String str, String str2) {
        if (aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            if (str == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("small_window_enter_method", str);
            eventMapBuilderNewBuilder.appendParam("is_small_window", 1);
            eventMapBuilderNewBuilder.appendParam("no_action_cnt", 999);
            eventMapBuilderNewBuilder.appendParam("small_window_type", "portrait");
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("autoslide_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "reportAutoSlideStatus", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    public static void LJIIL(String enterMethod, String str, Map map, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (z) {
            str2 = "open";
        } else {
            str2 = "off";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilder.appendParam("to_status", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_mode_setting", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "switchFloatWinSetting", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V", "0");
    }
}
