package X;

import com.ss.android.ugc.aweme.shootmode.CameraShootMode;

/* renamed from: X.0QrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687490QrA {
    public static final boolean LIZ(CameraShootMode cameraShootMode) {
        if (cameraShootMode == null) {
            return false;
        }
        if (cameraShootMode != CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND && cameraShootMode != CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND && cameraShootMode != CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND) {
            return false;
        }
        return true;
    }
}
