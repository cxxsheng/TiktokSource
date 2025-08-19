package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTaskInfo;

/* renamed from: X.13Rl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20053013Rl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreloadTaskInfo.Priority.values().length];
        LIZ = iArr;
        try {
            iArr[PreloadTaskInfo.Priority.PRELOAD_TASK_PRIORITY_HIGH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.eng2.EnginePreloader$14", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[PreloadTaskInfo.Priority.PRELOAD_TASK_PRIORITY_LOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vi.pre1.eng2.EnginePreloader$14", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
