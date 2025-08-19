package X;

import com.ss.android.ugc.aweme.servicimpl.TabConfig;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;

/* renamed from: X.0QoJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C685720QoJ extends AbstractC686040Qop {
    public final String LIZ;

    @Override // X.InterfaceC687120QqZ
    public final CameraShootMode LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC687120QqZ
    public final CameraShootMode LIZIZ() {
        return CameraShootMode.SHOOT_MODE_PHOTO;
    }

    @Override // X.InterfaceC687120QqZ
    public final String LJ() {
        return this.LIZ;
    }

    public C685720QoJ(String str) {
        this.LIZ = str == null ? C739390Ssg.LIZJ(TabConfig.PHOTO_SHORT.getNameResId()) : str;
    }
}
