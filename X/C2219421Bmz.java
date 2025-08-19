package X;

import android.content.Context;
import java.util.List;

/* renamed from: X.1Bmz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219421Bmz {
    public final Context LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final C1281390jLC LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final InterfaceC789150Uqk LJII;
    public final InterfaceC1301440jrX LJIIIIZZ;
    public final List<String> LJIIIZ;

    public C2219421Bmz(C2219431Bn0 c2219431Bn0) {
        String str;
        this.LIZ = c2219431Bn0.LIZ;
        this.LIZIZ = c2219431Bn0.LIZIZ;
        boolean z = c2219431Bn0.LJFF;
        this.LJFF = z;
        this.LJI = c2219431Bn0.LJI;
        C1281390jLC c1281390jLC = c2219431Bn0.LJ;
        this.LJ = c1281390jLC;
        if (c1281390jLC == null && (str = c2219431Bn0.LJII) != null) {
            this.LJ = new C1281390jLC(str, str, str);
        }
        boolean z2 = false;
        if (z) {
            this.LIZJ = false;
            this.LIZLLL = false;
        } else {
            boolean z3 = c2219431Bn0.LIZJ;
            this.LIZJ = z3;
            if (!z3 && c2219431Bn0.LIZLLL) {
                z2 = true;
            }
            this.LIZLLL = z2;
        }
        this.LJII = c2219431Bn0.LJIIIIZZ;
        this.LJIIIIZZ = c2219431Bn0.LJIIIZ;
        this.LJIIIZ = c2219431Bn0.LJIIJ;
    }
}
