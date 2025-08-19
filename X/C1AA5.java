package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview.AIGCPhotoPreviewScene;

/* renamed from: X.1AA5, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AA5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIGCPhotoPreviewScene.PreviewMode.values().length];
        try {
            iArr[AIGCPhotoPreviewScene.PreviewMode.NORMAL_PREVIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.cam1.com3.pre2.AIGCPhotoPreviewScene$initObserver$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCPhotoPreviewScene.PreviewMode.RETAKE_CONFIRMATION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.aic.cam1.com3.pre2.AIGCPhotoPreviewScene$initObserver$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
