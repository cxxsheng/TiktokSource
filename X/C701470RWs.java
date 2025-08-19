package X;

import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701470RWs implements InterfaceC1764510vuQ {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public boolean LJFF;
    public final boolean LJI;
    public final long LJII;

    @Override // X.InterfaceC1764510vuQ
    public final boolean LIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1764510vuQ
    public final boolean LIZIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1764510vuQ
    public final boolean LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1764510vuQ
    public final String LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1764510vuQ
    public final String LJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1764510vuQ
    public final int LJFF() {
        return this.LJ;
    }

    @Override // X.InterfaceC1764510vuQ
    public final long LJI() {
        return this.LJII;
    }

    @Override // X.InterfaceC1764510vuQ
    public final int LJII() {
        return this.LIZLLL;
    }

    public C701470RWs(CameraComponentModel cameraComponentModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(cameraComponentModel, "cameraComponentModel");
        if (cameraComponentModel.A != null) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = z;
        DuetContext duetContext = cameraComponentModel.s;
        String str = duetContext.d;
        this.LIZIZ = str == null ? "" : str;
        String str2 = duetContext.c;
        this.LIZJ = str2 != null ? str2 : "";
        this.LIZLLL = duetContext.h;
        this.LJ = duetContext.i;
        this.LJI = C0R9W.LIZ(duetContext);
        this.LJII = cameraComponentModel.b;
    }
}
