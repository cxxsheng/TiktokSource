package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.SessionChangeType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19n8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C21685519n8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SessionChangeType.values().length];
        try {
            iArr[SessionChangeType.Start.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app1.SessionChangeListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SessionChangeType.End.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.app1.SessionChangeListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SessionChangeType.LogSessionBatch.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.app1.SessionChangeListener$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
