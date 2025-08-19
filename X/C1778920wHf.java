package X;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.0wHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778920wHf extends AbstractC1778880wHb {
    public static final char[] LIZLLL = "0123456789-$:/.+ABCD".toCharArray();
    public static final int[] LJ = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};
    public static final char[] LJFF = {'A', 'B', 'C', 'D'};
    public final StringBuilder LIZ = new StringBuilder(20);
    public int[] LIZIZ = new int[80];
    public int LIZJ = 0;

    public final int LJFF(int i) {
        int i2 = i + 7;
        if (i2 >= this.LIZJ) {
            return -1;
        }
        int[] iArr = this.LIZIZ;
        int i3 = UserPublishActiveness.INVALID_VALUE;
        int i4 = 0;
        int i5 = UserPublishActiveness.INVALID_VALUE;
        int i6 = 0;
        for (int i7 = i; i7 < i2; i7 += 2) {
            int i8 = iArr[i7];
            if (i8 < i5) {
                i5 = i8;
            }
            if (i8 > i6) {
                i6 = i8;
            }
        }
        int i9 = (i5 + i6) / 2;
        int i10 = 0;
        for (int i11 = i + 1; i11 < i2; i11 += 2) {
            int i12 = iArr[i11];
            if (i12 < i3) {
                i3 = i12;
            }
            if (i12 > i10) {
                i10 = i12;
            }
        }
        int i13 = (i3 + i10) / 2;
        int i14 = 128;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int i17 = i9;
            while (true) {
                i14 >>= 1;
                if (iArr[i + i15] > i17) {
                    i16 |= i14;
                }
                i15++;
                if (i15 >= 7) {
                    break;
                }
                if ((i15 & 1) != 0) {
                    i17 = i13;
                }
            }
        }
        while (true) {
            int[] iArr2 = LJ;
            if (i4 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i4] == i16) {
                return i4;
            }
            i4++;
        }
    }

    public static boolean LJ(char c, char[] cArr) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.AbstractC1778880wHb
    public final Result LIZ(int i, C1779130wI0 c1779130wI0, Map<DecodeHintType, ?> map) throws NotFoundException {
        Arrays.fill(this.LIZIZ, 0);
        this.LIZJ = 0;
        int iLJIIIIZZ = c1779130wI0.LJIIIIZZ(0);
        int i2 = c1779130wI0.b;
        if (iLJIIIIZZ < i2) {
            int i3 = 0;
            boolean z = true;
            while (iLJIIIIZZ < i2) {
                if (c1779130wI0.LJFF(iLJIIIIZZ) != z) {
                    i3++;
                } else {
                    int[] iArr = this.LIZIZ;
                    int i4 = this.LIZJ;
                    iArr[i4] = i3;
                    int i5 = i4 + 1;
                    this.LIZJ = i5;
                    if (i5 >= iArr.length) {
                        int[] iArr2 = new int[i5 << 1];
                        System.arraycopy(iArr, 0, iArr2, 0, i5);
                        this.LIZIZ = iArr2;
                    }
                    z = !z;
                    i3 = 1;
                }
                iLJIIIIZZ++;
            }
            int[] iArr3 = this.LIZIZ;
            int i6 = this.LIZJ;
            iArr3[i6] = i3;
            int i7 = i6 + 1;
            this.LIZJ = i7;
            if (i7 >= iArr3.length) {
                int[] iArr4 = new int[i7 << 1];
                System.arraycopy(iArr3, 0, iArr4, 0, i7);
                this.LIZIZ = iArr4;
            }
            int i8 = 1;
            while (i8 < this.LIZJ) {
                int iLJFF = LJFF(i8);
                if (iLJFF != -1 && LJ(LIZLLL[iLJFF], LJFF)) {
                    int i9 = 0;
                    for (int i10 = i8; i10 < i8 + 7; i10++) {
                        i9 += this.LIZIZ[i10];
                    }
                    if (i8 == 1 || this.LIZIZ[i8 - 1] >= i9 / 2) {
                        this.LIZ.setLength(0);
                        int i11 = i8;
                        do {
                            int iLJFF2 = LJFF(i11);
                            if (iLJFF2 != -1) {
                                this.LIZ.append((char) iLJFF2);
                                i11 += 8;
                                if (this.LIZ.length() > 1 && LJ(LIZLLL[iLJFF2], LJFF)) {
                                    break;
                                }
                            } else {
                                throw NotFoundException.getNotFoundInstance();
                            }
                        } while (i11 < this.LIZJ);
                        int i12 = i11 - 1;
                        int i13 = this.LIZIZ[i12];
                        int i14 = -8;
                        int i15 = 0;
                        do {
                            i15 += this.LIZIZ[i11 + i14];
                            i14++;
                        } while (i14 < -1);
                        if (i11 < this.LIZJ && i13 < i15 / 2) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        int[] iArr5 = {0, 0, 0, 0};
                        int[] iArr6 = {0, 0, 0, 0};
                        int length = this.LIZ.length() - 1;
                        int i16 = i8;
                        int i17 = 0;
                        while (true) {
                            int i18 = LJ[this.LIZ.charAt(i17)];
                            int i19 = 6;
                            do {
                                int i20 = (i19 & 1) + ((i18 & 1) << 1);
                                iArr5[i20] = iArr5[i20] + this.LIZIZ[i16 + i19];
                                iArr6[i20] = iArr6[i20] + 1;
                                i18 >>= 1;
                                i19--;
                            } while (i19 >= 0);
                            if (i17 >= length) {
                                break;
                            }
                            i16 += 8;
                            i17++;
                        }
                        float[] fArr = new float[4];
                        float[] fArr2 = new float[4];
                        int i21 = 0;
                        do {
                            fArr2[i21] = 0.0f;
                            int i22 = i21 + 2;
                            float f = iArr5[i22];
                            float f2 = iArr6[i22];
                            float f3 = ((iArr5[i21] / iArr6[i21]) + (f / f2)) / 2.0f;
                            fArr2[i22] = f3;
                            fArr[i21] = f3;
                            fArr[i22] = ((f * 2.0f) + 1.5f) / f2;
                            i21++;
                        } while (i21 < 2);
                        int i23 = i8;
                        int i24 = 0;
                        loop8: while (true) {
                            int i25 = LJ[this.LIZ.charAt(i24)];
                            int i26 = 6;
                            do {
                                int i27 = (i26 & 1) + ((i25 & 1) << 1);
                                float f4 = this.LIZIZ[i23 + i26];
                                if (f4 < fArr2[i27] || f4 > fArr[i27]) {
                                    break loop8;
                                }
                                i25 >>= 1;
                                i26--;
                            } while (i26 >= 0);
                            if (i24 < length) {
                                i23 += 8;
                                i24++;
                            } else {
                                for (int i28 = 0; i28 < this.LIZ.length(); i28++) {
                                    StringBuilder sb = this.LIZ;
                                    sb.setCharAt(i28, LIZLLL[sb.charAt(i28)]);
                                }
                                char cCharAt = this.LIZ.charAt(0);
                                char[] cArr = LJFF;
                                if (LJ(cCharAt, cArr)) {
                                    StringBuilder sb2 = this.LIZ;
                                    if (LJ(sb2.charAt(sb2.length() - 1), cArr)) {
                                        if (this.LIZ.length() > 3) {
                                            if (map == null || !map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
                                                StringBuilder sb3 = this.LIZ;
                                                sb3.deleteCharAt(sb3.length() - 1);
                                                this.LIZ.deleteCharAt(0);
                                            }
                                            int i29 = 0;
                                            for (int i30 = 0; i30 < i8; i30++) {
                                                i29 += this.LIZIZ[i30];
                                            }
                                            float f5 = i29;
                                            while (i8 < i12) {
                                                i29 += this.LIZIZ[i8];
                                                i8++;
                                            }
                                            float f6 = i29;
                                            float f7 = i;
                                            return new Result(this.LIZ.toString(), null, new ResultPoint[]{new ResultPoint(f5, f7), new ResultPoint(f6, f7)}, BarcodeFormat.CODABAR);
                                        }
                                        throw NotFoundException.getNotFoundInstance();
                                    }
                                    throw NotFoundException.getNotFoundInstance();
                                }
                                throw NotFoundException.getNotFoundInstance();
                            }
                        }
                        throw NotFoundException.getNotFoundInstance();
                    }
                }
                i8 += 2;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
