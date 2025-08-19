package X;

import android.hardware.Camera;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSJ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RSJ implements InterfaceC704850Re4 {
    public static int LIZIZ = -1;
    public final C0RSK LIZ;

    public final int LIZLLL() {
        try {
            int numberOfCameras = Camera.getNumberOfCameras();
            if (numberOfCameras > 0) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                int i = 0;
                do {
                    Camera.getCameraInfo(i, cameraInfo);
                    if (cameraInfo.facing == 1) {
                        return 1;
                    }
                    i++;
                } while (i < numberOfCameras);
                return -1;
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rec.cam34", "det1frocam", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // X.InterfaceC704850Re4
    public final void LIZ(int i) {
        this.LIZ.LIZ(i);
    }

    public C0RSJ(C0RSK cameraLogicStore) {
        Intrinsics.checkNotNullParameter(cameraLogicStore, "cameraLogicStore");
        this.LIZ = cameraLogicStore;
    }

    @Override // X.InterfaceC704850Re4
    public final int LIZIZ(int i) {
        if (i == 1) {
            i = LIZLLL();
        }
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // X.InterfaceC704850Re4
    public final int LIZJ(boolean z) {
        Integer defaultCameraFacing = this.LIZ.getDefaultCameraFacing();
        if (defaultCameraFacing != null) {
            return defaultCameraFacing.intValue();
        }
        if (LIZIZ == -1) {
            LIZIZ = LIZLLL();
        }
        int i = LIZIZ;
        if (i == -1) {
            return 0;
        }
        return i;
    }
}
