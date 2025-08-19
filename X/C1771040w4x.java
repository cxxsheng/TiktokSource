package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.camera.PublishMediaType;

/* renamed from: X.0w4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1771040w4x {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PublishMediaType.values().length];
        try {
            iArr[PublishMediaType.CONTENT_TYPE_NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.MomentCameraFragment$initEditTextStickerView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishMediaType.CONTENT_TYPE_SHOOT_PICTURE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.clo.cam1.MomentCameraFragment$initEditTextStickerView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishMediaType.CONTENT_TYPE_UPLOAD_SINGLE_PICTURE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.clo.cam1.MomentCameraFragment$initEditTextStickerView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishMediaType.CONTENT_TYPE_BRUSH_PICTURE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.clo.cam1.MomentCameraFragment$initEditTextStickerView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishMediaType.CONTENT_TYPE_TEXT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.clo.cam1.MomentCameraFragment$initEditTextStickerView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
