package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0XOO, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XOO {
    public static long LIZ = -1;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZ() {
        if (LIZ > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("status", 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("down_to_sidebar_data_res_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarPreFetchMobUtils", "com.ss.android.ugc.aweme.sidebar.SideBarPreFetchMobUtils", "onFailedMob", "()V", "0");
            LIZ = -1L;
        }
    }
}
