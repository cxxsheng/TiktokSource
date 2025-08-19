package X;

/* renamed from: X.18SM, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18SM {
    public final byte[] LIZ;
    public final int LIZIZ;

    public C18SM(byte[] bArr, int i) {
        boolean z;
        byte b = bArr[i + 9];
        if ((b & 128) != 0) {
            z = true;
        } else {
            z = false;
        }
        int i2 = b & 7;
        this.LIZIZ = 10;
        if (z) {
            this.LIZIZ = (int) (10 + (Math.pow(2.0d, i2 + 1) * 3.0d));
        }
        int i3 = this.LIZIZ + 1;
        this.LIZIZ = i3;
        int i4 = bArr[i + i3] & 255;
        this.LIZIZ = i3 + 1;
        while (i4 != 0) {
            int i5 = this.LIZIZ + i4;
            this.LIZIZ = i5;
            i4 = bArr[i + i5] & 255;
            this.LIZIZ = i5 + 1;
        }
        int i6 = this.LIZIZ;
        byte[] bArr2 = new byte[i6];
        this.LIZ = bArr2;
        System.arraycopy(bArr, i, bArr2, 0, i6);
    }
}
