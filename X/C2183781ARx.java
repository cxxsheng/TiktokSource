package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ARx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183781ARx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String businessId, String tabId, String errorMessage) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("business_id", businessId);
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, errorMessage);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_skylight_create", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.skylight.SkylightMobHelper", "com.ss.android.ugc.aweme.skylight.SkylightMobHelper", "mobSkylightCreate", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(int i, String businessId, String tabId, String fromStatus, String toStatus, String errorMessage) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(fromStatus, "fromStatus");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("business_id", businessId);
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("from_status", fromStatus);
        eventMapBuilderNewBuilder.appendParam("to_status", toStatus);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, errorMessage);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_skylight_status_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.skylight.SkylightMobHelper", "com.ss.android.ugc.aweme.skylight.SkylightMobHelper", "mobSkylightStatusChange", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
