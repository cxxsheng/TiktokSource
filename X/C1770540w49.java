package X;

import android.hardware.Camera;

/* renamed from: X.0w49, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770540w49 {
    public static int LIZ(int i) {
        boolean z;
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            return -1;
        }
        if (i >= 0) {
            z = true;
        } else {
            z = false;
            i = 0;
            while (i < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i++;
            }
        }
        if (i < numberOfCameras) {
            return i;
        }
        if (z) {
            return -1;
        }
        return 0;
    }
}
