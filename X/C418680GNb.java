package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418680GNb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String stepName, final long j, final boolean z, final Integer num, final String str) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        CreativeMonitorExperiment.LJII("tools_aigc_core_pre_ai_process_all", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aicreation.utils.AIGCUgcFusionPerformanceMonitor$mobToolsAigcCorePreAiProcessAll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("step_name", stepName);
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam("error_code", num);
                creativeMobEvent.appendParamIfNotEmpty("error_msg", str);
                creativeMobEvent.appendParam("duration", j);
                return Unit.INSTANCE;
            }
        });
    }
}
