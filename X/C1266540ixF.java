package X;

/* renamed from: X.0ixF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1266540ixF extends AbstractC1266260iwn<byte[]> {
    @Override // X.AbstractC1266260iwn
    public final int LIZJ(byte[] bArr) {
        return bArr.length;
    }

    @Override // X.AbstractC1266260iwn
    public final void LIZIZ(char[] cArr, int i, int i2, int i3, Object obj) {
        byte[] bArr = (byte[]) obj;
        for (int i4 = 0; i4 < i3; i4++) {
            cArr[i2 + i4] = (char) bArr[i + i4];
        }
    }
}
