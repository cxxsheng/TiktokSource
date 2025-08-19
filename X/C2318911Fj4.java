package X;

import bytekn.foundation.encryption.Padding;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1Fj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318911Fj4 {
    public static int[] LIZIZ(byte[] bArr) {
        int length = bArr.length / 4;
        int[] iArr = new int[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            int i4 = bArr[i] & 255;
            int i5 = i3 + 1;
            int i6 = bArr[i3] & 255;
            int i7 = i5 + 1;
            int i8 = bArr[i5] & 255;
            i = i7 + 1;
            iArr[i2] = (i4 << 24) | (i6 << 16) | (i8 << 8) | ((bArr[i7] & 255) << 0);
        }
        return iArr;
    }

    public static byte[] LIZ(byte[] data, byte[] key, byte[] iv, Padding padding) {
        int length;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(padding, "padding");
        C2318921Fj5 c2318921Fj5 = new C2318921Fj5(key);
        int[] iArrLIZIZ = LIZIZ(data);
        int length2 = iArrLIZIZ.length;
        byte[] bArr = new byte[16];
        char c = 0;
        if (iv.length < 16) {
            length = iv.length;
        } else {
            length = 16;
        }
        C2318351FiA.LIZ(0, iv, 0, bArr, length);
        int[] iArrLIZIZ2 = LIZIZ(bArr);
        int i = iArrLIZIZ2[0];
        char c2 = 1;
        int i2 = iArrLIZIZ2[1];
        int i3 = iArrLIZIZ2[2];
        int i4 = iArrLIZIZ2[3];
        IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, length2), 4);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
            while (true) {
                int i5 = first + step;
                int i6 = iArrLIZIZ[first];
                int i7 = first + 1;
                int i8 = iArrLIZIZ[i7];
                int i9 = first + 2;
                int i10 = iArrLIZIZ[i9];
                int i11 = first + 3;
                int i12 = iArrLIZIZ[i11];
                int i13 = iArrLIZIZ[i7];
                iArrLIZIZ[i7] = iArrLIZIZ[i11];
                iArrLIZIZ[i11] = i13;
                int[] iArr = c2318921Fj5.LJFF;
                int[] iArr2 = C2318921Fj5.LJIIL;
                int[] iArr3 = C2318921Fj5.LJIILIIL;
                int[] iArr4 = C2318921Fj5.LJIILJJIL;
                int[] iArr5 = C2318921Fj5.LJIILL;
                int[] iArr6 = C2318921Fj5.LJII;
                int i14 = iArrLIZIZ[first] ^ iArr[c];
                int i15 = iArrLIZIZ[i7] ^ iArr[c2];
                int i16 = iArrLIZIZ[i9] ^ iArr[2];
                int i17 = iArr[3] ^ i13;
                int i18 = c2318921Fj5.LIZJ;
                int i19 = 1;
                int i20 = 4;
                while (i19 < i18) {
                    i19++;
                    int i21 = i20 + 1;
                    int i22 = (((iArr2[(i14 >>> 24) & 255] ^ iArr3[(i15 >>> 16) & 255]) ^ iArr4[(i16 >>> 8) & 255]) ^ iArr5[(i17 >>> 0) & 255]) ^ iArr[i20];
                    int i23 = i21 + 1;
                    int i24 = (((iArr3[(i16 >>> 16) & 255] ^ iArr2[(i15 >>> 24) & 255]) ^ iArr4[(i17 >>> 8) & 255]) ^ iArr5[(i14 >>> 0) & 255]) ^ iArr[i21];
                    int i25 = i23 + 1;
                    int i26 = (((iArr3[(i17 >>> 16) & 255] ^ iArr2[(i16 >>> 24) & 255]) ^ iArr4[(i14 >>> 8) & 255]) ^ iArr5[(i15 >>> 0) & 255]) ^ iArr[i23];
                    i20 = i25 + 1;
                    i17 = (((iArr3[(i14 >>> 16) & 255] ^ iArr2[(i17 >>> 24) & 255]) ^ iArr4[(i15 >>> 8) & 255]) ^ iArr5[(i16 >>> 0) & 255]) ^ iArr[i25];
                    i14 = i22;
                    i15 = i24;
                    i16 = i26;
                }
                int i27 = i20 + 1;
                int i28 = ((((iArr6[(i14 >>> 24) & 255] << 24) | (iArr6[(i15 >>> 16) & 255] << 16)) | (iArr6[(i16 >>> 8) & 255] << 8)) | iArr6[(i17 >>> 0) & 255]) ^ iArr[i20];
                int i29 = i27 + 1;
                int i30 = iArr[i27] ^ ((((iArr6[(i15 >>> 24) & 255] << 24) | (iArr6[(i16 >>> 16) & 255] << 16)) | (iArr6[(i17 >>> 8) & 255] << 8)) | iArr6[(i14 >>> 0) & 255]);
                int i31 = ((((iArr6[(i16 >>> 24) & 255] << 24) | (iArr6[(i17 >>> 16) & 255] << 16)) | (iArr6[(i14 >>> 8) & 255] << 8)) | iArr6[(i15 >>> 0) & 255]) ^ iArr[i29];
                int i32 = ((((iArr6[(i14 >>> 16) & 255] << 16) | (iArr6[(i17 >>> 24) & 255] << 24)) | (iArr6[(i15 >>> 8) & 255] << 8)) | iArr6[(i16 >>> 0) & 255]) ^ iArr[i29 + 1];
                iArrLIZIZ[first] = i28;
                iArrLIZIZ[i7] = i30;
                iArrLIZIZ[i9] = i31;
                iArrLIZIZ[i11] = i32;
                int i33 = iArrLIZIZ[i7];
                iArrLIZIZ[i7] = i32;
                iArrLIZIZ[i11] = i33;
                iArrLIZIZ[first] = iArrLIZIZ[first] ^ i;
                iArrLIZIZ[i7] = iArrLIZIZ[i7] ^ i2;
                iArrLIZIZ[i9] = iArrLIZIZ[i9] ^ i3;
                iArrLIZIZ[i11] = i4 ^ iArrLIZIZ[i11];
                if (first == last) {
                    break;
                }
                first = i5;
                i = i6;
                i2 = i8;
                i3 = i10;
                i4 = i12;
                c = 0;
                c2 = 1;
            }
        }
        C2318931Fj6 c2318931Fj6 = Padding.Companion;
        int length3 = iArrLIZIZ.length * 4;
        byte[] bArr2 = new byte[length3];
        int i34 = 0;
        for (int i35 : iArrLIZIZ) {
            int i36 = i34 + 1;
            bArr2[i34] = (byte) ((i35 >> 24) & 255);
            int i37 = i36 + 1;
            bArr2[i36] = (byte) ((i35 >> 16) & 255);
            int i38 = i37 + 1;
            bArr2[i37] = (byte) ((i35 >> 8) & 255);
            i34 = i38 + 1;
            bArr2[i38] = (byte) ((i35 >> 0) & 255);
        }
        c2318931Fj6.getClass();
        int i39 = C2318941Fj7.LIZ[padding.ordinal()];
        if (i39 != 1) {
            if (i39 != 2 && i39 != 3 && i39 != 4) {
                if (i39 == 5) {
                    int i40 = length3 - 1;
                    int i41 = 0;
                    if (i40 >= 0) {
                        while (true) {
                            int i42 = i40 - 1;
                            if (bArr2[i40] != 0) {
                                break;
                            }
                            i41++;
                            if (i42 < 0) {
                                break;
                            }
                            i40 = i42;
                        }
                    }
                    int i43 = length3 - i41;
                    byte[] bArr3 = new byte[i43];
                    C2318351FiA.LIZ(0, bArr2, 0, bArr3, i43);
                    return bArr3;
                }
                throw new NoWhenBranchMatchedException();
            }
            int i44 = length3 - (bArr2[length3 - 1] & 255);
            byte[] bArr4 = new byte[i44];
            C2318351FiA.LIZ(0, bArr2, 0, bArr4, i44);
            return bArr4;
        }
        return bArr2;
    }
}
