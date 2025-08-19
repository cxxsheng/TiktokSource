package X;

import androidx.collection.RenamedLongSparseArray;
import java.util.List;

/* renamed from: X.0Eds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373490Eds {
    public final RenamedLongSparseArray<C373530Edw> LIZ = new RenamedLongSparseArray<>(10);

    public final C373500Edt LIZ(C373540Edx c373540Edx, InterfaceC373550Edy interfaceC373550Edy) {
        long j;
        boolean z;
        long jLJIIIZ;
        RenamedLongSparseArray renamedLongSparseArray = new RenamedLongSparseArray(c373540Edx.LIZ.size());
        List<C373250EdU> list = c373540Edx.LIZ;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C373250EdU c373250EdU = list.get(i);
            C373530Edw c373530Edw = this.LIZ.get(c373250EdU.LIZ);
            if (c373530Edw == null) {
                j = c373250EdU.LIZIZ;
                jLJIIIZ = c373250EdU.LIZLLL;
                z = false;
            } else {
                j = c373530Edw.LIZ;
                z = c373530Edw.LIZJ;
                jLJIIIZ = interfaceC373550Edy.LJIIIZ(c373530Edw.LIZIZ);
            }
            long j2 = c373250EdU.LIZ;
            renamedLongSparseArray.put(j2, new C373240EdT(j2, c373250EdU.LIZIZ, c373250EdU.LIZLLL, c373250EdU.LJ, c373250EdU.LJFF, j, jLJIIIZ, z, c373250EdU.LJI, c373250EdU.LJIIIIZZ, c373250EdU.LJIIIZ, c373250EdU.LJIIJ));
            boolean z2 = c373250EdU.LJ;
            if (z2) {
                this.LIZ.put(c373250EdU.LIZ, new C373530Edw(c373250EdU.LIZIZ, c373250EdU.LIZJ, z2));
            } else {
                this.LIZ.remove(c373250EdU.LIZ);
            }
        }
        return new C373500Edt(renamedLongSparseArray, c373540Edx);
    }
}
