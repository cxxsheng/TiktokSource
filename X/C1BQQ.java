package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQQ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BQQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String tabId, String url, String enterFrom, String enterMethod, String enterScene, String pitayaTraceId, String strategyId, String strategyType, Map map) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterScene, "enterScene");
        Intrinsics.checkNotNullParameter(pitayaTraceId, "pitayaTraceId");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(strategyType, "strategyType");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("hp_tab_id", tabId);
        eventMapBuilder.appendParam("hp_url", url);
        eventMapBuilder.appendParam("hp_enter_from", enterFrom);
        eventMapBuilder.appendParam("hp_enter_method", enterMethod);
        eventMapBuilder.appendParam("hp_enter_scene", enterScene);
        eventMapBuilder.appendParam("hp_landing_pitaya_trace_id", pitayaTraceId);
        eventMapBuilder.appendParam("hp_landing_strategy_id", strategyId);
        eventMapBuilder.appendParam("hp_landing_strategy_type", strategyType);
        eventMapBuilder.appendParam("biz_params", map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_landing_enter", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.main.landing.boot.mob.GeneralBootLandingMobHelper", "com.ss.android.ugc.aweme.main.landing.boot.mob.GeneralBootLandingMobHelper", "reportTriggerLanding", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public static void LIZ(String enterFrom, String enterMethod, String tabId, String activityId, String url, int i, String cause, String enterScene, String pitayaTraceId, String strategyId, String strategyType, Map map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(enterScene, "enterScene");
        Intrinsics.checkNotNullParameter(pitayaTraceId, "pitayaTraceId");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(strategyType, "strategyType");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("hp_enter_from", enterFrom);
        eventMapBuilder.appendParam("hp_enter_method", enterMethod);
        eventMapBuilder.appendParam("hp_tab_id", tabId);
        eventMapBuilder.appendParam("hp_url", url);
        eventMapBuilder.appendParam("hp_state", i);
        eventMapBuilder.appendParam("hp_cause", cause);
        eventMapBuilder.appendParam("hp_enter_scene", enterScene);
        eventMapBuilder.appendParam("hp_landing_pitaya_trace_id", pitayaTraceId);
        eventMapBuilder.appendParam("hp_landing_strategy_id", strategyId);
        eventMapBuilder.appendParam("hp_landing_strategy_type", strategyType);
        eventMapBuilder.appendParam("biz_params", map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_landing_finish", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.main.landing.boot.mob.GeneralBootLandingMobHelper", "com.ss.android.ugc.aweme.main.landing.boot.mob.GeneralBootLandingMobHelper", "reportLandingState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
