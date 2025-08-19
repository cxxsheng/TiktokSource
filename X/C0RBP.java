package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyAIGCEffectState;

/* renamed from: X.0RBP, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0RBP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UnifyAIGCEffectState.values().length];
        try {
            iArr[UnifyAIGCEffectState.AIGC_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aig.UnifyRecordAIGCEffectComponent$initial$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCEffectState.AIGC_CANCEL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.rec1.aig.UnifyRecordAIGCEffectComponent$initial$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
