package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyAIGCSyncEffectState;

/* renamed from: X.0RBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C695850RBc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UnifyAIGCSyncEffectState.values().length];
        try {
            iArr[UnifyAIGCSyncEffectState.AIGC_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aig.UnifyRecordAIGCSyncEffectComponent$initial$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCSyncEffectState.AIGC_CANCEL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.rec1.aig.UnifyRecordAIGCSyncEffectComponent$initial$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCSyncEffectState.AIGC_SUCCESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.ga.rec1.aig.UnifyRecordAIGCSyncEffectComponent$initial$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCSyncEffectState.AIGC_FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.ga.rec1.aig.UnifyRecordAIGCSyncEffectComponent$initial$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
