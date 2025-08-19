package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState;

/* renamed from: X.0GLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C418220GLh {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QueueState.values().length];
        try {
            iArr[QueueState.Waiting.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.ai.AICreationQueueDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QueueState.Failed.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ef.ai.AICreationQueueDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QueueState.SameStyleRunning.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.ef.ai.AICreationQueueDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QueueState.Success.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.ef.ai.AICreationQueueDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QueueState.Query.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.ef.ai.AICreationQueueDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QueueState.CountLimit.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.inf.ef.ai.AICreationQueueDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
