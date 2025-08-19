package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.bubble.ability.listener.FailType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309221FKj extends C409901bq {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LJ(int i) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        ApmAgent.monitorStatusAndEvent("activity_tab_ug_server_time_check", i, eventJsonBuilderNewBuilder.build(), null, null);
    }

    @JvmStatic
    public static final void LIZLLL(int i, String activityTabId, String activityId) {
        int i2;
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", activityTabId);
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        if (i > 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("status", i2);
        eventMapBuilderNewBuilder.appendParam("code", i);
        LuckyActivityStageManager.INSTANCE.getClass();
        eventMapBuilderNewBuilder.appendParam(PrefetchConfigKt.toStringMap(LuckyActivityStageManager.LJ()));
        C409901bq.LIZ("homepage_activity_tab_create", eventMapBuilderNewBuilder.builder());
    }

    @JvmStatic
    public static final void LIZIZ(String tabId, String activityId, String tabName, String str, String cause) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(cause, "cause");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("component_id", str);
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        eventMapBuilderNewBuilder.appendParam("tab_name", tabName);
        eventMapBuilderNewBuilder.appendParam("cause", cause);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_activity_lottie_show_failed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.activitytab.monitor.HomePageActivityTabMonitor", "com.ss.android.ugc.aweme.activitytab.monitor.HomePageActivityTabMonitor", "mobLottieShowFailed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ(String tabId, String activityId, String bubbleId, String cid, String msg, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(msg, "msg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        eventMapBuilderNewBuilder.appendParam("bubble_id", bubbleId);
        eventMapBuilderNewBuilder.appendParam("cid", cid);
        if (z) {
            i = 0;
        } else if (Intrinsics.areEqual(msg, "hide_bubble")) {
            i = -10;
        } else if (Intrinsics.areEqual(msg, "bubble_frequency")) {
            i = 1;
        } else if (Intrinsics.areEqual(msg, FailType.HAS_OTHER_POPUP_WINDOW_SHOWING.getMessage())) {
            i = 2;
        } else if (Intrinsics.areEqual(msg, FailType.HAS_AWESOME_SPLASH_SHOWING.getMessage())) {
            i = 3;
        } else if (Intrinsics.areEqual(msg, FailType.HAS_BUBBLE_SHOWING.getMessage())) {
            i = 4;
        } else if (Intrinsics.areEqual(msg, FailType.TAB_NOT_FIND.getMessage())) {
            i = 5;
        } else if (Intrinsics.areEqual(msg, FailType.TAB_IS_HIDE.getMessage())) {
            i = 6;
        } else if (Intrinsics.areEqual(msg, FailType.BUBBLE_CREATE_FAIL.getMessage())) {
            i = 7;
        } else if (Intrinsics.areEqual(msg, FailType.POPVIEW_FAIL.getMessage())) {
            i = 8;
        } else if (Intrinsics.areEqual(msg, FailType.BUBBLE_BLOCKED.getMessage())) {
            i = 9;
        } else if (Intrinsics.areEqual(msg, FailType.BUBBLE_VERIFY_FAILED.getMessage())) {
            i = 10;
        } else if (Intrinsics.areEqual(msg, "failed_msg_text_empty")) {
            i = 11;
        } else if (Intrinsics.areEqual(msg, "in_tab")) {
            i = 12;
        } else if (Intrinsics.areEqual(msg, "activity_changed")) {
            i = 13;
        } else {
            i = -1;
        }
        eventMapBuilderNewBuilder.appendParam("code", i);
        C409901bq.LIZ("hp_activity_bubble_show", eventMapBuilderNewBuilder.builder());
    }
}
