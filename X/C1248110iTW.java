package X;

/* renamed from: X.0iTW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248110iTW {
    public static long LIZ(byte[] bArr) {
        int length = bArr.length;
        long jRotateLeft = 104729;
        int i = length >> 3;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 << 3;
            jRotateLeft = (Long.rotateLeft(jRotateLeft ^ (Long.rotateLeft(((((((((bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8)) | ((bArr[i3 + 2] & 255) << 16)) | ((bArr[i3 + 3] & 255) << 24)) | ((bArr[i3 + 4] & 255) << 32)) | ((bArr[i3 + 5] & 255) << 40)) | ((bArr[i3 + 6] & 255) << 48)) | ((bArr[i3 + 7] & 255) << 56)) * (-8663945395140668459L), 31) * 5545529020109919103L), 27) * 5) + 1390208809;
        }
        int i4 = i << 3;
        long j = 0;
        switch (length - i4) {
            case 7:
                j = 0 ^ ((bArr[i4 + 6] & 255) << 48);
            case 6:
                j ^= (bArr[i4 + 5] & 255) << 40;
            case 5:
                j ^= (bArr[i4 + 4] & 255) << 32;
            case 4:
                j ^= (bArr[i4 + 3] & 255) << 24;
            case 3:
                j ^= (bArr[i4 + 2] & 255) << 16;
            case 2:
                j ^= (bArr[i4 + 1] & 255) << 8;
            case 1:
                jRotateLeft ^= Long.rotateLeft(((bArr[i4] & 255) ^ j) * (-8663945395140668459L), 31) * 5545529020109919103L;
                break;
        }
        long j2 = length ^ jRotateLeft;
        long j3 = (j2 ^ (j2 >>> 33)) * (-49064778989728563L);
        long j4 = (j3 ^ (j3 >>> 33)) * (-4265267296055464877L);
        return j4 ^ (j4 >>> 33);
    }
}
