package X;

import com.bytedance.helios.statichook.api.ITraceTracker;
import com.bytedance.helios.statichook.api.TimonTraceTracker;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon_monitor_api.pipeline.TrackerImplType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iP5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1245360iP5 {
    public static TrackerImplType LIZ = TrackerImplType.Empty;
    public static List<Integer> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public static ITraceTracker LIZJ;

    public static void LIZ(ITraceTracker iTraceTracker) {
        LIZJ = iTraceTracker;
        TimonTraceTracker.setImpl(iTraceTracker);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tracker type: ");
        sb.append(LIZ);
        C1243720iMR.LIZ("Timon Tracker", StringBuilderCache.release(sb));
    }
}
