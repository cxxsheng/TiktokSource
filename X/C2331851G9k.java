package X;

import android.util.SparseBooleanArray;
import androidx.collection.RenamedArrayMap;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1G9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331851G9k {
    public static final C2331871G9m LJFF = new InterfaceC2331881G9n() { // from class: X.1G9m
        @Override // X.InterfaceC2331881G9n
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
    public final List<C2331951G9u> LIZ;
    public final List<C2331861G9l> LIZIZ;
    public final C2331951G9u LJ;
    public final SparseBooleanArray LIZLLL = new SparseBooleanArray();
    public final RenamedArrayMap LIZJ = new RenamedArrayMap();

    public C2331851G9k(List<C2331951G9u> list, List<C2331861G9l> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
        int size = ((ArrayList) list).size();
        int i = Integer.MIN_VALUE;
        C2331951G9u c2331951G9u = null;
        for (int i2 = 0; i2 < size; i2++) {
            C2331951G9u c2331951G9u2 = this.LIZ.get(i2);
            int i3 = c2331951G9u2.LJ;
            if (i3 > i) {
                c2331951G9u = c2331951G9u2;
                i = i3;
            }
        }
        this.LJ = c2331951G9u;
    }
}
