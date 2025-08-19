package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323900kRl {
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.d("logGuideFillProfileFlow", msg);
    }

    public static final void LIZIZ(String flowType, String eventType, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("flow_type", flowType);
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("multi_flow_type", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_flow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFillFlowManagerKt", "com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFillFlowManagerKt", "mobProfileFlow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
