package X;

import java.util.List;

/* renamed from: X.0F1I, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0F1I {
    public final C0F2K LIZ;
    public final C0F2Y LIZIZ;
    public final int LIZJ;

    public abstract C0F13 LIZ(int i, int i2, int i3, Object obj, Object obj2, List list);

    public C0F1I(C0F2K c0f2k, C0F2Y c0f2y, int i) {
        this.LIZ = c0f2k;
        this.LIZIZ = c0f2y;
        this.LIZJ = i;
    }

    public final C0F13 LIZIZ(int i, int i2, long j) {
        int iLJIIIIZZ;
        Object key = this.LIZ.getKey(i);
        Object objLIZJ = this.LIZ.LIZJ(i);
        List<C0FCX> listLJIIL = this.LIZIZ.LJIIL(i, j);
        if (C0F43.LJFF(j)) {
            iLJIIIIZZ = C0F43.LJIIIZ(j);
        } else if (C0F43.LJ(j)) {
            iLJIIIIZZ = C0F43.LJIIIIZZ(j);
        } else {
            "does not have fixed height".toString();
            throw new IllegalArgumentException("does not have fixed height");
        }
        return LIZ(i, iLJIIIIZZ, i2, key, objLIZJ, listLJIIL);
    }
}
