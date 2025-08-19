package X;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.Version;
import java.util.ArrayList;

/* renamed from: X.0wIC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1779250wIC {
    public final BitMatrix LIZ;
    public InterfaceC1779110wHy LIZIZ;

    public C1779250wIC(BitMatrix bitMatrix) {
        this.LIZ = bitMatrix;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.google.zxing.ResultPoint[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [X.0wIJ] */
    /* JADX WARN: Type inference failed for: r11v2, types: [com.google.zxing.ResultPoint] */
    /* JADX WARN: Type inference failed for: r11v7, types: [int] */
    /* JADX WARN: Type inference failed for: r11v8, types: [int] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r29v0, types: [X.0wIC] */
    public final C1779330wIK LIZJ(C1779240wIB c1779240wIB) throws NotFoundException, FormatException {
        ?? y;
        float x;
        float y2;
        float f;
        ResultPoint[] resultPointArr;
        C1779230wIA c1779230wIA = c1779240wIB.LIZIZ;
        C1779230wIA c1779230wIA2 = c1779240wIB.LIZJ;
        C1779230wIA c1779230wIA3 = c1779240wIB.LIZ;
        float fLIZ = (LIZ(c1779230wIA, c1779230wIA2) + LIZ(c1779230wIA, c1779230wIA3)) / 2.0f;
        if (fLIZ >= 1.0f) {
            int iLIZ = ((C1779340wIL.LIZ(ResultPoint.LIZ(c1779230wIA, c1779230wIA2) / fLIZ) + C1779340wIL.LIZ(ResultPoint.LIZ(c1779230wIA, c1779230wIA3) / fLIZ)) / 2) + 7;
            int i = iLIZ & 3;
            if (i != 0) {
                if (i != 2) {
                    if (i == 3) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else {
                    iLIZ--;
                }
            } else {
                iLIZ++;
            }
            if (iLIZ % 4 == 1) {
                try {
                    Version versionLIZLLL = Version.LIZLLL((iLIZ - 17) / 4);
                    int i2 = ((versionLIZLLL.LIZ * 4) + 17) - 7;
                    if (versionLIZLLL.getAlignmentPatternCenters().length > 0) {
                        float x2 = (c1779230wIA2.getX() - c1779230wIA.getX()) + c1779230wIA3.getX();
                        float y3 = (c1779230wIA2.getY() - c1779230wIA.getY()) + c1779230wIA3.getY();
                        float f2 = 1.0f - (3.0f / i2);
                        int x3 = (int) (c1779230wIA.getX() + ((x2 - c1779230wIA.getX()) * f2));
                        y = (int) (c1779230wIA.getY() + (f2 * (y3 - c1779230wIA.getY())));
                        int i3 = 4;
                        do {
                            try {
                                y = LIZIZ(fLIZ, i3, x3, y);
                                break;
                            } catch (NotFoundException unused) {
                                i3 <<= 1;
                            }
                        } while (i3 <= 16);
                        y = 0;
                    } else {
                        y = 0;
                    }
                    float f3 = iLIZ - 3.5f;
                    if (y != 0) {
                        x = y.getX();
                        y2 = y.getY();
                        f = f3 - 3.0f;
                    } else {
                        x = (c1779230wIA2.getX() - c1779230wIA.getX()) + c1779230wIA3.getX();
                        y2 = (c1779230wIA2.getY() - c1779230wIA.getY()) + c1779230wIA3.getY();
                        f = f3;
                    }
                    BitMatrix bitMatrixLIZ = AbstractC1779350wIM.LIZ.LIZ(this.LIZ, iLIZ, iLIZ, C1779370wIO.LIZ(3.5f, 3.5f, f3, 3.5f, f, f, 3.5f, f3, c1779230wIA.getX(), c1779230wIA.getY(), c1779230wIA2.getX(), c1779230wIA2.getY(), x, y2, c1779230wIA3.getX(), c1779230wIA3.getY()));
                    if (y == 0) {
                        resultPointArr = new ResultPoint[]{c1779230wIA3, c1779230wIA, c1779230wIA2};
                    } else {
                        resultPointArr = new ResultPoint[]{c1779230wIA3, c1779230wIA, c1779230wIA2, y};
                    }
                    return new C1779330wIK(bitMatrixLIZ, resultPointArr);
                } catch (IllegalArgumentException unused2) {
                    throw FormatException.getFormatInstance();
                }
            }
            throw FormatException.getFormatInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final float LIZ(C1779230wIA c1779230wIA, C1779230wIA c1779230wIA2) {
        float fLJ = LJ((int) c1779230wIA.getX(), (int) c1779230wIA.getY(), (int) c1779230wIA2.getX(), (int) c1779230wIA2.getY());
        float fLJ2 = LJ((int) c1779230wIA2.getX(), (int) c1779230wIA2.getY(), (int) c1779230wIA.getX(), (int) c1779230wIA.getY());
        if (Float.isNaN(fLJ)) {
            return fLJ2 / 7.0f;
        }
        if (Float.isNaN(fLJ2)) {
            return fLJ / 7.0f;
        }
        return (fLJ + fLJ2) / 14.0f;
    }

    public final float LJ(int i, int i2, int i3, int i4) {
        float width;
        float height;
        float fLIZLLL = LIZLLL(i, i2, i3, i4);
        int width2 = i - (i3 - i);
        int height2 = 0;
        if (width2 < 0) {
            width = i / (i - width2);
            width2 = 0;
        } else if (width2 >= this.LIZ.getWidth()) {
            width = ((this.LIZ.getWidth() - 1) - i) / (width2 - i);
            width2 = this.LIZ.getWidth() - 1;
        } else {
            width = 1.0f;
        }
        float f = i2;
        int i5 = (int) (f - ((i4 - i2) * width));
        if (i5 < 0) {
            height = f / (i2 - i5);
        } else if (i5 >= this.LIZ.getHeight()) {
            height = ((this.LIZ.getHeight() - 1) - i2) / (i5 - i2);
            height2 = this.LIZ.getHeight() - 1;
        } else {
            height2 = i5;
            height = 1.0f;
        }
        return (fLIZLLL + LIZLLL(i, i2, (int) (i + ((width2 - i) * height)), height2)) - 1.0f;
    }

    public final C1779320wIJ LIZIZ(float f, float f2, int i, int i2) throws NotFoundException {
        int i3;
        C1779320wIJ c1779320wIJLIZIZ;
        C1779320wIJ c1779320wIJLIZIZ2;
        int i4 = (int) (f2 * f);
        int iMax = Math.max(0, i - i4);
        int iMin = Math.min(this.LIZ.getWidth() - 1, i + i4) - iMax;
        float f3 = 3.0f * f;
        if (iMin >= f3) {
            int iMax2 = Math.max(0, i2 - i4);
            int iMin2 = Math.min(this.LIZ.getHeight() - 1, i2 + i4) - iMax2;
            if (iMin2 >= f3) {
                C1779260wID c1779260wID = new C1779260wID(this.LIZ, iMax, iMax2, iMin, iMin2, f, this.LIZIZ);
                int i5 = c1779260wID.LIZJ;
                int i6 = c1779260wID.LJFF;
                int i7 = c1779260wID.LJ + i5;
                int i8 = c1779260wID.LIZLLL + (i6 / 2);
                int[] iArr = new int[3];
                for (int i9 = 0; i9 < i6; i9++) {
                    if ((i9 & 1) == 0) {
                        i3 = (i9 + 1) / 2;
                    } else {
                        i3 = -((i9 + 1) / 2);
                    }
                    int i10 = i3 + i8;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = 0;
                    int i11 = i5;
                    while (i11 < i7 && !c1779260wID.LIZ.get(i11, i10)) {
                        i11++;
                    }
                    int i12 = 0;
                    while (i11 < i7) {
                        if (c1779260wID.LIZ.get(i11, i10)) {
                            if (i12 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i12 == 2) {
                                if (c1779260wID.LIZ(iArr) && (c1779320wIJLIZIZ2 = c1779260wID.LIZIZ(i10, i11, iArr)) != null) {
                                    return c1779320wIJLIZIZ2;
                                }
                                iArr[0] = iArr[2];
                                iArr[1] = 1;
                                iArr[2] = 0;
                                i12 = 1;
                            } else {
                                i12++;
                                iArr[i12] = iArr[i12] + 1;
                            }
                        } else {
                            if (i12 == 1) {
                                i12 = 2;
                            }
                            iArr[i12] = iArr[i12] + 1;
                        }
                        i11++;
                    }
                    if (c1779260wID.LIZ(iArr) && (c1779320wIJLIZIZ = c1779260wID.LIZIZ(i10, i7, iArr)) != null) {
                        return c1779320wIJLIZIZ;
                    }
                }
                if (!((ArrayList) c1779260wID.LIZIZ).isEmpty()) {
                    return (C1779320wIJ) ((ArrayList) c1779260wID.LIZIZ).get(0);
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final float LIZLLL(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2;
        int i11 = i3;
        int i12 = i;
        int i13 = 1;
        if (Math.abs(i4 - i2) > Math.abs(i11 - i12)) {
            z = true;
            i5 = i2;
            i6 = i4;
        } else {
            z = false;
            i5 = i12;
            i12 = i2;
            i6 = i11;
            i11 = i4;
        }
        int iAbs = Math.abs(i6 - i5);
        int i14 = i11 - i12;
        int iAbs2 = Math.abs(i14);
        int i15 = (-iAbs) / 2;
        int i16 = -1;
        if (i5 < i6) {
            i7 = 1;
        } else {
            i7 = -1;
        }
        if (i12 < i11) {
            i16 = 1;
        }
        int i17 = i6 + i7;
        int i18 = i5;
        int i19 = i12;
        int i20 = 0;
        while (true) {
            if (i18 != i17) {
                if (z) {
                    i9 = i19;
                } else {
                    i9 = i18;
                }
                if (z) {
                    i10 = i18;
                } else {
                    i10 = i19;
                }
                if (i20 == i13) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 == this.LIZ.get(i9, i10)) {
                    if (i20 == 2) {
                        double d = i18 - i5;
                        double d2 = i19 - i12;
                        return (float) Math.sqrt((d * d) + (d2 * d2));
                    }
                    i20++;
                }
                i15 += iAbs2;
                if (i15 > 0) {
                    if (i19 != i11) {
                        i19 += i16;
                        i15 -= iAbs;
                    } else {
                        i8 = 2;
                        break;
                    }
                }
                i18 += i7;
                i13 = 1;
            } else {
                i8 = 2;
                break;
            }
        }
        if (i20 == i8) {
            double d3 = i17 - i5;
            double d4 = i14;
            return (float) Math.sqrt((d3 * d3) + (d4 * d4));
        }
        return Float.NaN;
    }
}
