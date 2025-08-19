package com.alibaba.fastjson.util;

import java.util.Arrays;

/* loaded from: classes3.dex */
public class Base64 {
    public static final char[] CA;
    public static final int[] IA;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        CA = charArray;
        int[] iArr = new int[256];
        IA = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i = 0; i < length; i++) {
            IA[CA[i]] = i;
        }
        IA[61] = 0;
    }

    public static byte[] decodeFast(String str) {
        int i;
        int i2;
        int i3;
        int length = str.length();
        int i4 = 0;
        if (length == 0) {
            return new byte[0];
        }
        int i5 = length - 1;
        int i6 = 0;
        while (i6 < i5 && IA[str.charAt(i6) & 255] < 0) {
            i6++;
        }
        while (i5 > 0 && IA[str.charAt(i5) & 255] < 0) {
            i5--;
        }
        if (str.charAt(i5) == '=') {
            if (str.charAt(i5 - 1) == '=') {
                i = 2;
            } else {
                i = 1;
            }
        } else {
            i = 0;
        }
        int i7 = (i5 - i6) + 1;
        if (length > 76) {
            if (str.charAt(76) == '\r') {
                i3 = i7 / 78;
            } else {
                i3 = 0;
            }
            i2 = i3 << 1;
        } else {
            i2 = 0;
        }
        int i8 = (((i7 - i2) * 6) >> 3) - i;
        byte[] bArr = new byte[i8];
        int i9 = (i8 / 3) * 3;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int[] iArr = IA;
            int i12 = i6 + 1;
            int i13 = iArr[str.charAt(i6)] << 18;
            int i14 = i12 + 1;
            int i15 = i13 | (iArr[str.charAt(i12)] << 12);
            int i16 = i14 + 1;
            int i17 = i15 | (iArr[str.charAt(i14)] << 6);
            i6 = i16 + 1;
            int i18 = i17 | iArr[str.charAt(i16)];
            int i19 = i10 + 1;
            bArr[i10] = (byte) (i18 >> 16);
            int i20 = i19 + 1;
            bArr[i19] = (byte) (i18 >> 8);
            i10 = i20 + 1;
            bArr[i20] = (byte) i18;
            if (i2 > 0 && (i11 = i11 + 1) == 19) {
                i6 += 2;
                i11 = 0;
            }
        }
        if (i10 < i8) {
            int i21 = 0;
            while (i6 <= i5 - i) {
                i4 |= IA[str.charAt(i6)] << (18 - (i21 * 6));
                i21++;
                i6++;
            }
            int i22 = 16;
            while (i10 < i8) {
                bArr[i10] = (byte) (i4 >> i22);
                i22 -= 8;
                i10++;
            }
        }
        return bArr;
    }

    public static byte[] decodeFast(char[] cArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i7 = (i + i2) - 1;
        while (i < i7 && IA[cArr[i]] < 0) {
            i++;
        }
        while (i7 > 0 && IA[cArr[i7]] < 0) {
            i7--;
        }
        if (cArr[i7] == '=') {
            if (cArr[i7 - 1] == '=') {
                i3 = 2;
            } else {
                i3 = 1;
            }
        } else {
            i3 = 0;
        }
        int i8 = (i7 - i) + 1;
        if (i2 > 76) {
            if (cArr[76] == '\r') {
                i5 = i8 / 78;
            } else {
                i5 = 0;
            }
            i4 = i5 << 1;
        } else {
            i4 = 0;
        }
        int i9 = (((i8 - i4) * 6) >> 3) - i3;
        byte[] bArr = new byte[i9];
        int i10 = (i9 / 3) * 3;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int[] iArr = IA;
            int i13 = i + 1;
            int i14 = i13 + 1;
            int i15 = (iArr[cArr[i]] << 18) | (iArr[cArr[i13]] << 12);
            int i16 = i14 + 1;
            i = i16 + 1;
            int i17 = i15 | (iArr[cArr[i14]] << 6) | iArr[cArr[i16]];
            int i18 = i11 + 1;
            bArr[i11] = (byte) (i17 >> 16);
            int i19 = i18 + 1;
            bArr[i18] = (byte) (i17 >> 8);
            i11 = i19 + 1;
            bArr[i19] = (byte) i17;
            if (i4 > 0 && (i12 = i12 + 1) == 19) {
                i += 2;
                i12 = 0;
            }
        }
        if (i11 < i9) {
            int i20 = 0;
            while (i <= i7 - i3) {
                i6 |= IA[cArr[i]] << (18 - (i20 * 6));
                i20++;
                i++;
            }
            int i21 = 16;
            while (i11 < i9) {
                bArr[i11] = (byte) (i6 >> i21);
                i21 -= 8;
                i11++;
            }
        }
        return bArr;
    }

    public static byte[] decodeFast(String str, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i7 = (i + i2) - 1;
        while (i < i7 && IA[str.charAt(i)] < 0) {
            i++;
        }
        while (i7 > 0 && IA[str.charAt(i7)] < 0) {
            i7--;
        }
        if (str.charAt(i7) == '=') {
            if (str.charAt(i7 - 1) == '=') {
                i3 = 2;
            } else {
                i3 = 1;
            }
        } else {
            i3 = 0;
        }
        int i8 = (i7 - i) + 1;
        if (i2 > 76) {
            if (str.charAt(76) == '\r') {
                i5 = i8 / 78;
            } else {
                i5 = 0;
            }
            i4 = i5 << 1;
        } else {
            i4 = 0;
        }
        int i9 = (((i8 - i4) * 6) >> 3) - i3;
        byte[] bArr = new byte[i9];
        int i10 = (i9 / 3) * 3;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int[] iArr = IA;
            int i13 = i + 1;
            int i14 = i13 + 1;
            int i15 = (iArr[str.charAt(i)] << 18) | (iArr[str.charAt(i13)] << 12);
            int i16 = i14 + 1;
            i = i16 + 1;
            int i17 = i15 | (iArr[str.charAt(i14)] << 6) | iArr[str.charAt(i16)];
            int i18 = i11 + 1;
            bArr[i11] = (byte) (i17 >> 16);
            int i19 = i18 + 1;
            bArr[i18] = (byte) (i17 >> 8);
            i11 = i19 + 1;
            bArr[i19] = (byte) i17;
            if (i4 > 0 && (i12 = i12 + 1) == 19) {
                i += 2;
                i12 = 0;
            }
        }
        if (i11 < i9) {
            int i20 = 0;
            while (i <= i7 - i3) {
                i6 |= IA[str.charAt(i)] << (18 - (i20 * 6));
                i20++;
                i++;
            }
            int i21 = 16;
            while (i11 < i9) {
                bArr[i11] = (byte) (i6 >> i21);
                i21 -= 8;
                i11++;
            }
        }
        return bArr;
    }
}
