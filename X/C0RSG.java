package X;

import android.hardware.Camera;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.config.UserInitCameraFacing;

/* renamed from: X.0RSG, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RSG implements InterfaceC704850Re4 {
    public static int LIZ = -1;
    public static final C0RRK LIZIZ = new C0RRK();

    public final int LIZLLL() {
        int numberOfCameras;
        try {
            Log.INSTANCE.d("ToolRecordPreLoadConfig", "<opti> ManagerSlowFun:getNumberOfCameras");
            Integer numValueOf = Integer.valueOf(C2268221DjV.LIZ().LJIJJLI().getCameraNumbers(-1));
            int i = 0;
            if (numValueOf.intValue() > 0) {
                numberOfCameras = numValueOf.intValue();
            } else {
                numberOfCameras = Camera.getNumberOfCameras();
                C2268221DjV.LIZ().LJIJJLI().setCameraNumbers(numberOfCameras);
            }
            if (numberOfCameras > 0) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                do {
                    Camera.getCameraInfo(i, cameraInfo);
                    if (cameraInfo.facing == 1) {
                        return 1;
                    }
                    i++;
                } while (i < numberOfCameras);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con1.cam30", "det1frocam", "java/lang/Exception", ProfileManager.VERSION);
        }
        return -1;
    }

    @Override // X.InterfaceC704850Re4
    public final void LIZ(int i) {
        LIZIZ.LIZ(i);
    }

    @Override // X.InterfaceC704850Re4
    public final int LIZIZ(int i) {
        if (i == 1) {
            i = LIZLLL();
        }
        UserInitCameraFacing.LIZJ();
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // X.InterfaceC704850Re4
    public final int LIZJ(boolean z) {
        C0RRK c0rrk = LIZIZ;
        if (z && UserInitCameraFacing.LIZ()) {
            c0rrk.LIZ(0);
            return 0;
        }
        Integer defaultCameraFacing = c0rrk.getDefaultCameraFacing();
        if (defaultCameraFacing != null) {
            return defaultCameraFacing.intValue();
        }
        if (LIZ == -1) {
            LIZ = LIZLLL();
        }
        int i = LIZ;
        if (i == -1) {
            return 0;
        }
        return i;
    }
}
