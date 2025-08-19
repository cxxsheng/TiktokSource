package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309231FKk {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String tabName, String activityId, String str) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_type", "homepage_activity");
        eventMapBuilderNewBuilder.appendParam("tab_name", tabName);
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        eventMapBuilderNewBuilder.appendParam("notice_content", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_event_notice_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.activitytab.HomePageActivityMobHelper", "com.ss.android.ugc.aweme.activitytab.HomePageActivityMobHelper", "mobActivityNoticeShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
