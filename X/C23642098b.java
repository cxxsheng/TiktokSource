package X;

import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.098b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23642098b {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final long j, final boolean z, final boolean z2) {
        CreativeMonitorExperiment.LJII("edit_next_step_cover_extract", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.utils.ExtractCoverMobHelper$mobExtractCoverTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(FreeSpaceBox.TYPE, z ? 1 : 0);
                creativeMobEvent.appendParam("is_success", z2 ? 1 : 0);
                creativeMobEvent.appendParam("time", System.currentTimeMillis() - j);
                return Unit.INSTANCE;
            }
        });
    }
}
