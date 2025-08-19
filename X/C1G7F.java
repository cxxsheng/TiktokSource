package X;

import java.io.File;

/* renamed from: X.1G7F, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7F extends C1FFO {
    public final File LIZIZ;
    public final C1G7C LIZJ;
    public C2331301G7h LIZLLL;
    public C1FFN LJ;
    public final C1G74 LJFF;
    public boolean LJI;

    public C1G7F(C1G7C c1g7c, C1G8D c1g8d, C1G7Q c1g7q, InterfaceC459770Htk interfaceC459770Htk) {
        this.LIZJ = c1g7c;
        this.LIZIZ = c1g7c.LIZ;
        this.LJFF = new C1G74(this, c1g8d, c1g7q, interfaceC459770Htk);
    }

    public static C1G7F LIZ(C1G7C c1g7c, C1G8D c1g8d, C1G7Q c1g7q, InterfaceC459770Htk interfaceC459770Htk) {
        C1G7F c1g7f = new C1G7F(c1g7c, c1g8d, c1g7q, interfaceC459770Htk);
        if (c1g7c.LIZIZ && !C0HT2.LJI(c1g7c.LIZJ)) {
            c1g7f.LIZLLL = new C2331301G7h(c1g7c.LIZJ, c1g7f);
        }
        if (c1g7c.LIZLLL && C0HT2.LJII(c1g7c.LJFF)) {
            c1g7f.LJ = new C1FFN(c1g7c.LIZ, c1g7c.LJFF, c1g7q, interfaceC459770Htk);
        }
        return c1g7f;
    }
}
