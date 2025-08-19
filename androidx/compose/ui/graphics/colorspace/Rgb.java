package androidx.compose.ui.graphics.colorspace;

import X.C0FB9;
import X.C0FBE;
import X.C1GTJ;
import X.C1I2I;
import X.C1I2R;
import X.C1I2W;
import X.C1I2X;
import X.C2380921I2d;
import X.InterfaceC2380931I2e;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class Rgb extends C0FBE {
    public static final C2380921I2d LJIIZILJ = new InterfaceC2380931I2e() { // from class: X.1I2d
        @Override // X.InterfaceC2380931I2e
        public final double LIZ(double d) {
            return d;
        }
    };
    public final C1GTJ LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final C1I2I LJI;
    public final float[] LJII;
    public final float[] LJIIIIZZ;
    public final float[] LJIIIZ;
    public final InterfaceC2380931I2e LJIIJ;
    public final Function1<Double, Double> LJIIJJI;
    public final C1I2W LJIIL;
    public final InterfaceC2380931I2e LJIILIIL;
    public final Function1<Double, Double> LJIILJJIL;
    public final C1I2X LJIILL;
    public final boolean LJIILLIIL;

    @Override // X.C0FBE
    public final boolean LIZLLL() {
        return this.LJIILLIIL;
    }

    @Override // X.C0FBE
    public final int hashCode() {
        int iFloatToIntBits;
        int iFloatToIntBits2;
        int iHashCode = ((((super.hashCode() * 31) + this.LIZLLL.hashCode()) * 31) + Arrays.hashCode(this.LJII)) * 31;
        float f = this.LJ;
        int iHashCode2 = 0;
        if (f == 0.0f) {
            iFloatToIntBits = 0;
        } else {
            iFloatToIntBits = Float.floatToIntBits(f);
        }
        int i = (iHashCode + iFloatToIntBits) * 31;
        float f2 = this.LJFF;
        if (f2 == 0.0f) {
            iFloatToIntBits2 = 0;
        } else {
            iFloatToIntBits2 = Float.floatToIntBits(f2);
        }
        int i2 = (i + iFloatToIntBits2) * 31;
        C1I2I c1i2i = this.LJI;
        if (c1i2i != null) {
            iHashCode2 = c1i2i.hashCode();
        }
        int i3 = i2 + iHashCode2;
        if (this.LJI == null) {
            return (((i3 * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIILIIL.hashCode();
        }
        return i3;
    }

    @Override // X.C0FBE
    public final float LIZIZ(int i) {
        return this.LJFF;
    }

    @Override // X.C0FBE
    public final float LIZJ(int i) {
        return this.LJ;
    }

    @Override // X.C0FBE
    public final float[] LIZ(float[] fArr) {
        C1I2R.LJI(this.LJIIIZ, fArr);
        fArr[0] = (float) this.LJIIL.LIZ(fArr[0]);
        fArr[1] = (float) this.LJIIL.LIZ(fArr[1]);
        fArr[2] = (float) this.LJIIL.LIZ(fArr[2]);
        return fArr;
    }

    @Override // X.C0FBE
    public final float[] LJFF(float[] fArr) {
        fArr[0] = (float) this.LJIILL.LIZ(fArr[0]);
        fArr[1] = (float) this.LJIILL.LIZ(fArr[1]);
        fArr[2] = (float) this.LJIILL.LIZ(fArr[2]);
        C1I2R.LJI(this.LJIIIIZZ, fArr);
        return fArr;
    }

    @Override // X.C0FBE
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Rgb.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Rgb rgb = (Rgb) obj;
        if (Float.compare(rgb.LJ, this.LJ) != 0 || Float.compare(rgb.LJFF, this.LJFF) != 0 || !Intrinsics.areEqual(this.LIZLLL, rgb.LIZLLL) || !Arrays.equals(this.LJII, rgb.LJII)) {
            return false;
        }
        C1I2I c1i2i = this.LJI;
        if (c1i2i != null) {
            return Intrinsics.areEqual(c1i2i, rgb.LJI);
        }
        if (rgb.LJI == null) {
            return true;
        }
        if (!Intrinsics.areEqual(this.LJIIJ, rgb.LJIIJ)) {
            return false;
        }
        return Intrinsics.areEqual(this.LJIILIIL, rgb.LJIILIIL);
    }

    @Override // X.C0FBE
    public final float LJI(float f, float f2, float f3) {
        return C1I2R.LJIIIZ((float) this.LJIILL.LIZ(f), (float) this.LJIILL.LIZ(f2), (float) this.LJIILL.LIZ(f3), this.LJIIIIZZ);
    }

    @Override // X.C0FBE
    public final long LJ(float f, float f2, float f3) {
        float fLIZ = (float) this.LJIILL.LIZ(f);
        float fLIZ2 = (float) this.LJIILL.LIZ(f2);
        float fLIZ3 = (float) this.LJIILL.LIZ(f3);
        float fLJII = C1I2R.LJII(fLIZ, fLIZ2, fLIZ3, this.LJIIIIZZ);
        float fLJIIIIZZ = C1I2R.LJIIIIZZ(fLIZ, fLIZ2, fLIZ3, this.LJIIIIZZ);
        return (Float.floatToRawIntBits(fLJII) << 32) | (Float.floatToRawIntBits(fLJIIIIZZ) & 4294967295L);
    }

    public Rgb(String str, float[] fArr, C1GTJ c1gtj, final C1I2I c1i2i, int i) {
        InterfaceC2380931I2e interfaceC2380931I2e;
        InterfaceC2380931I2e interfaceC2380931I2e2;
        double d = c1i2i.LJFF;
        if (d == 0.0d && c1i2i.LJI == 0.0d) {
            interfaceC2380931I2e = new InterfaceC2380931I2e() { // from class: X.1I2L
                @Override // X.InterfaceC2380931I2e
                public final double LIZ(double d2) {
                    C1I2I c1i2i2 = c1i2i;
                    double d3 = c1i2i2.LIZIZ;
                    double d4 = c1i2i2.LIZJ;
                    double d5 = c1i2i2.LIZLLL;
                    double d6 = c1i2i2.LJ;
                    double d7 = c1i2i2.LIZ;
                    if (d2 >= d6 * d5) {
                        return (Math.pow(d2, 1.0d / d7) - d4) / d3;
                    }
                    return d2 / d5;
                }
            };
        } else {
            interfaceC2380931I2e = new InterfaceC2380931I2e() { // from class: X.1I2J
                @Override // X.InterfaceC2380931I2e
                public final double LIZ(double d2) {
                    C1I2I c1i2i2 = c1i2i;
                    double d3 = c1i2i2.LIZIZ;
                    double d4 = c1i2i2.LIZJ;
                    double d5 = c1i2i2.LIZLLL;
                    double d6 = c1i2i2.LJ;
                    double d7 = c1i2i2.LJFF;
                    double d8 = c1i2i2.LJI;
                    double d9 = c1i2i2.LIZ;
                    if (d2 >= d6 * d5) {
                        return (Math.pow(d2 - d7, 1.0d / d9) - d4) / d3;
                    }
                    return (d2 - d8) / d5;
                }
            };
        }
        if (d == 0.0d && c1i2i.LJI == 0.0d) {
            interfaceC2380931I2e2 = new InterfaceC2380931I2e() { // from class: X.1I2M
                @Override // X.InterfaceC2380931I2e
                public final double LIZ(double d2) {
                    C1I2I c1i2i2 = c1i2i;
                    double d3 = c1i2i2.LIZIZ;
                    double d4 = c1i2i2.LIZJ;
                    double d5 = c1i2i2.LIZLLL;
                    double d6 = c1i2i2.LJ;
                    double d7 = c1i2i2.LIZ;
                    if (d2 >= d6) {
                        return Math.pow((d3 * d2) + d4, d7);
                    }
                    return d2 * d5;
                }
            };
        } else {
            interfaceC2380931I2e2 = new InterfaceC2380931I2e() { // from class: X.1I2K
                @Override // X.InterfaceC2380931I2e
                public final double LIZ(double d2) {
                    C1I2I c1i2i2 = c1i2i;
                    double d3 = c1i2i2.LIZIZ;
                    double d4 = c1i2i2.LIZJ;
                    double d5 = c1i2i2.LIZLLL;
                    double d6 = c1i2i2.LJ;
                    double d7 = c1i2i2.LJFF;
                    double d8 = c1i2i2.LJI;
                    double d9 = c1i2i2.LIZ;
                    if (d2 >= d6) {
                        return Math.pow((d3 * d2) + d4, d9) + d7;
                    }
                    return (d5 * d2) + d8;
                }
            };
        }
        this(str, fArr, c1gtj, null, interfaceC2380931I2e, interfaceC2380931I2e2, 0.0f, 1.0f, c1i2i, i);
    }

    @Override // X.C0FBE
    public final long LJII(float f, float f2, float f3, float f4, C0FBE c0fbe) {
        return C0FB9.LIZ((float) this.LJIIL.LIZ(C1I2R.LJII(f, f2, f3, this.LJIIIZ)), (float) this.LJIIL.LIZ(C1I2R.LJIIIIZZ(f, f2, f3, this.LJIIIZ)), (float) this.LJIIL.LIZ(C1I2R.LJIIIZ(f, f2, f3, this.LJIIIZ)), f4, c0fbe);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Rgb(String str, float[] fArr, C1GTJ c1gtj, final double d, float f, float f2, int i) {
        boolean z;
        InterfaceC2380931I2e interfaceC2380931I2e;
        if (d == 1.0d) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC2380931I2e interfaceC2380931I2e2 = LJIIZILJ;
        if (z) {
            interfaceC2380931I2e = interfaceC2380931I2e2;
        } else {
            interfaceC2380931I2e = new InterfaceC2380931I2e() { // from class: X.1I2N
                @Override // X.InterfaceC2380931I2e
                public final double LIZ(double d2) {
                    double d3 = d;
                    if (d2 < 0.0d) {
                        d2 = 0.0d;
                    }
                    return Math.pow(d2, 1.0d / d3);
                }
            };
        }
        this(str, fArr, c1gtj, null, interfaceC2380931I2e, d != 1.0d ? new InterfaceC2380931I2e() { // from class: X.1I2O
            @Override // X.InterfaceC2380931I2e
            public final double LIZ(double d2) {
                double d3 = d;
                if (d2 < 0.0d) {
                    d2 = 0.0d;
                }
                return Math.pow(d2, d3);
            }
        } : interfaceC2380931I2e2, f, f2, new C1I2I(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x01c4 A[EDGE_INSN: B:66:0x01c4->B:37:0x01c4 BREAK  A[LOOP:0: B:33:0x01aa->B:68:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Rgb(java.lang.String r37, float[] r38, X.C1GTJ r39, float[] r40, X.InterfaceC2380931I2e r41, X.InterfaceC2380931I2e r42, float r43, float r44, X.C1I2I r45, int r46) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.Rgb.<init>(java.lang.String, float[], X.1GTJ, float[], X.1I2e, X.1I2e, float, float, X.1I2I, int):void");
    }
}
