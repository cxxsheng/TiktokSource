package X;

/* renamed from: X.0iq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262080iq3 {
    public final C1262120iq7 LIZ = new C1262120iq7();

    public static void LIZ(char[] cArr, int i, byte[] bArr) {
        int i2 = 0;
        if (i > cArr.length) {
            int length = i - cArr.length;
            while (i2 < cArr.length) {
                cArr[i2] = (char) (bArr[i2 + length] & 255);
                i2++;
            }
            return;
        }
        while (i2 < i) {
            cArr[i2] = (char) (bArr[i2] & 255);
            i2++;
        }
    }
}
