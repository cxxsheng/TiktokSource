package X;

/* renamed from: X.0wIO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779370wIO {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;

    public static C1779370wIO LIZIZ(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = ((f - f3) + f5) - f7;
        float f10 = ((f2 - f4) + f6) - f8;
        if (f9 == 0.0f && f10 == 0.0f) {
            return new C1779370wIO(f3 - f, f5 - f3, f, f4 - f2, f6 - f4, f2, 0.0f, 0.0f, 1.0f);
        }
        float f11 = f3 - f5;
        float f12 = f7 - f5;
        float f13 = f4 - f6;
        float f14 = f8 - f6;
        float f15 = (f11 * f14) - (f12 * f13);
        float f16 = ((f14 * f9) - (f12 * f10)) / f15;
        float f17 = ((f11 * f10) - (f9 * f13)) / f15;
        return new C1779370wIO((f16 * f3) + (f3 - f), (f17 * f7) + (f7 - f), f, (f4 - f2) + (f16 * f4), (f8 - f2) + (f17 * f8), f2, f16, f17, 1.0f);
    }

    public C1779370wIO(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.LIZ = f;
        this.LIZIZ = f4;
        this.LIZJ = f7;
        this.LIZLLL = f2;
        this.LJ = f5;
        this.LJFF = f8;
        this.LJI = f3;
        this.LJII = f6;
        this.LJIIIIZZ = f9;
    }

    public static C1779370wIO LIZ(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        C1779370wIO c1779370wIOLIZIZ = LIZIZ(f, f2, f3, f4, f5, f6, f7, f8);
        float f17 = c1779370wIOLIZIZ.LJ;
        float f18 = c1779370wIOLIZIZ.LJIIIIZZ;
        float f19 = c1779370wIOLIZIZ.LJFF;
        float f20 = c1779370wIOLIZIZ.LJII;
        float f21 = (f17 * f18) - (f19 * f20);
        float f22 = c1779370wIOLIZIZ.LJI;
        float f23 = c1779370wIOLIZIZ.LIZLLL;
        float f24 = (f19 * f22) - (f23 * f18);
        float f25 = (f23 * f20) - (f17 * f22);
        float f26 = c1779370wIOLIZIZ.LIZJ;
        float f27 = c1779370wIOLIZIZ.LIZIZ;
        float f28 = (f26 * f20) - (f27 * f18);
        float f29 = c1779370wIOLIZIZ.LIZ;
        float f30 = (f18 * f29) - (f26 * f22);
        float f31 = (f22 * f27) - (f20 * f29);
        float f32 = (f27 * f19) - (f26 * f17);
        float f33 = (f26 * f23) - (f19 * f29);
        float f34 = (f29 * f17) - (f27 * f23);
        C1779370wIO c1779370wIOLIZIZ2 = LIZIZ(f9, f10, f11, f12, f13, f14, f15, f16);
        float f35 = c1779370wIOLIZIZ2.LIZ;
        float f36 = c1779370wIOLIZIZ2.LIZLLL;
        float f37 = c1779370wIOLIZIZ2.LJI;
        float f38 = (f35 * f21) + (f36 * f28) + (f37 * f32);
        float f39 = (f35 * f24) + (f36 * f30) + (f37 * f33);
        float f40 = (f35 * f25) + (f36 * f31) + (f37 * f34);
        float f41 = c1779370wIOLIZIZ2.LIZIZ;
        float f42 = c1779370wIOLIZIZ2.LJ;
        float f43 = c1779370wIOLIZIZ2.LJII;
        float f44 = (f41 * f21) + (f42 * f28) + (f43 * f32);
        float f45 = (f41 * f24) + (f42 * f30) + (f43 * f33);
        float f46 = (f43 * f34) + (f41 * f25) + (f42 * f31);
        float f47 = c1779370wIOLIZIZ2.LIZJ;
        float f48 = c1779370wIOLIZIZ2.LJFF;
        float f49 = c1779370wIOLIZIZ2.LJIIIIZZ;
        return new C1779370wIO(f38, f39, f40, f44, f45, f46, (f21 * f47) + (f28 * f48) + (f32 * f49), (f24 * f47) + (f30 * f48) + (f33 * f49), (f47 * f25) + (f48 * f31) + (f49 * f34));
    }
}
