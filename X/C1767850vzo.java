package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;

/* renamed from: X.0vzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1767850vzo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TECameraProviderManager.SURFACE_OPERATION.values().length];
        LIZ = iArr;
        try {
            iArr[TECameraProviderManager.SURFACE_OPERATION.ADD_SURFACE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase$9", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraProviderManager.SURFACE_OPERATION.CHANGE_SURFACE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.fra1.TECameraModeBase$9", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraProviderManager.SURFACE_OPERATION.REMOVE_SURFACE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ttv2.fra1.TECameraModeBase$9", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
