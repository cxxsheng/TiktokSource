package com.alipay.sdk.m.n;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;

/* loaded from: classes14.dex */
public final class a {
    public static final byte[] i = new byte[128];
    public static final char[] j = new char[64];

    public static boolean b(char c) {
        return c == '=';
    }

    public static boolean c(char c) {
        return c == ' ' || c == '\r' || c == '\n' || c == '\t';
    }

    static {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        do {
            i[i5] = -1;
            i5++;
        } while (i5 < 128);
        int i6 = 90;
        do {
            i[i6] = (byte) (i6 - 65);
            i6--;
        } while (i6 >= 65);
        int i7 = 122;
        do {
            i[i7] = (byte) ((i7 - 97) + 26);
            i7--;
            i2 = 26;
        } while (i7 >= 97);
        int i8 = 57;
        do {
            i[i8] = (byte) ((i8 - 48) + 52);
            i8--;
            i3 = 52;
        } while (i8 >= 48);
        byte[] bArr = i;
        bArr[43] = 62;
        bArr[47] = 63;
        int i9 = 0;
        do {
            j[i9] = (char) (i9 + 65);
            i9++;
        } while (i9 <= 25);
        int i10 = 0;
        do {
            j[i2] = (char) (i10 + 97);
            i2++;
            i10++;
        } while (i2 <= 51);
        do {
            j[i3] = (char) (i4 + 48);
            i3++;
            i4++;
        } while (i3 <= 61);
        char[] cArr = j;
        cArr[62] = '+';
        cArr[63] = '/';
    }

    public static boolean a(char c) {
        if (c < 128 && i[c] != -1) {
            return true;
        }
        return false;
    }

    public static int a(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (!c(cArr[i3])) {
                cArr[i2] = cArr[i3];
                i2++;
            }
        }
        return i2;
    }

    public static String a(byte[] bArr) {
        int i2;
        int i3;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length * 8;
        if (length == 0) {
            return "";
        }
        int i4 = length % 24;
        int i5 = length / 24;
        if (i4 != 0) {
            i2 = i5 + 1;
        } else {
            i2 = i5;
        }
        char[] cArr = new char[i2 * 4];
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = i6 + 1;
            byte b = bArr[i6];
            int i10 = i9 + 1;
            byte b2 = bArr[i9];
            i6 = i10 + 1;
            byte b3 = bArr[i10];
            byte b4 = (byte) (b2 & 15);
            byte b5 = (byte) (b & 3);
            int i11 = b >> 2;
            if ((b & Byte.MIN_VALUE) != 0) {
                i11 ^= 192;
            }
            byte b6 = (byte) i11;
            int i12 = b2 >> 4;
            if ((b2 & Byte.MIN_VALUE) != 0) {
                i12 ^= ReportExperiment.MASK_REPORT;
            }
            byte b7 = (byte) i12;
            if ((b3 & Byte.MIN_VALUE) == 0) {
                i3 = b3 >> 6;
            } else {
                i3 = (b3 >> 6) ^ 252;
            }
            int i13 = i7 + 1;
            char[] cArr2 = j;
            cArr[i7] = cArr2[b6];
            int i14 = i13 + 1;
            cArr[i13] = cArr2[(b5 << 4) | b7];
            int i15 = i14 + 1;
            cArr[i14] = cArr2[(b4 << 2) | ((byte) i3)];
            i7 = i15 + 1;
            cArr[i15] = cArr2[b3 & 63];
        }
        if (i4 == 8) {
            byte b8 = bArr[i6];
            byte b9 = (byte) (b8 & 3);
            int i16 = b8 >> 2;
            if ((b8 & Byte.MIN_VALUE) != 0) {
                i16 ^= 192;
            }
            int i17 = i7 + 1;
            char[] cArr3 = j;
            cArr[i7] = cArr3[(byte) i16];
            int i18 = i17 + 1;
            cArr[i17] = cArr3[b9 << 4];
            cArr[i18] = '=';
            cArr[i18 + 1] = '=';
        } else if (i4 == 16) {
            byte b10 = bArr[i6];
            byte b11 = bArr[i6 + 1];
            byte b12 = (byte) (b11 & 15);
            byte b13 = (byte) (b10 & 3);
            int i19 = b10 >> 2;
            if ((b10 & Byte.MIN_VALUE) != 0) {
                i19 ^= 192;
            }
            byte b14 = (byte) i19;
            int i20 = b11 >> 4;
            if ((b11 & Byte.MIN_VALUE) != 0) {
                i20 ^= ReportExperiment.MASK_REPORT;
            }
            int i21 = i7 + 1;
            char[] cArr4 = j;
            cArr[i7] = cArr4[b14];
            int i22 = i21 + 1;
            cArr[i21] = cArr4[((byte) i20) | (b13 << 4)];
            cArr[i22] = cArr4[b12 << 2];
            cArr[i22 + 1] = '=';
        }
        return new String(cArr);
    }

    public static byte[] a(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int iA = a(charArray);
        if (iA % 4 != 0) {
            return null;
        }
        int i2 = iA / 4;
        if (i2 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i2 * 3];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i2 - 1) {
            int i6 = i4 + 1;
            char c = charArray[i4];
            if (a(c)) {
                int i7 = i6 + 1;
                char c2 = charArray[i6];
                if (a(c2)) {
                    int i8 = i7 + 1;
                    char c3 = charArray[i7];
                    if (a(c3)) {
                        i4 = i8 + 1;
                        char c4 = charArray[i8];
                        if (a(c4)) {
                            byte[] bArr2 = i;
                            byte b = bArr2[c];
                            byte b2 = bArr2[c2];
                            byte b3 = bArr2[c3];
                            byte b4 = bArr2[c4];
                            int i9 = i5 + 1;
                            bArr[i5] = (byte) ((b << 2) | (b2 >> 4));
                            int i10 = i9 + 1;
                            bArr[i9] = (byte) (((b2 & 15) << 4) | ((b3 >> 2) & 15));
                            i5 = i10 + 1;
                            bArr[i10] = (byte) ((b3 << 6) | b4);
                            i3++;
                        }
                    }
                }
            }
            return null;
        }
        int i11 = i4 + 1;
        char c5 = charArray[i4];
        if (!a(c5)) {
            return null;
        }
        int i12 = i11 + 1;
        char c6 = charArray[i11];
        if (!a(c6)) {
            return null;
        }
        byte[] bArr3 = i;
        byte b5 = bArr3[c5];
        byte b6 = bArr3[c6];
        int i13 = i12 + 1;
        char c7 = charArray[i12];
        char c8 = charArray[i13];
        if (a(c7) && a(c8)) {
            byte b7 = bArr3[c7];
            byte b8 = bArr3[c8];
            int i14 = i5 + 1;
            bArr[i5] = (byte) ((b5 << 2) | (b6 >> 4));
            bArr[i14] = (byte) (((b6 & 15) << 4) | ((b7 >> 2) & 15));
            bArr[i14 + 1] = (byte) (b8 | (b7 << 6));
            return bArr;
        }
        if (b(c7) && b(c8)) {
            if ((b6 & 15) != 0) {
                return null;
            }
            int i15 = i3 * 3;
            byte[] bArr4 = new byte[i15 + 1];
            System.arraycopy(bArr, 0, bArr4, 0, i15);
            bArr4[i5] = (byte) ((b5 << 2) | (b6 >> 4));
            return bArr4;
        }
        if (b(c7) || !b(c8)) {
            return null;
        }
        byte b9 = bArr3[c7];
        if ((b9 & 3) != 0) {
            return null;
        }
        int i16 = i3 * 3;
        byte[] bArr5 = new byte[i16 + 2];
        System.arraycopy(bArr, 0, bArr5, 0, i16);
        bArr5[i5] = (byte) ((b5 << 2) | (b6 >> 4));
        bArr5[i5 + 1] = (byte) (((b9 >> 2) & 15) | ((b6 & 15) << 4));
        return bArr5;
    }
}
