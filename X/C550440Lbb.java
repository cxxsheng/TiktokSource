package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lbb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550440Lbb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, FeedParam feedParam, String preEventType, String rebuildAid, String rebuildAct) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(preEventType, "preEventType");
        Intrinsics.checkNotNullParameter(rebuildAid, "rebuildAid");
        Intrinsics.checkNotNullParameter(rebuildAct, "rebuildAct");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_rebuild", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("from", feedParam.getFrom());
        eventMapBuilderNewBuilder.appendParam("enter_from", feedParam.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("pre_page", feedParam.getPreviousPage());
        eventMapBuilderNewBuilder.appendParam("event_type", feedParam.getEventType());
        eventMapBuilderNewBuilder.appendParam("pre_event_type", preEventType);
        eventMapBuilderNewBuilder.appendParam("pre_group_id", rebuildAid);
        eventMapBuilderNewBuilder.appendParam("rebuild_activity", rebuildAct);
        eventMapBuilderNewBuilder.appendParam("tab_name", feedParam.getTabName());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("detail_activity_rebuild", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.utils.DetailRebuildHelper", "com.ss.android.ugc.aweme.detail.utils.DetailRebuildHelper", "recordEnterDetail", "(ZLcom/ss/android/ugc/aweme/feed/param/FeedParam;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("from", feedParam.getFrom());
        eventMapBuilderNewBuilder2.appendParam("enter_from", feedParam.getEventType());
        eventMapBuilderNewBuilder2.appendParam("previous_page", feedParam.getPreviousPage());
        eventMapBuilderNewBuilder2.appendParam("event_type", feedParam.getEventType());
        eventMapBuilderNewBuilder2.appendParam("pre_event_type", preEventType);
        eventMapBuilderNewBuilder2.appendParam("pre_group_id", rebuildAid);
        eventMapBuilderNewBuilder2.appendParam("tab_name", feedParam.getTabName());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_detail_feed", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.detail.utils.DetailRebuildHelper", "com.ss.android.ugc.aweme.detail.utils.DetailRebuildHelper", "recordEnterDetail", "(ZLcom/ss/android/ugc/aweme/feed/param/FeedParam;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
