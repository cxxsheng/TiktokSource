package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.task.core.api.ITask;

/* renamed from: X.0efZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1101820efZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ITask.State.values().length];
        try {
            iArr[ITask.State.SUBMITTED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.im.VideoTaskHelper$bindTaskSubmitter$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITask.State.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ta.com20.vid4.im.VideoTaskHelper$bindTaskSubmitter$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
