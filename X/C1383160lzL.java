package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383160lzL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventType, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("in_douyidou", 1);
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("enter_method", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("location_auth_notification_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.mob.F2fLocationMob", "com.ss.android.ugc.aweme.face2face.mob.F2fLocationMob", "mobDouyinLocationDialogClick", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String eventType, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("in_douyidou", 1);
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("enter_method", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("gps_auth_notification_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.mob.F2fLocationMob", "com.ss.android.ugc.aweme.face2face.mob.F2fLocationMob", "mobGpsDialogClick", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
