package X;

/* renamed from: X.18SN, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18SN {
    public final int LIZ;

    public C18SN(byte[] bArr, int i) {
        this.LIZ = 15;
        int i2 = bArr[i + 15] & 255;
        this.LIZ = 16;
        while (i2 != 0) {
            int i3 = this.LIZ + i2;
            this.LIZ = i3;
            i2 = bArr[i + i3] & 255;
            this.LIZ = i3 + 1;
        }
        int i4 = this.LIZ;
        System.arraycopy(bArr, i, new byte[i4], 0, i4);
    }
}
