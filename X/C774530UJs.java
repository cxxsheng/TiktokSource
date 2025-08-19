package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.task.db.DbTaskState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774530UJs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DbTaskState.values().length];
        try {
            iArr[DbTaskState.NEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ta.db.DbMonitorTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DbTaskState.END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.in.ta.db.DbMonitorTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DbTaskState.RUNNING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.i.co.in.ta.db.DbMonitorTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
