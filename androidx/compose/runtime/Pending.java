package androidx.compose.runtime;

import X.C2236411CYi;
import X.C2236421CYj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class Pending {
    public final List<C2236411CYi> LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public final List<C2236411CYi> LIZLLL;
    public final HashMap<Integer, C2236421CYj> LJ;
    public final Lazy LJFF;

    public final int LIZ(C2236411CYi c2236411CYi) {
        C2236421CYj c2236421CYj = this.LJ.get(Integer.valueOf(c2236411CYi.LIZJ));
        if (c2236421CYj != null) {
            return c2236421CYj.LIZIZ;
        }
        return -1;
    }

    public Pending(List<C2236411CYi> list, int i) {
        this.LIZ = list;
        this.LIZIZ = i;
        if (i >= 0) {
            this.LIZLLL = new ArrayList();
            HashMap<Integer, C2236421CYj> map = new HashMap<>();
            int size = ((ArrayList) list).size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C2236411CYi c2236411CYi = this.LIZ.get(i3);
                map.put(Integer.valueOf(c2236411CYi.LIZJ), new C2236421CYj(i3, i2, c2236411CYi.LIZLLL));
                i2 += c2236411CYi.LIZLLL;
            }
            this.LJ = map;
            this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 0));
            return;
        }
        "Invalid start index".toString();
        throw new IllegalArgumentException("Invalid start index");
    }

    public final boolean LIZIZ(int i, int i2) {
        int i3;
        C2236421CYj c2236421CYj = this.LJ.get(Integer.valueOf(i));
        if (c2236421CYj != null) {
            int i4 = c2236421CYj.LIZIZ;
            int i5 = i2 - c2236421CYj.LIZJ;
            c2236421CYj.LIZJ = i2;
            if (i5 != 0) {
                for (C2236421CYj c2236421CYj2 : this.LJ.values()) {
                    if (c2236421CYj2.LIZIZ >= i4 && !Intrinsics.areEqual(c2236421CYj2, c2236421CYj) && (i3 = c2236421CYj2.LIZIZ + i5) >= 0) {
                        c2236421CYj2.LIZIZ = i3;
                    }
                }
                return true;
            }
            return true;
        }
        return false;
    }
}
