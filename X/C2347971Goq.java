package X;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: X.1Goq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2347971Goq extends ConstraintWidget {
    public ArrayList<ConstraintWidget> LJJLIIIJ = new ArrayList<>();

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void LJIILJJIL() {
        this.LJJLIIIJ.clear();
        super.LJIILJJIL();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LJJ() {
        super.LJJ();
        ArrayList<ConstraintWidget> arrayList = this.LJJLIIIJ;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.LJJLIIIJ.get(i);
            constraintWidget.LJIJJ(this.LJJIL + this.LJJJ, this.LJJIZ + this.LJJJI);
            if (!(constraintWidget instanceof C2347991Gos)) {
                constraintWidget.LJJ();
            }
        }
    }

    public void LJJIFFI() {
        LJJ();
        ArrayList<ConstraintWidget> arrayList = this.LJJLIIIJ;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.LJJLIIIJ.get(i);
            if (constraintWidget instanceof C2347971Goq) {
                ((C2347971Goq) constraintWidget).LJJIFFI();
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LJIILLIIL(C2348191GpC c2348191GpC) {
        super.LJIILLIIL(c2348191GpC);
        int size = this.LJJLIIIJ.size();
        for (int i = 0; i < size; i++) {
            this.LJJLIIIJ.get(i).LJIILLIIL(c2348191GpC);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LJIJJ(int i, int i2) {
        this.LJJJ = i;
        this.LJJJI = i2;
        int size = this.LJJLIIIJ.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.LJJLIIIJ.get(i3).LJIJJ(this.LJJIJIIJIL + this.LJJJ, this.LJJIJIL + this.LJJJI);
        }
    }
}
