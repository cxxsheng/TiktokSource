package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256611DEa {
    @JvmStatic
    public static final void LIZIZ(int i, int i2, int i3, String errDesc, String pitayaTraceId) {
        Intrinsics.checkNotNullParameter(errDesc, "errDesc");
        Intrinsics.checkNotNullParameter(pitayaTraceId, "pitayaTraceId");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("hp_status", i);
        eventMapBuilder.appendParam("hp_err_code", i2);
        eventMapBuilder.appendParam("hp_error_desc", errDesc);
        eventMapBuilder.appendParam("hp_pitaya_trace_id", pitayaTraceId);
        eventMapBuilder.appendParam("hp_landing_limit_count", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_landing_strategy_result", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.main.landing.boot.mob.GeneralBootLandingMonitorHelper", "com.ss.android.ugc.aweme.main.landing.boot.mob.GeneralBootLandingMonitorHelper", "mobLandingStrategyResult", "(IILjava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZ(int i, int i2, String errDesc, String actionName, String pitayaTraceId) {
        Intrinsics.checkNotNullParameter(errDesc, "errDesc");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(pitayaTraceId, "pitayaTraceId");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("hp_status", i);
        eventMapBuilder.appendParam("hp_err_code", i2);
        eventMapBuilder.appendParam("hp_error_desc", errDesc);
        eventMapBuilder.appendParam("hp_action_name", actionName);
        eventMapBuilder.appendParam("hp_pitaya_trace_id", pitayaTraceId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_landing_config_pitaya_event_result", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.main.landing.boot.mob.GeneralBootLandingMonitorHelper", "com.ss.android.ugc.aweme.main.landing.boot.mob.GeneralBootLandingMonitorHelper", "mobLandingConfigPitayaEventResult", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
