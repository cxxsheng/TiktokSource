package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;

/* renamed from: X.0GPI, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GPI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AiPortraitTaskStatusEnum.values().length];
        try {
            iArr[AiPortraitTaskStatusEnum.AiPortraitFinished.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.pr.sce.AIProfilePortraitArchivesScene$initObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiPortraitTaskStatusEnum.AiPortraitRunning.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.aic.pr.sce.AIProfilePortraitArchivesScene$initObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiPortraitTaskStatusEnum.AiPortraitFailed.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ser1.aic.pr.sce.AIProfilePortraitArchivesScene$initObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
