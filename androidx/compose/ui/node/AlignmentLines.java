package androidx.compose.ui.node;

import X.C0EX3;
import X.C0EYM;
import X.C0EZS;
import X.C0EZT;
import X.C0FKF;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public abstract class AlignmentLines {
    public final C0FKF LIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public C0FKF LJII;
    public boolean LIZIZ = true;
    public final Map<C0EZT, Integer> LJIIIIZZ = new HashMap();

    public abstract long LIZIZ(NodeCoordinator nodeCoordinator, long j);

    public abstract Map<C0EZT, Integer> LIZJ(NodeCoordinator nodeCoordinator);

    public abstract int LIZLLL(NodeCoordinator nodeCoordinator, C0EZT c0ezt);

    public final boolean LJFF() {
        LJIIIIZZ();
        if (this.LJII != null) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (!this.LIZJ && !this.LJ && !this.LJFF && !this.LJI) {
            return false;
        }
        return true;
    }

    public final void LJI() {
        this.LIZIZ = true;
        C0FKF c0fkfLJJIJIIJI = this.LIZ.LJJIJIIJI();
        if (c0fkfLJJIJIIJI == null) {
            return;
        }
        if (this.LIZJ) {
            c0fkfLJJIJIIJI.LJJIIZ();
        } else if (this.LJ || this.LIZLLL) {
            c0fkfLJJIJIIJI.requestLayout();
        }
        if (this.LJFF) {
            this.LIZ.LJJIIZ();
        }
        if (this.LJI) {
            this.LIZ.requestLayout();
        }
        c0fkfLJJIJIIJI.LIZLLL().LJI();
    }

    public final void LJII() {
        ((HashMap) this.LJIIIIZZ).clear();
        this.LIZ.LJJIJL(new ALambdaS892S0100000_8(this, 71));
        ((HashMap) this.LJIIIIZZ).putAll(LIZJ(this.LIZ.LJJJJI()));
        this.LIZIZ = false;
    }

    public final void LJIIIIZZ() {
        C0FKF c0fkf;
        AlignmentLines alignmentLinesLIZLLL;
        AlignmentLines alignmentLinesLIZLLL2;
        if (LJ()) {
            c0fkf = this.LIZ;
        } else {
            C0FKF c0fkfLJJIJIIJI = this.LIZ.LJJIJIIJI();
            if (c0fkfLJJIJIIJI == null) {
                return;
            }
            c0fkf = c0fkfLJJIJIIJI.LIZLLL().LJII;
            if (c0fkf == null || !c0fkf.LIZLLL().LJ()) {
                C0FKF c0fkf2 = this.LJII;
                if (c0fkf2 == null || c0fkf2.LIZLLL().LJ()) {
                    return;
                }
                C0FKF c0fkfLJJIJIIJI2 = c0fkf2.LJJIJIIJI();
                if (c0fkfLJJIJIIJI2 != null && (alignmentLinesLIZLLL2 = c0fkfLJJIJIIJI2.LIZLLL()) != null) {
                    alignmentLinesLIZLLL2.LJIIIIZZ();
                }
                C0FKF c0fkfLJJIJIIJI3 = c0fkf2.LJJIJIIJI();
                if (c0fkfLJJIJIIJI3 != null && (alignmentLinesLIZLLL = c0fkfLJJIJIIJI3.LIZLLL()) != null) {
                    c0fkf = alignmentLinesLIZLLL.LJII;
                } else {
                    c0fkf = null;
                }
            }
        }
        this.LJII = c0fkf;
    }

    public AlignmentLines(C0FKF c0fkf) {
        this.LIZ = c0fkf;
    }

    public final void LIZ(C0EZT c0ezt, int i, NodeCoordinator nodeCoordinator) {
        int iRoundToInt;
        float f = i;
        long jLIZ = C0EX3.LIZ(f, f);
        while (true) {
            jLIZ = LIZIZ(nodeCoordinator, jLIZ);
            nodeCoordinator = nodeCoordinator.k;
            Intrinsics.checkNotNull(nodeCoordinator);
            if (Intrinsics.areEqual(nodeCoordinator, this.LIZ.LJJJJI())) {
                break;
            } else if (LIZJ(nodeCoordinator).containsKey(c0ezt)) {
                float fLIZLLL = LIZLLL(nodeCoordinator, c0ezt);
                jLIZ = C0EX3.LIZ(fLIZLLL, fLIZLLL);
            }
        }
        if (c0ezt instanceof C0EZS) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(C0EYM.LJ(jLIZ));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(C0EYM.LIZLLL(jLIZ));
        }
        HashMap map = (HashMap) this.LJIIIIZZ;
        if (map.containsKey(c0ezt)) {
            iRoundToInt = c0ezt.LIZ.invoke(Integer.valueOf(((Number) MapsKt__MapsKt.getValue(this.LJIIIIZZ, c0ezt)).intValue()), Integer.valueOf(iRoundToInt)).intValue();
        }
        map.put(c0ezt, Integer.valueOf(iRoundToInt));
    }
}
