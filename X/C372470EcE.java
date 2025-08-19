package X;

/* renamed from: X.0EcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372470EcE {
    public final /* synthetic */ InterfaceC372480EcF LIZ;

    public C372470EcE(InterfaceC372480EcF interfaceC372480EcF) {
        this.LIZ = interfaceC372480EcF;
    }

    public final void LJ(float[] fArr) {
        this.LIZ.getCanvas().LJIIIZ(fArr);
    }

    public final void LIZ(C0FJY c0fjy, int i) {
        this.LIZ.getCanvas().LIZJ(c0fjy, i);
    }

    public final void LJFF(float f, float f2) {
        this.LIZ.getCanvas().LJII(f, f2);
    }

    public final void LIZLLL(float f, float f2, long j) {
        InterfaceC372460EcD canvas = this.LIZ.getCanvas();
        canvas.LJII(C0EYM.LIZLLL(j), C0EYM.LJ(j));
        canvas.LIZ(f, f2);
        canvas.LJII(-C0EYM.LIZLLL(j), -C0EYM.LJ(j));
    }

    public final void LIZJ(float f, float f2, float f3, float f4) {
        InterfaceC372460EcD canvas = this.LIZ.getCanvas();
        InterfaceC372480EcF interfaceC372480EcF = this.LIZ;
        long jLIZ = C386410Eyi.LIZ(C387000Ezf.LIZLLL(interfaceC372480EcF.LIZIZ()) - (f3 + f), C387000Ezf.LIZIZ(this.LIZ.LIZIZ()) - (f4 + f2));
        if (C387000Ezf.LIZLLL(jLIZ) >= 0.0f && C387000Ezf.LIZIZ(jLIZ) >= 0.0f) {
            interfaceC372480EcF.LIZ(jLIZ);
            canvas.LJII(f, f2);
        } else {
            "Width and height must be greater than or equal to zero".toString();
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
        }
    }

    public final void LIZIZ(float f, float f2, float f3, float f4, int i) {
        this.LIZ.getCanvas().LJIIJ(f, f2, f3, f4, i);
    }
}
