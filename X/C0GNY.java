package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.PointType;

/* renamed from: X.0GNY, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GNY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PointType.values().length];
        try {
            iArr[PointType.EARLY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.aig.mon.AIGCPerfMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PointType.LATER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.aig.mon.AIGCPerfMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
