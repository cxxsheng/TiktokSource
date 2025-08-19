package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311131FRs {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(CreationData creationData, String str) {
        if (creationData == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIL("tool_infini_perf", str, new ALambdaS934S0100000_50(creationData, 208));
        AVPerformanceMonitor.LIZJ("tool_infini_perf", str, new ALambdaS934S0100000_50(creationData, 209));
    }

    public static void LIZIZ(CreationData creationData, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (creationData == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIILLIIL(scene, new ALambdaS934S0100000_50(creationData, 210));
    }
}
