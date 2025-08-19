package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0eAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082700eAj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, long j2, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("layout_time", j2 - j);
        eventMapBuilderNewBuilder.appendParam("cell_count", i);
        eventMapBuilderNewBuilder.appendParam("is_new_share_panel", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_layout_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.shareim.FeedLongPressPanelMob", "com.ss.android.ugc.aweme.feed.ui.shareim.FeedLongPressPanelMob", "mobLayoutTime", "(JJIZ)V", "0");
    }
}
