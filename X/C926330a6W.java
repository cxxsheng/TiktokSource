package X;

/* renamed from: X.0a6W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926330a6W {
    public static final Object[] LIZ = new Object[0];

    public static int LIZ(long[] jArr, int i, long j) {
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else if (j2 > j) {
                i2 = i4 - 1;
            } else {
                return i4;
            }
        }
        return ~i3;
    }
}
