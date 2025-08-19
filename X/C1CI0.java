package X;

import android.graphics.Path;

/* renamed from: X.1CI0, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CI0 {
    public char LIZ;
    public final float[] LIZIZ;

    public C1CI0(C1CI0 c1ci0) {
        this.LIZ = c1ci0.LIZ;
        float[] fArr = c1ci0.LIZIZ;
        this.LIZIZ = C2232161CHz.LIZIZ(fArr, fArr.length);
    }

    public C1CI0(char c, float[] fArr) {
        this.LIZ = c;
        this.LIZIZ = fArr;
    }

    public static void LIZIZ(C1CI0[] c1ci0Arr, Path path) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float[] fArr = new float[6];
        char c = 'm';
        char c2 = 0;
        char c3 = 'm';
        int i2 = 0;
        while (i2 < c1ci0Arr.length) {
            C1CI0 c1ci0 = c1ci0Arr[i2];
            char c4 = c1ci0.LIZ;
            float[] fArr2 = c1ci0.LIZIZ;
            float f7 = fArr[c2];
            float f8 = fArr[1];
            float f9 = fArr[2];
            float f10 = fArr[3];
            float f11 = fArr[4];
            float f12 = fArr[5];
            switch (c4) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case 'c':
                    i = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f11, f12);
                    f7 = f11;
                    f9 = f11;
                    f8 = f12;
                    f10 = f12;
                default:
                    i = 2;
                    break;
            }
            int i3 = 0;
            while (i3 < fArr2.length) {
                if (c4 != 'A') {
                    if (c4 != 'C') {
                        if (c4 != 'H') {
                            if (c4 != 'Q') {
                                if (c4 != 'V') {
                                    if (c4 != 'a') {
                                        if (c4 != 'c') {
                                            if (c4 != 'h') {
                                                if (c4 != 'q') {
                                                    if (c4 != 'v') {
                                                        if (c4 != 'L') {
                                                            if (c4 != 'M') {
                                                                if (c4 != 'S') {
                                                                    if (c4 != 'T') {
                                                                        if (c4 != 'l') {
                                                                            if (c4 != c) {
                                                                                if (c4 != 's') {
                                                                                    if (c4 == 't') {
                                                                                        if (c3 != 'q' && c3 != 't' && c3 != 'Q' && c3 != 'T') {
                                                                                            f6 = 0.0f;
                                                                                            f5 = 0.0f;
                                                                                        } else {
                                                                                            f5 = f7 - f9;
                                                                                            f6 = f8 - f10;
                                                                                        }
                                                                                        int i4 = i3 + 1;
                                                                                        path.rQuadTo(f5, f6, fArr2[i3], fArr2[i4]);
                                                                                        f9 = f5 + f7;
                                                                                        f10 = f6 + f8;
                                                                                        f7 += fArr2[i3];
                                                                                        f8 += fArr2[i4];
                                                                                    }
                                                                                } else {
                                                                                    if (c3 != 'c' && c3 != 's' && c3 != 'C' && c3 != 'S') {
                                                                                        f3 = 0.0f;
                                                                                        f4 = 0.0f;
                                                                                    } else {
                                                                                        f3 = f7 - f9;
                                                                                        f4 = f8 - f10;
                                                                                    }
                                                                                    i3 = i3;
                                                                                    int i5 = i3 + 1;
                                                                                    int i6 = i3 + 2;
                                                                                    int i7 = i3 + 3;
                                                                                    path.rCubicTo(f3, f4, fArr2[i3], fArr2[i5], fArr2[i6], fArr2[i7]);
                                                                                    f9 = fArr2[i3] + f7;
                                                                                    f10 = fArr2[i5] + f8;
                                                                                    f7 += fArr2[i6];
                                                                                    f = fArr2[i7];
                                                                                }
                                                                            } else {
                                                                                i3 = i3;
                                                                                float f13 = fArr2[i3];
                                                                                f7 += f13;
                                                                                float f14 = fArr2[i3 + 1];
                                                                                f8 += f14;
                                                                                if (i3 > 0) {
                                                                                    path.rLineTo(f13, f14);
                                                                                } else {
                                                                                    path.rMoveTo(f13, f14);
                                                                                    f12 = f8;
                                                                                    f11 = f7;
                                                                                    f7 = f11;
                                                                                    f8 = f12;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            i3 = i3;
                                                                            int i8 = i3 + 1;
                                                                            path.rLineTo(fArr2[i3], fArr2[i8]);
                                                                            f7 += fArr2[i3];
                                                                            f2 = fArr2[i8];
                                                                        }
                                                                    } else {
                                                                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                                                                            f7 = (f7 * 2.0f) - f9;
                                                                            f8 = (f8 * 2.0f) - f10;
                                                                        }
                                                                        int i9 = i3 + 1;
                                                                        path.quadTo(f7, f8, fArr2[i3], fArr2[i9]);
                                                                        f10 = f8;
                                                                        f9 = f7;
                                                                        c4 = 'T';
                                                                        f7 = fArr2[i3];
                                                                        f8 = fArr2[i9];
                                                                    }
                                                                } else {
                                                                    if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                                                                        f7 = (f7 * 2.0f) - f9;
                                                                        f8 = (f8 * 2.0f) - f10;
                                                                    }
                                                                    int i10 = i3 + 1;
                                                                    int i11 = i3 + 2;
                                                                    int i12 = i3 + 3;
                                                                    path.cubicTo(f7, f8, fArr2[i3], fArr2[i10], fArr2[i11], fArr2[i12]);
                                                                    f9 = fArr2[i3];
                                                                    f10 = fArr2[i10];
                                                                    f7 = fArr2[i11];
                                                                    f8 = fArr2[i12];
                                                                }
                                                            } else {
                                                                i3 = i3;
                                                                f7 = fArr2[i3];
                                                                f8 = fArr2[i3 + 1];
                                                                if (i3 > 0) {
                                                                    path.lineTo(f7, f8);
                                                                } else {
                                                                    path.moveTo(f7, f8);
                                                                    f11 = f7;
                                                                    f12 = f8;
                                                                    f7 = f11;
                                                                    f8 = f12;
                                                                }
                                                            }
                                                        } else {
                                                            i3 = i3;
                                                            int i13 = i3 + 1;
                                                            path.lineTo(fArr2[i3], fArr2[i13]);
                                                            f7 = fArr2[i3];
                                                            f8 = fArr2[i13];
                                                        }
                                                    } else {
                                                        i3 = i3;
                                                        path.rLineTo(0.0f, fArr2[i3]);
                                                        f2 = fArr2[i3];
                                                    }
                                                    f8 += f2;
                                                } else {
                                                    i3 = i3;
                                                    int i14 = i3 + 1;
                                                    int i15 = i3 + 2;
                                                    int i16 = i3 + 3;
                                                    path.rQuadTo(fArr2[i3], fArr2[i14], fArr2[i15], fArr2[i16]);
                                                    f9 = fArr2[i3] + f7;
                                                    f10 = fArr2[i14] + f8;
                                                    f7 += fArr2[i15];
                                                    f = fArr2[i16];
                                                }
                                            } else {
                                                i3 = i3;
                                                path.rLineTo(fArr2[i3], 0.0f);
                                                f7 += fArr2[i3];
                                            }
                                        } else {
                                            i3 = i3;
                                            int i17 = i3 + 2;
                                            int i18 = i3 + 3;
                                            int i19 = i3 + 4;
                                            int i20 = i3 + 5;
                                            path.rCubicTo(fArr2[i3], fArr2[i3 + 1], fArr2[i17], fArr2[i18], fArr2[i19], fArr2[i20]);
                                            f9 = fArr2[i17] + f7;
                                            f10 = fArr2[i18] + f8;
                                            f7 += fArr2[i19];
                                            f = fArr2[i20];
                                        }
                                        f8 += f;
                                    } else {
                                        int i21 = i3 + 5;
                                        float f15 = fArr2[i21] + f7;
                                        int i22 = i3 + 6;
                                        float f16 = fArr2[i22] + f8;
                                        float f17 = fArr2[i3];
                                        float f18 = fArr2[i3 + 1];
                                        float f19 = fArr2[i3 + 2];
                                        if (fArr2[i3 + 3] != 0.0f) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (fArr2[i3 + 4] != 0.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        c4 = 'a';
                                        LIZ(f7, f8, f15, f16, f17, f18, f19, path, z3, z4);
                                        f7 += fArr2[i21];
                                        f8 += fArr2[i22];
                                    }
                                } else {
                                    c4 = 'V';
                                    i3 = i3;
                                    path.lineTo(f7, fArr2[i3]);
                                    f8 = fArr2[i3];
                                }
                            } else {
                                c4 = 'Q';
                                i3 = i3;
                                int i23 = i3 + 1;
                                int i24 = i3 + 2;
                                int i25 = i3 + 3;
                                path.quadTo(fArr2[i3], fArr2[i23], fArr2[i24], fArr2[i25]);
                                f9 = fArr2[i3];
                                f10 = fArr2[i23];
                                f7 = fArr2[i24];
                                f8 = fArr2[i25];
                            }
                        } else {
                            c4 = 'H';
                            i3 = i3;
                            path.lineTo(fArr2[i3], f8);
                            f7 = fArr2[i3];
                        }
                    } else {
                        c4 = 'C';
                        i3 = i3;
                        int i26 = i3 + 2;
                        int i27 = i3 + 3;
                        int i28 = i3 + 4;
                        int i29 = i3 + 5;
                        path.cubicTo(fArr2[i3], fArr2[i3 + 1], fArr2[i26], fArr2[i27], fArr2[i28], fArr2[i29]);
                        f7 = fArr2[i28];
                        f8 = fArr2[i29];
                        f9 = fArr2[i26];
                        f10 = fArr2[i27];
                    }
                    i3 += i;
                    c3 = c4;
                    c = 'm';
                    c2 = 0;
                } else {
                    c4 = 'A';
                    int i30 = i3 + 5;
                    float f20 = fArr2[i30];
                    int i31 = i3 + 6;
                    float f21 = fArr2[i31];
                    float f22 = fArr2[i3];
                    float f23 = fArr2[i3 + 1];
                    float f24 = fArr2[i3 + 2];
                    if (fArr2[i3 + 3] != 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (fArr2[i3 + 4] != 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    LIZ(f7, f8, f20, f21, f22, f23, f24, path, z, z2);
                    f7 = fArr2[i30];
                    f8 = fArr2[i31];
                }
                f10 = f8;
                f9 = f7;
                i3 += i;
                c3 = c4;
                c = 'm';
                c2 = 0;
            }
            fArr[c2] = f7;
            fArr[1] = f8;
            fArr[2] = f9;
            fArr[3] = f10;
            fArr[4] = f11;
            fArr[5] = f12;
            c3 = c1ci0Arr[i2].LIZ;
            i2++;
            c = 'm';
        }
    }

    public static void LIZ(float f, float f2, float f3, float f4, float f5, float f6, float f7, Path path, boolean z, boolean z2) {
        double d;
        double d2;
        boolean z3;
        double radians = Math.toRadians(f7);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d3 = f;
        double d4 = f2;
        double d5 = f5;
        double d6 = ((d3 * dCos) + (d4 * dSin)) / d5;
        double d7 = f6;
        double d8 = (((-f) * dSin) + (d4 * dCos)) / d7;
        double d9 = f4;
        double d10 = ((f3 * dCos) + (d9 * dSin)) / d5;
        double d11 = (((-f3) * dSin) + (d9 * dCos)) / d7;
        double d12 = d6 - d10;
        double d13 = d8 - d11;
        double d14 = (d6 + d10) / 2.0d;
        double d15 = (d8 + d11) / 2.0d;
        double d16 = (d12 * d12) + (d13 * d13);
        if (d16 == 0.0d) {
            return;
        }
        double d17 = (1.0d / d16) - 0.25d;
        if (d17 < 0.0d) {
            float fSqrt = (float) (Math.sqrt(d16) / 1.99999d);
            LIZ(f, f2, f3, f4, f5 * fSqrt, f6 * fSqrt, f7, path, z, z2);
            return;
        }
        double dSqrt = Math.sqrt(d17);
        double d18 = d12 * dSqrt;
        double d19 = dSqrt * d13;
        if (z == z2) {
            d = d14 - d19;
            d2 = d15 + d18;
        } else {
            d = d14 + d19;
            d2 = d15 - d18;
        }
        double dAtan2 = Math.atan2(d8 - d2, d6 - d);
        double dAtan22 = Math.atan2(d11 - d2, d10 - d) - dAtan2;
        if (dAtan22 >= 0.0d) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 != z3) {
            if (dAtan22 > 0.0d) {
                dAtan22 -= 6.283185307179586d;
            } else {
                dAtan22 += 6.283185307179586d;
            }
        }
        double d20 = d * d5;
        double d21 = d2 * d7;
        double d22 = (d20 * dCos) - (d21 * dSin);
        double d23 = (d20 * dSin) + (d21 * dCos);
        int iCeil = (int) Math.ceil(Math.abs((dAtan22 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d24 = -d5;
        double d25 = d24 * dCos2;
        double d26 = d7 * dSin2;
        double d27 = (d25 * dSin3) - (d26 * dCos3);
        double d28 = d24 * dSin2;
        double d29 = d7 * dCos2;
        double d30 = (dSin3 * d28) + (dCos3 * d29);
        double d31 = dAtan22 / iCeil;
        int i = 0;
        while (i < iCeil) {
            double d32 = dAtan2 + d31;
            double dSin4 = Math.sin(d32);
            double dCos4 = Math.cos(d32);
            double d33 = (d22 + ((d5 * dCos2) * dCos4)) - (d26 * dSin4);
            double d34 = d23 + (d5 * dSin2 * dCos4) + (d29 * dSin4);
            double d35 = (d25 * dSin4) - (d26 * dCos4);
            double d36 = (dSin4 * d28) + (dCos4 * d29);
            double d37 = d32 - dAtan2;
            double dTan = Math.tan(d37 / 2.0d);
            double dSin5 = (Math.sin(d37) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) (d3 + (d27 * dSin5)), (float) (d4 + (d30 * dSin5)), (float) (d33 - (dSin5 * d35)), (float) (d34 - (dSin5 * d36)), (float) d33, (float) d34);
            i++;
            dAtan2 = d32;
            d30 = d36;
            d27 = d35;
            d3 = d33;
            d4 = d34;
        }
    }
}
