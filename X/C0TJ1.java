package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.editor.next.task.ScheduleType;

/* renamed from: X.0TJ1, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0TJ1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ScheduleType.values().length];
        try {
            iArr[ScheduleType.MAIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.nex.ta.TaskNavigator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ScheduleType.BACKGROUND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.nex.ta.TaskNavigator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
