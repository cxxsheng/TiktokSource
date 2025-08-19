package X;

import com.google.zxing.ResultPoint;

/* renamed from: X.0wIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779610wIm {
    public final int LIZ;
    public final int[] LIZIZ;
    public final ResultPoint[] LIZJ;

    public final int hashCode() {
        return this.LIZ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1779610wIm) || this.LIZ != ((C1779610wIm) obj).LIZ) {
            return false;
        }
        return true;
    }

    public C1779610wIm(int i, int i2, int i3, int i4, int[] iArr) {
        this.LIZ = i;
        this.LIZIZ = iArr;
        float f = i4;
        this.LIZJ = new ResultPoint[]{new ResultPoint(i2, f), new ResultPoint(i3, f)};
    }
}
