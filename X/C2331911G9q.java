package X;

import android.util.SparseBooleanArray;
import androidx.collection.RenamedArrayMap;
import java.util.List;

/* renamed from: X.1G9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331911G9q {
    public static final C2331931G9s LJFF = new InterfaceC2331941G9t() { // from class: X.1G9s
        @Override // X.InterfaceC2331941G9t
        public final boolean LIZ(float[] fArr) {
            float f = fArr[2];
            if (f < 0.95f && f > 0.05f) {
                float f2 = fArr[0];
                if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    return true;
                }
            }
            return false;
        }
    };
    public final List<C2331961G9v> LIZ;
    public final List<C2331921G9r> LIZIZ;
    public final C2331961G9v LJ;
    public final SparseBooleanArray LIZLLL = new SparseBooleanArray();
    public final RenamedArrayMap LIZJ = new RenamedArrayMap();

    public C2331911G9q(List<C2331961G9v> list, List<C2331921G9r> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
        int size = list.size();
        int i = Integer.MIN_VALUE;
        C2331961G9v c2331961G9v = null;
        for (int i2 = 0; i2 < size; i2++) {
            C2331961G9v c2331961G9v2 = this.LIZ.get(i2);
            int i3 = c2331961G9v2.LJ;
            if (i3 > i) {
                c2331961G9v = c2331961G9v2;
                i = i3;
            }
        }
        this.LJ = c2331961G9v;
    }
}
