package X;

/* renamed from: X.19sY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21719119sY {
    public int[] LIZ = new int[32];
    public int LIZIZ;
    public int LIZJ;

    public final void LIZ() {
        int[] iArr = this.LIZ;
        int length = iArr.length;
        int i = this.LIZIZ;
        int i2 = length - i;
        if (i2 <= 2) {
            int[] iArr2 = new int[(iArr.length + i2) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.LIZ = iArr2;
        }
        int i3 = this.LIZIZ;
        int[] iArr3 = this.LIZ;
        iArr3[i3] = 0;
        iArr3[i3 + 1] = 0;
        this.LIZIZ = i3 + 2;
        this.LIZJ++;
    }
}
