package X;

/* renamed from: X.0UV2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UV2 {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(int i, int i2, byte[] bArr) {
        if (i < 0) {
            i += bArr.length;
        }
        int length = i + i2;
        if (length > bArr.length || i2 < 0) {
            length = bArr.length;
        }
        long j = 0;
        for (int i3 = 0; i3 < length - i; i3++) {
            j |= (bArr[i + i3] & 255) << (i3 * 8);
        }
        return j;
    }
}
