package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RLD, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RLD {
    public static void LIZ(final String filePath, final boolean z, final String extra, final boolean z2, final long j, final boolean z3) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        CreativeMonitorExperiment.LJII("tool_performance_glcache_export_origin_file_status", new Function1<EventMapBuilder, Unit>() { // from class: dmt.av.video.SingleImageCoverBitmapData$Companion$mobGlCacheFileStatusWhenLeaveEditPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("has_file", z ? 1 : 0);
                creativeMobEvent.appendParam("success", z2 ? 1 : 0);
                creativeMobEvent.appendParam("is_infini", z3 ? 1 : 0);
                creativeMobEvent.appendParam("file_path", filePath);
                creativeMobEvent.appendParam(MiPushMessage.KEY_EXTRA, extra);
                creativeMobEvent.appendParam("time_cost", j);
                return Unit.INSTANCE;
            }
        });
    }
}
