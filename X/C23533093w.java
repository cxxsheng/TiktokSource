package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.093w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23533093w {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i, final long j, final String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (i <= 0) {
            return;
        }
        CreativeMonitorExperiment.LJII("images_compile_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.mob.ImageCompileMobHelper$mobAllImagesCompileFinish$1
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
                creativeMobEvent.appendParam("pic_cnt", i);
                creativeMobEvent.appendParam("average_cost", j / i);
                return Unit.INSTANCE;
            }
        });
    }
}
