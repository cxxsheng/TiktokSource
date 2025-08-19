package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20219013xB {
    public static final long LIZ = 86400000;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZ(String duplicateType, String str, String str2, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(duplicateType, "duplicateType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow_feed_global_duplicate -> aid: ");
        sb.append(str2);
        sb.append("; shown on: ");
        sb.append(str);
        sb.append("; isFromSort: ");
        sb.append(bool);
        sb.append("; isForceInsert: ");
        sb.append(bool2);
        CrashlyticsWrapper.log("FollowMonitor", StringBuilderCache.release(sb));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duplicate_type", duplicateType);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("shown_page", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("duplicate_item_id", str2);
        if (bool != null) {
            eventMapBuilderNewBuilder.appendParam("is_from_sort", bool.booleanValue() ? 1 : 0);
        }
        if (bool2 != null) {
            eventMapBuilderNewBuilder.appendParam("is_force_insert", bool2.booleanValue() ? 1 : 0);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_feed_global_duplicate", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.monitor.FollowMonitor", "com.ss.android.ugc.aweme.follow.monitor.FollowMonitor", "mobFollowFeedWatchedByOtherFeed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "0");
    }
}
