package X;

/* renamed from: X.1I3G, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1I3G implements InterfaceC2381161I3b {
    public final /* synthetic */ C1I3A LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ int LIZJ;
    public final /* synthetic */ C1I36 LIZLLL;
    public final /* synthetic */ C1I38 LJ;

    public final void LIZ() {
        C1I3A c1i3a = this.LIZ;
        if (c1i3a.e != 1) {
            this.LJ.LIZLLL[this.LIZIZ] = null;
            return;
        }
        if (c1i3a.c != this.LIZJ) {
            this.LJ.LIZLLL[this.LIZIZ] = null;
            return;
        }
        c1i3a.LIZJ(6);
        C1I35 c1i35 = this.LJ.LJ;
        if (c1i35 != null) {
            ((C1I33) c1i35).LIZ.LJFF(this.LIZ.LIZ(), -1);
        }
        C1I38 c1i38 = this.LJ;
        c1i38.LIZLLL[this.LIZIZ] = null;
        c1i38.LIZIZ();
    }

    public C1I3G(C1I38 c1i38, C1I3A c1i3a, int i, int i2, C1I37 c1i37) {
        this.LJ = c1i38;
        this.LIZ = c1i3a;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = c1i37;
    }
}
