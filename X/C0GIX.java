package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.MarkTaskStatus;

/* renamed from: X.0GIX, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GIX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MarkTaskStatus.values().length];
        try {
            iArr[MarkTaskStatus.HAS_COMPLETED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.ai.UnifyAIGCEditTaskLogicComponent$startQueryTaskStatus$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MarkTaskStatus.COMPLETE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ef.ai.UnifyAIGCEditTaskLogicComponent$startQueryTaskStatus$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MarkTaskStatus.DISCARD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.ef.ai.UnifyAIGCEditTaskLogicComponent$startQueryTaskStatus$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
