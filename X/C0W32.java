package X;

import android.app.Activity;
import com.bytedance.bpea.cert.token.TokenCert;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W32, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W32 {
    public final Activity LIZ;
    public final TokenCert LIZIZ;
    public final C1146020for LIZJ;
    public int LIZLLL;
    public InterfaceC19353310gq LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public InterfaceC19355810hF LJIIIIZZ;

    public final C19354910h6 LIZ() {
        return new C19354910h6(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ);
    }

    public C0W32(Activity mActivity, TokenCert token, C1146020for mMobParams) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(mMobParams, "mMobParams");
        this.LIZ = mActivity;
        this.LIZIZ = token;
        this.LIZJ = mMobParams;
        this.LIZLLL = 3;
    }
}
