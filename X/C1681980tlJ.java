package X;

import android.util.SparseIntArray;
import android.view.View;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681980tlJ {
    public static final Set<Integer> LIZLLL;
    public final View LIZ;
    public final TreeSet<Integer> LIZIZ;
    public final SparseIntArray LIZJ;

    public /* synthetic */ C1681980tlJ() {
        throw null;
    }

    static {
        new Object() { // from class: X.0tlK
        };
        LIZLLL = SetsKt__SetsKt.setOf((Object[]) new Integer[]{0, 4, 8, -1});
    }

    public C1681980tlJ(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
        TreeSet<Integer> treeSet = new TreeSet<>();
        this.LIZIZ = treeSet;
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.LIZJ = sparseIntArray;
        i = LIZLLL.contains(Integer.valueOf(i)) ? i : 0;
        treeSet.add(Integer.MIN_VALUE);
        sparseIntArray.put(Integer.MIN_VALUE, i);
    }

    public final boolean LIZ(int i, int i2, Function1<? super Integer, Unit> setter) {
        Intrinsics.checkNotNullParameter(setter, "setter");
        return LIZIZ(i, i2, false, setter);
    }

    public final boolean LIZIZ(int i, int i2, boolean z, Function1<? super Integer, Unit> setter) {
        Integer numLast;
        Integer numLast2;
        Intrinsics.checkNotNullParameter(setter, "setter");
        if (!LIZLLL.contains(Integer.valueOf(i))) {
            return false;
        }
        if (z) {
            while (!this.LIZIZ.isEmpty()) {
                Integer numLast3 = this.LIZIZ.last();
                if (numLast3 != null) {
                    int iIntValue = numLast3.intValue();
                    if (iIntValue >= i2 || iIntValue == Integer.MIN_VALUE) {
                        break;
                    }
                    this.LIZIZ.remove(Integer.valueOf(iIntValue));
                    this.LIZJ.delete(iIntValue);
                }
            }
        }
        if (this.LIZIZ.isEmpty()) {
            numLast = Integer.MIN_VALUE;
        } else {
            numLast = this.LIZIZ.last();
        }
        if (i == -1) {
            if (i2 == Integer.MIN_VALUE) {
                return false;
            }
            this.LIZIZ.remove(Integer.valueOf(i2));
            this.LIZJ.delete(i2);
            if (!this.LIZIZ.isEmpty() && numLast != null && numLast.intValue() == i2 && (numLast2 = this.LIZIZ.last()) != null) {
                setter.invoke(Integer.valueOf(this.LIZJ.get(numLast2.intValue())));
            }
            return true;
        }
        this.LIZIZ.add(Integer.valueOf(i2));
        this.LIZJ.put(i2, i);
        if (i2 < numLast.intValue()) {
            return false;
        }
        setter.invoke(Integer.valueOf(i));
        return true;
    }
}
