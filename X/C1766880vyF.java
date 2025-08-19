package X;

import com.ss.android.vesdk.VECameraSettings;

/* renamed from: X.0vyF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766880vyF {
    public static final VECameraSettings.CAMERA_FACING_ID LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return VECameraSettings.CAMERA_FACING_ID.FACING_3RD;
                    }
                    throw new IllegalStateException();
                }
                return VECameraSettings.CAMERA_FACING_ID.FACING_WIDE_ANGLE;
            }
            return VECameraSettings.CAMERA_FACING_ID.FACING_FRONT;
        }
        return VECameraSettings.CAMERA_FACING_ID.FACING_BACK;
    }

    public static final VECameraSettings.CAMERA_FLASH_MODE LIZIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_RED_EYE;
                        }
                        throw new IllegalStateException();
                    }
                    return VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_AUTO;
                }
                return VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_TORCH;
            }
            return VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_ON;
        }
        return VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_OFF;
    }
}
