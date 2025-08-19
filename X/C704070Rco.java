package X;

import com.ss.android.ugc.asve.constant.AS_ENCODE_PROFILE;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704070Rco implements InterfaceC1763120vsB {
    public final CameraComponentModel LIZ;
    public boolean LIZIZ;
    public float LIZJ;
    public AS_ENCODE_PROFILE LIZLLL;
    public int LJ;
    public final String LJFF;
    public boolean LJI;

    @Override // X.InterfaceC1763120vsB
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1763120vsB
    public final float LJI() {
        return 1.0f;
    }

    @Override // X.InterfaceC1763120vsB
    public final float LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1763120vsB
    public final AS_ENCODE_PROFILE LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1763120vsB
    public final int LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC1763120vsB
    public final String LJFF() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1763120vsB
    public final boolean LJII() {
        return this.LJI;
    }

    @Override // X.InterfaceC1763120vsB
    public final boolean LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1763120vsB
    public final boolean LJ() {
        if (this.LIZ.f == 1) {
            return true;
        }
        return false;
    }

    public C704070Rco(CameraComponentModel cameraComponentModel) {
        Intrinsics.checkNotNullParameter(cameraComponentModel, "cameraComponentModel");
        this.LIZ = cameraComponentModel;
        this.LIZJ = 4.0f;
        this.LIZLLL = AS_ENCODE_PROFILE.AS_ENCODE_PROFILE_MAIN;
        this.LJ = 15;
        this.LJFF = "";
    }
}
