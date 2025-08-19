package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.task.core.api.ITask;

/* renamed from: X.0eg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1102160eg7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ITask.State.values().length];
        try {
            iArr[ITask.State.RUNNING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com36.com37.cou1.im.CountDownTimerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITask.State.PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ta.com36.com37.cou1.im.CountDownTimerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITask.State.STOP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ta.com36.com37.cou1.im.CountDownTimerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITask.State.START.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ta.com36.com37.cou1.im.CountDownTimerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITask.State.FINISH.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ta.com36.com37.cou1.im.CountDownTimerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITask.State.SUBMITTED.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.ta.com36.com37.cou1.im.CountDownTimerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITask.State.ERROR.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.ta.com36.com37.cou1.im.CountDownTimerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
