package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.bytebench.CameraFacingFactor;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Rh9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C706760Rh9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CameraFacingFactor.values().length];
        try {
            iArr[CameraFacingFactor.FRONT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.cam5.cam1.by.CameraFacingFactor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CameraFacingFactor.REAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.cam5.cam1.by.CameraFacingFactor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CameraFacingFactor.REAR_WIDE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.cam5.cam1.by.CameraFacingFactor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
