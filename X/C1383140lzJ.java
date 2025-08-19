package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383140lzJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("in_douyidou", 0);
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("location_auth_notification_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fLocationMob", "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fLocationMob", "mobDouyinLocationDialogClick", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
