package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.task.core.api.ITask;

/* renamed from: X.0efJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1101660efJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ITask.State.values().length];
        try {
            iArr[ITask.State.FINISH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.vid4.up.VideoTaskFloatWindowImpl$bindRule$1$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
