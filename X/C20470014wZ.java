package X;

import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14wZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20470014wZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StageEventType.values().length];
        LIZ = iArr;
        try {
            iArr[StageEventType.LAUNCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.LogReaper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[StageEventType.TERMINATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.LogReaper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[StageEventType.LOG_DATA.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.com.app1.LogReaper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[StageEventType.V1_EVENT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.com.app1.LogReaper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[StageEventType.V3_EVENT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.com.app1.LogReaper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
