package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17BK, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BK implements C17G2, C17E7, C17ER {
    public final C17G1 LIZ = new C17G1("pk_left_timer", this);
    public final C17G1 LIZIZ = new C17G1("penal_left_timer", this);
    public final C17BM LIZJ = new C17BM("", this);
    public final C17BL LIZLLL = new C17BL(this);
    public InterfaceC21037017Dx LJ;
    public C17EP LJFF;
    public C17EO LJI;
    public C17EM LJII;

    @Override // X.C17E7
    public final void LIZ() {
        InterfaceC21037017Dx interfaceC21037017Dx = this.LJ;
        if (interfaceC21037017Dx != null) {
            interfaceC21037017Dx.LIZ();
        }
    }

    @Override // X.C17E7
    public final boolean LIZIZ() {
        InterfaceC21037017Dx interfaceC21037017Dx = this.LJ;
        if (interfaceC21037017Dx != null) {
            return interfaceC21037017Dx.LIZIZ();
        }
        return false;
    }

    @Override // X.C17ER
    public final void LJ(int i, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C17EM c17em = this.LJII;
        if (c17em != null) {
            c17em.LIZJ(i);
        }
    }

    @Override // X.C17G2
    public final void LJI(int i, String name) {
        InterfaceC21037017Dx interfaceC21037017Dx;
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, "pk_left_timer")) {
            if (i == 0) {
                this.LIZLLL.LIZIZ();
            }
            C17EP c17ep = this.LJFF;
            if (c17ep != null) {
                c17ep.LJII(i);
            }
        }
        if (Intrinsics.areEqual(name, "penal_left_timer")) {
            if (i == 0 && (interfaceC21037017Dx = this.LJ) != null) {
                interfaceC21037017Dx.LIZJ();
            }
            C17EO c17eo = this.LJI;
            if (c17eo != null) {
                c17eo.LJI(i);
            }
        }
    }
}
