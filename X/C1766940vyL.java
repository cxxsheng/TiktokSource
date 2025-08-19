package X;

import com.ss.android.vesdk.VECameraSettings;

/* renamed from: X.0vyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766940vyL {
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
}
