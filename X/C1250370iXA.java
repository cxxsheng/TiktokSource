package X;

/* renamed from: X.0iXA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250370iXA {
    public static final char[] LJ = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
    public static final char[] LJFF = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};
    public static final C1250370iXA LJI = new C1250370iXA();
    public final boolean LIZJ = false;
    public final byte[] LIZ = null;
    public final int LIZIZ = -1;
    public final boolean LIZLLL = true;

    public final int LIZIZ(int i) {
        int i2;
        int i3;
        if (this.LIZLLL) {
            i3 = ((i + 2) / 3) * 4;
        } else {
            int i4 = i % 3;
            int i5 = (i / 3) * 4;
            if (i4 == 0) {
                i2 = 0;
            } else {
                i2 = i4 + 1;
            }
            i3 = i5 + i2;
        }
        int i6 = this.LIZIZ;
        if (i6 > 0) {
            return i3 + (((i3 - 1) / i6) * this.LIZ.length);
        }
        return i3;
    }

    public final int LIZ(byte[] bArr, int i, int i2, byte[] bArr2) {
        char[] cArr;
        int i3;
        if (this.LIZJ) {
            cArr = LJFF;
        } else {
            cArr = LJ;
        }
        int i4 = ((i2 - i) / 3) * 3;
        int i5 = i + i4;
        int i6 = this.LIZIZ;
        if (i6 > 0 && i4 > (i3 = (i6 / 4) * 3)) {
            i4 = i3;
        }
        int i7 = 0;
        while (i < i5) {
            int iMin = Math.min(i + i4, i5);
            int i8 = i;
            int i9 = i7;
            while (i8 < iMin) {
                int i10 = i8 + 1;
                int i11 = i10 + 1;
                int i12 = ((bArr[i8] & 255) << 16) | ((bArr[i10] & 255) << 8);
                i8 = i11 + 1;
                int i13 = i12 | (bArr[i11] & 255);
                int i14 = i9 + 1;
                bArr2[i9] = (byte) cArr[(i13 >>> 18) & 63];
                int i15 = i14 + 1;
                bArr2[i14] = (byte) cArr[(i13 >>> 12) & 63];
                int i16 = i15 + 1;
                bArr2[i15] = (byte) cArr[(i13 >>> 6) & 63];
                i9 = i16 + 1;
                bArr2[i16] = (byte) cArr[i13 & 63];
            }
            int i17 = ((iMin - i) / 3) * 4;
            i7 += i17;
            if (i17 == this.LIZIZ && iMin < i2) {
                byte[] bArr3 = this.LIZ;
                int length = bArr3.length;
                int i18 = 0;
                while (i18 < length) {
                    bArr2[i7] = bArr3[i18];
                    i18++;
                    i7++;
                }
            }
            i = iMin;
        }
        if (i < i2) {
            int i19 = i + 1;
            int i20 = bArr[i] & 255;
            int i21 = i7 + 1;
            bArr2[i7] = (byte) cArr[i20 >> 2];
            if (i19 == i2) {
                int i22 = i21 + 1;
                bArr2[i21] = (byte) cArr[(i20 << 4) & 63];
                if (this.LIZLLL) {
                    int i23 = i22 + 1;
                    bArr2[i22] = 61;
                    int i24 = i23 + 1;
                    bArr2[i23] = 61;
                    return i24;
                }
                return i22;
            }
            int i25 = bArr[i19] & 255;
            int i26 = i21 + 1;
            bArr2[i21] = (byte) cArr[((i20 << 4) & 63) | (i25 >> 4)];
            int i27 = i26 + 1;
            bArr2[i26] = (byte) cArr[(i25 << 2) & 63];
            if (!this.LIZLLL) {
                return i27;
            }
            int i28 = i27 + 1;
            bArr2[i27] = 61;
            return i28;
        }
        return i7;
    }
}
