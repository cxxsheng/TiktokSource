package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lgo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553670Lgo {
    public static final void LIZ(String eventType, String errorType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, errorType);
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("detail_ultra_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.ultra.event.ErrorEventKt", "com.ss.android.ugc.aweme.detail.ultra.event.ErrorEventKt", "reportUltraDetailError", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
