package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cZ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020880cZ1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, int i2, String errorMessage, String errorType) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", 1);
        eventMapBuilderNewBuilder.appendParam("request_error_code", i);
        eventMapBuilderNewBuilder.appendParam("request_error_message", errorMessage);
        eventMapBuilderNewBuilder.appendParam("request_error_type", errorType);
        eventMapBuilderNewBuilder.appendParam("cache_count", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_disaster_recovery_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed_disaster_recovery.FeedDisasterEventHelper", "com.ss.android.ugc.aweme.feed_disaster_recovery.FeedDisasterEventHelper", "reportRecoverySuccess", "(ILjava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LIZ(int i, String errorMessage, String errorType, String failReason) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", 0);
        eventMapBuilderNewBuilder.appendParam("request_error_code", i);
        eventMapBuilderNewBuilder.appendParam("request_error_message", errorMessage);
        eventMapBuilderNewBuilder.appendParam("request_error_type", errorType);
        eventMapBuilderNewBuilder.appendParam("fail_reason", failReason);
        eventMapBuilderNewBuilder.appendParam("cache_count", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_disaster_recovery_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed_disaster_recovery.FeedDisasterEventHelper", "com.ss.android.ugc.aweme.feed_disaster_recovery.FeedDisasterEventHelper", "reportRecoveryFail", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }
}
