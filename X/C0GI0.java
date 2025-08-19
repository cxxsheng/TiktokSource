package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;

/* renamed from: X.0GI0, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GI0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AiGenerationTaskMediaEnum.values().length];
        try {
            iArr[AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.ro.int2.AICreationQueueInterceptor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ext.ro.int2.AICreationQueueInterceptor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
