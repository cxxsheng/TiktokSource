package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814170Vq0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String cellTitle, String businessId) {
        Intrinsics.checkNotNullParameter(cellTitle, "cellTitle");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("bar_title", cellTitle);
        eventMapBuilderNewBuilder.appendParam("bar_id", businessId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.sidebar.mob.PadSideBarMobHelper", "com.ss.android.ugc.aweme.pad_impl.sidebar.mob.PadSideBarMobHelper", "mobSideBarCellClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
