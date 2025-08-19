package X;

import androidx.collection.RenamedLongSparseArray;
import java.util.List;

/* renamed from: X.0Edt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373500Edt {
    public final RenamedLongSparseArray<C373240EdT> LIZ;
    public final C373540Edx LIZIZ;

    public final boolean LIZ(long j) {
        C373250EdU c373250EdU;
        List<C373250EdU> list = this.LIZIZ.LIZ;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i < size) {
                c373250EdU = list.get(i);
                if (C371100Ea1.LIZ(c373250EdU.LIZ, j)) {
                    break;
                }
                i++;
            } else {
                c373250EdU = null;
                break;
            }
        }
        C373250EdU c373250EdU2 = c373250EdU;
        if (c373250EdU2 == null) {
            return false;
        }
        return c373250EdU2.LJII;
    }

    public C373500Edt(RenamedLongSparseArray<C373240EdT> renamedLongSparseArray, C373540Edx c373540Edx) {
        this.LIZ = renamedLongSparseArray;
        this.LIZIZ = c373540Edx;
    }
}
