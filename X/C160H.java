package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedane.aweme.map.api.data.RoutePlan;

/* renamed from: X.160H, reason: invalid class name */
/* loaded from: classes38.dex */
public /* synthetic */ class C160H {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RoutePlan.values().length];
        try {
            iArr[RoutePlan.RouteDrive.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.map.PoiMapLayoutOptimize$routePlannedListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RoutePlan.RouteWalk.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.ui.map.PoiMapLayoutOptimize$routePlannedListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RoutePlan.RouteBus.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.p.ui.map.PoiMapLayoutOptimize$routePlannedListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RoutePlan.RouteRide.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.p.ui.map.PoiMapLayoutOptimize$routePlannedListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
