package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0RA5, reason: invalid class name */
/* loaded from: classes9.dex */
public final /* synthetic */ class C0RA5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreviewRatio.values().length];
        try {
            iArr[PreviewRatio.RATIO_1_TO_1.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.cam5.cam1.ses.con5.DefaultByteBenchCaptureSessionContextProviderKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewRatio.RATIO_3_TO_4.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.cam5.cam1.ses.con5.DefaultByteBenchCaptureSessionContextProviderKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewRatio.RATIO_9_TO_16.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.cam5.cam1.ses.con5.DefaultByteBenchCaptureSessionContextProviderKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
