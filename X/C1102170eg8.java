package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.task.core.api.ITask;

/* renamed from: X.0eg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1102170eg8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ITask.State.values().length];
        try {
            iArr[ITask.State.INIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.im.VideoTaskHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITask.State.PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ta.com20.vid4.im.VideoTaskHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITask.State.STOP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ta.com20.vid4.im.VideoTaskHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
