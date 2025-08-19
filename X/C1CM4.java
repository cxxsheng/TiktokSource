package X;

import android.content.res.TypedArray;

/* renamed from: X.1CM4, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CM4 {
    public final TypedArray LIZ;
    public int[][] LIZIZ = new int[0][];
    public int[] LIZJ = new int[0];
    public int LIZLLL;

    public C1CM4(TypedArray typedArray) {
        this.LIZ = typedArray;
    }

    public final void LIZ(TypedArray typedArray, int i, int i2) {
        int[][] iArr = this.LIZIZ;
        int i3 = this.LIZLLL;
        iArr[i3] = new int[]{i2};
        this.LIZJ[i3] = typedArray.getColor(i, 0);
        this.LIZLLL++;
    }
}
