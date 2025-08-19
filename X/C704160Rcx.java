package X;

import com.bytedance.keva.Keva;

/* renamed from: X.0Rcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704160Rcx implements C0RSK {
    @Override // X.C0RSK
    public final Integer getDefaultCameraFacing() {
        return Integer.valueOf(Keva.getRepo("DefaultCameraFacingStore").getInt("default_camera_facing", 1));
    }

    @Override // X.C0RSK
    public final void LIZ(int i) {
        Keva.getRepo("DefaultCameraFacingStore").storeInt("default_camera_facing", i);
    }
}
