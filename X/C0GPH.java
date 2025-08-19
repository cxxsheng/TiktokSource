package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;

/* renamed from: X.0GPH, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GPH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AiPortraitTaskStatusEnum.values().length];
        try {
            iArr[AiPortraitTaskStatusEnum.AiPortraitFinished.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.pr.sce.AIProfilePortraitArchivesScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
