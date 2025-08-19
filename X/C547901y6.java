package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01y6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C547901y6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final long j, final String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("ratio_performance_camera_first_frame", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ratio.utils.RecordRatioMobUtils$mobRatioFirstFrame$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", enterFrom);
                creativeMobEvent.appendParam("duration", j);
                return Unit.INSTANCE;
            }
        });
    }
}
