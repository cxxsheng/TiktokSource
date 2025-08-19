package X;

/* renamed from: X.1GJ5, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GJ5 {
    public static long LIZ(int i, int i2, byte[] bArr) {
        long j = 1;
        long j2 = 0;
        for (int i3 = i; i3 < i + i2; i3++) {
            j = (j + bArr[i3]) % 65521;
            j2 = (j2 + j) % 65521;
        }
        return (j2 << 16) + j;
    }
}
