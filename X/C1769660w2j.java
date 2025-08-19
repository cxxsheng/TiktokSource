package X;

import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraFlashMode;
import com.ss.android.vesdk.VECameraSettings;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769660w2j {
    public static final int LIZIZ(NowCameraFlashMode nowCameraFlashMode) {
        Intrinsics.checkNotNullParameter(nowCameraFlashMode, "<this>");
        if (C1769670w2k.LIZIZ[nowCameraFlashMode.ordinal()] != 1) {
            return 0;
        }
        return 2;
    }

    public static final VECameraSettings.CAMERA_FACING_ID LIZ(NowCameraFacing nowCameraFacing) {
        Intrinsics.checkNotNullParameter(nowCameraFacing, "<this>");
        int i = C1769670w2k.LIZ[nowCameraFacing.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return VECameraSettings.CAMERA_FACING_ID.FACING_FRONT;
                }
                throw new NoWhenBranchMatchedException();
            }
            return VECameraSettings.CAMERA_FACING_ID.FACING_WIDE_ANGLE;
        }
        return VECameraSettings.CAMERA_FACING_ID.FACING_BACK;
    }
}
