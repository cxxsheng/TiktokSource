package X;

/* renamed from: X.0wJF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779900wJF {
    public final byte[] LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final int LIZ() {
        return ((this.LIZ.length - this.LIZIZ) * 8) - this.LIZJ;
    }

    public C1779900wJF(byte[] bArr) {
        this.LIZ = bArr;
    }

    public final int LIZIZ(int i) {
        if (i > 0 && i <= 32 && i <= LIZ()) {
            int i2 = this.LIZJ;
            int i3 = 0;
            if (i2 > 0) {
                int i4 = 8 - i2;
                int iMin = Math.min(i, i4);
                int i5 = i4 - iMin;
                byte[] bArr = this.LIZ;
                int i6 = this.LIZIZ;
                int i7 = (((255 >> (8 - iMin)) << i5) & bArr[i6]) >> i5;
                i -= iMin;
                int i8 = this.LIZJ + iMin;
                this.LIZJ = i8;
                if (i8 == 8) {
                    this.LIZJ = 0;
                    this.LIZIZ = i6 + 1;
                }
                i3 = i7;
                if (i <= 0) {
                    return i3;
                }
            }
            while (i >= 8) {
                byte[] bArr2 = this.LIZ;
                int i9 = this.LIZIZ;
                i3 = (bArr2[i9] & 255) | (i3 << 8);
                this.LIZIZ = i9 + 1;
                i -= 8;
            }
            if (i > 0) {
                int i10 = 8 - i;
                int i11 = (i3 << i) | ((((255 >> i10) << i10) & this.LIZ[this.LIZIZ]) >> i10);
                this.LIZJ += i;
                return i11;
            }
            return i3;
        }
        throw new IllegalArgumentException(String.valueOf(i));
    }
}
