package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action.LargeObjectThresholdAction;

/* renamed from: X.0UOM, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UOM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LargeObjectThresholdAction.LargeObjLevel.values().length];
        try {
            iArr[LargeObjectThresholdAction.LargeObjLevel.LOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mem.watcher.act1.LargeObjectThresholdAction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LargeObjectThresholdAction.LargeObjLevel.NORMAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.mem.watcher.act1.LargeObjectThresholdAction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LargeObjectThresholdAction.LargeObjLevel.HIGH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.le.ta.mem.watcher.act1.LargeObjectThresholdAction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LargeObjectThresholdAction.LargeObjLevel.UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.le.ta.mem.watcher.act1.LargeObjectThresholdAction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
