package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.recorder.aigc.AIGCSyncEffectRecordState;

/* renamed from: X.0RBO, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0RBO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIGCSyncEffectRecordState.values().length];
        try {
            iArr[AIGCSyncEffectRecordState.START_GENERATING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aig.RecordAIGCSyncEffectComponent$initial$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCSyncEffectRecordState.CANCEL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.rec1.aig.RecordAIGCSyncEffectComponent$initial$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
