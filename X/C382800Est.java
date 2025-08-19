package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0Est, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382800Est {
    public static void LIZ(long j, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!z) {
            eventMapBuilderNewBuilder.appendParam("data_source", "local");
        } else {
            eventMapBuilderNewBuilder.appendParam("data_source", "network");
        }
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mate_list_first_frame_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.matelist.other.MateListLoadMonitor", "com.ss.android.ugc.aweme.mate.matelist.other.MateListLoadMonitor$Companion", "onFirstFrameRender", "(ZJ)V", "0");
    }
}
