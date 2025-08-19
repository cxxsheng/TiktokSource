package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.154U, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C154U {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("activity_name", activityName);
        eventMapBuilderNewBuilder.appendParam("toast_name", activityName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("success_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.wechattask.WechatEventHelper", "com.ss.android.ugc.aweme.wechattask.WechatEventHelper", "successToastShow", "(Ljava/lang/String;)V", "0");
    }
}
