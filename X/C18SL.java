package X;

/* renamed from: X.18SL, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18SL {
    public final byte[] LIZ;
    public final int LIZIZ;

    public C18SL(byte[] bArr, int i) {
        boolean z;
        byte b = bArr[i + 10];
        if ((b & 128) != 0) {
            z = true;
        } else {
            z = false;
        }
        int i2 = b & 7;
        this.LIZIZ = 13;
        if (z) {
            this.LIZIZ = (int) (13 + (Math.pow(2.0d, i2 + 1) * 3.0d));
        }
        int i3 = this.LIZIZ;
        byte[] bArr2 = new byte[i3];
        this.LIZ = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i3);
    }
}
