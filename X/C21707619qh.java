package X;

/* renamed from: X.19qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21707619qh {
    public static int LIZ(int i, String str) {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        int i2 = i ^ length;
        int i3 = length / 4;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * 4;
            int i6 = ((bytes[i5] & 255) + ((bytes[i5 + 1] & 255) << 8) + ((bytes[i5 + 2] & 255) << 16) + ((bytes[i5 + 3] & 255) << 24)) * 1540483477;
            i2 = (i2 * 1540483477) ^ (((i6 >>> 24) ^ i6) * 1540483477);
        }
        int i7 = length % 4;
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3) {
                    i2 ^= (bytes[(length & (-4)) + 2] & 255) << 16;
                }
            }
            i2 ^= (bytes[(length & (-4)) + 1] & 255) << 8;
            i2 = (i2 ^ (bytes[length & (-4)] & 255)) * 1540483477;
        } else {
            i2 = (i2 ^ (bytes[length & (-4)] & 255)) * 1540483477;
        }
        int i8 = (i2 ^ (i2 >>> 13)) * 1540483477;
        return i8 ^ (i8 >>> 15);
    }
}
