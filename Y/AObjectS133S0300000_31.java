package Y;

import X.C1673740tY1;
import X.C1673830tYA;
import X.C929260aBF;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class AObjectS133S0300000_31 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS133S0300000_31 aObjectS133S0300000_31, Object obj) {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<C929260aBF> c1673830tYA3;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            C1673740tY1 c1673740tY1 = (C1673740tY1) aObjectS133S0300000_31.l0;
            if (c1673740tY1 != null && (c1673830tYA3 = c1673740tY1.g) != null) {
                c1673830tYA3.removeObserver((Observer) aObjectS133S0300000_31.l1);
            }
            C1673740tY1 c1673740tY12 = (C1673740tY1) aObjectS133S0300000_31.l0;
            if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.h) != null) {
                c1673830tYA2.removeObserver((Observer) aObjectS133S0300000_31.l2);
            }
            C1673740tY1 c1673740tY13 = (C1673740tY1) aObjectS133S0300000_31.l0;
            if (c1673740tY13 != null && (c1673830tYA = c1673740tY13.d) != null) {
                c1673830tYA.removeObserver(aObjectS133S0300000_31);
            }
        }
    }

    public static final void onChanged$1(AObjectS133S0300000_31 aObjectS133S0300000_31, Object obj) {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<C929260aBF> c1673830tYA3;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            C1673740tY1 c1673740tY1 = (C1673740tY1) aObjectS133S0300000_31.l0;
            if (c1673740tY1 != null && (c1673830tYA3 = c1673740tY1.g) != null) {
                c1673830tYA3.removeObserver((Observer) aObjectS133S0300000_31.l1);
            }
            C1673740tY1 c1673740tY12 = (C1673740tY1) aObjectS133S0300000_31.l0;
            if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.h) != null) {
                c1673830tYA2.removeObserver((Observer) aObjectS133S0300000_31.l2);
            }
            C1673740tY1 c1673740tY13 = (C1673740tY1) aObjectS133S0300000_31.l0;
            if (c1673740tY13 != null && (c1673830tYA = c1673740tY13.d) != null) {
                c1673830tYA.removeObserver(aObjectS133S0300000_31);
            }
        }
    }

    public AObjectS133S0300000_31(C1673740tY1 c1673740tY1, AObjectS86S0200000_31 aObjectS86S0200000_31, AObjectS168S0100000_31 aObjectS168S0100000_31, int i) {
        this.$t = i;
        this.l0 = c1673740tY1;
        this.l1 = aObjectS86S0200000_31;
        this.l2 = aObjectS168S0100000_31;
    }
}
