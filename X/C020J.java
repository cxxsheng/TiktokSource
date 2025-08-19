package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.tab.smart.SmartPredictError;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.020J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C020J {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SmartPredictError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("smart_service_name", "smart_profile_behavior_predict");
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, error.name());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_smart_predict_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.smart.ProfileSmartUtil", "com.ss.android.ugc.aweme.profile.tab.smart.ProfileSmartUtil", "reportPredictError", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/tab/smart/SmartPredictError;)V", "0");
    }
}
