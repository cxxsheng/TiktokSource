package X;

import android.graphics.RectF;

/* renamed from: X.0PpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660950PpS {
    public int LIZ = 90;
    public int LIZIZ = 58;
    public float LIZJ;
    public float LIZLLL;
    public RectF LJ;

    public final int LIZ(int i) {
        if (i >= this.LIZ) {
            return 15;
        }
        int i2 = this.LIZIZ;
        if (i == i2 || i < i2) {
            float f = 15;
            float f2 = this.LIZLLL;
            return (int) (f + f2);
        }
        return (int) ((this.LIZJ * (r3 - i)) + 15);
    }
}
