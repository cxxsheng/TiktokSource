package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;

/* renamed from: X.0GHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C417320GHv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AiGenerationTaskMediaEnum.values().length];
        try {
            iArr[AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.ai.log1.AIGCEffectLoadingBusinessImpl$connectWsResultCallback$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ef.ai.log1.AIGCEffectLoadingBusinessImpl$connectWsResultCallback$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.ef.ai.log1.AIGCEffectLoadingBusinessImpl$connectWsResultCallback$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
