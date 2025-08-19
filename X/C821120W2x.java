package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.bpea.cert.token.TokenCert;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821120W2x {
    public final Context LIZ;
    public final TokenCert LIZIZ;
    public final C1146020for LIZJ;
    public InterfaceC19353310gq LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public Bundle LJII;

    public final C19353010gn LIZ() {
        return new C19353010gn(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII);
    }

    public C821120W2x(Context context, TokenCert tokenCert, C1146020for mobParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tokenCert, "tokenCert");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = context;
        this.LIZIZ = tokenCert;
        this.LIZJ = mobParams;
        this.LJ = true;
    }
}
