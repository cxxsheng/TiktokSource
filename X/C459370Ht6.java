package X;

/* renamed from: X.0Ht6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459370Ht6 {
    public int[] LIZ;
    public int[] LIZIZ;

    public final String LIZ(int i) {
        int[] iArr;
        int i2;
        int i3;
        if (i >= 0 && (iArr = this.LIZ) != null && i < iArr.length) {
            int i4 = iArr[i];
            int i5 = this.LIZIZ[i4 / 4];
            if ((i4 % 4) / 2 == 0) {
                i2 = i5 & 65535;
            } else {
                i2 = i5 >>> 16;
            }
            StringBuilder sb = new StringBuilder(i2);
            while (i2 != 0) {
                i4 += 2;
                int i6 = this.LIZIZ[i4 / 4];
                if ((i4 % 4) / 2 == 0) {
                    i3 = i6 & 65535;
                } else {
                    i3 = i6 >>> 16;
                }
                sb.append((char) i3);
                i2--;
            }
            return sb.toString();
        }
        return null;
    }
}
