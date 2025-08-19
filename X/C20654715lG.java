package X;

import android.util.SparseBooleanArray;
import androidx.collection.RenamedArrayMap;
import java.util.List;

/* renamed from: X.15lG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20654715lG {
    public static final C20654915lI LJFF = new InterfaceC20655015lJ() { // from class: X.15lI
        @Override // X.InterfaceC20655015lJ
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
    public final List<C2331971G9w> LIZ;
    public final List<C20654815lH> LIZIZ;
    public final C2331971G9w LJ;
    public final SparseBooleanArray LIZLLL = new SparseBooleanArray();
    public final RenamedArrayMap LIZJ = new RenamedArrayMap();

    public C20654715lG(List<C2331971G9w> list, List<C20654815lH> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
        int size = list.size();
        int i = Integer.MIN_VALUE;
        C2331971G9w c2331971G9w = null;
        for (int i2 = 0; i2 < size; i2++) {
            C2331971G9w c2331971G9w2 = this.LIZ.get(i2);
            int i3 = c2331971G9w2.LJ;
            if (i3 > i) {
                c2331971G9w = c2331971G9w2;
                i = i3;
            }
        }
        this.LJ = c2331971G9w;
    }
}
