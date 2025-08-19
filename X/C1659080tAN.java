package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pinch.independency.statistic.PinchQualityEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659080tAN {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static final /* synthetic */ int LJFF = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static void LIZ(long j, String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        switch (state.hashCode()) {
            case -2056367310:
                if (state.equals("activity_start")) {
                    LIZJ = j - LIZIZ;
                    break;
                }
                break;
            case -1448666281:
                if (state.equals("on_surface_available")) {
                    LJ = j - LIZIZ;
                    break;
                }
                break;
            case 345699889:
                if (state.equals("save_bitmap")) {
                    LIZ = j - LIZIZ;
                    break;
                }
                break;
            case 876323263:
                if (state.equals("fragment_on_view_created")) {
                    LIZLLL = j - LIZIZ;
                    break;
                }
                break;
            case 1013068660:
                state.equals("launch_surface_render");
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch duration=");
        sb.append(j - LIZIZ);
        sb.append(", state=");
        sb.append(state);
        sb.append(')');
        CrashlyticsWrapper.logExcludePoorDevice("PinchMonitor", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String str, boolean z, boolean z2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZIZ;
        if (jCurrentTimeMillis <= 0) {
            return;
        }
        PinchQualityEvent pinchQualityEvent = new PinchQualityEvent();
        pinchQualityEvent.LIZJ = str;
        pinchQualityEvent.LJJI = jCurrentTimeMillis;
        pinchQualityEvent.LJIJJLI = LIZJ;
        pinchQualityEvent.LJIL = LIZLLL;
        pinchQualityEvent.LJIJJ = LIZ;
        pinchQualityEvent.LJJ = LJ;
        pinchQualityEvent.LJJIFFI = z;
        pinchQualityEvent.LJJII = z2;
        pinchQualityEvent.post();
        LIZIZ = 0L;
        LIZ = 0L;
        LIZJ = 0L;
        LIZLLL = 0L;
        LJ = 0L;
    }
}
