package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* renamed from: X.0OBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C619410OBc {
    public final int LJ;
    public final ArrayList<View> LIZ = new ArrayList<>();
    public int LIZIZ = Integer.MIN_VALUE;
    public int LIZJ = Integer.MIN_VALUE;
    public int LIZLLL = 0;
    public int LJFF = Integer.MIN_VALUE;
    public int LJI = Integer.MIN_VALUE;

    public C619410OBc(int i) {
        this.LJ = i;
    }

    public final void LIZJ(int i) {
        int i2 = this.LJFF;
        if (i2 != Integer.MIN_VALUE) {
            this.LJFF = i2 + i;
        }
        int i3 = this.LIZIZ;
        if (i3 != Integer.MIN_VALUE) {
            this.LIZIZ = i3 + i;
        }
        int i4 = this.LJI;
        if (i4 != Integer.MIN_VALUE) {
            this.LJI = i4 + i;
        }
        int i5 = this.LIZJ;
        if (i5 != Integer.MIN_VALUE) {
            this.LIZJ = i5 + i;
        }
    }

    public final void LIZLLL(AbstractC619430OBe abstractC619430OBe) {
        int size = this.LIZ.size();
        View viewRemove = this.LIZ.remove(size - 1);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewRemove.getLayoutParams();
        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            this.LIZLLL -= abstractC619430OBe.LIZJ(viewRemove);
        }
        if (size == 1) {
            this.LIZIZ = Integer.MIN_VALUE;
        }
        this.LIZJ = Integer.MIN_VALUE;
    }

    public final void LJ(AbstractC619430OBe abstractC619430OBe) {
        View viewRemove = this.LIZ.remove(0);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewRemove.getLayoutParams();
        if (this.LIZ.size() == 0) {
            this.LIZJ = Integer.MIN_VALUE;
        }
        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            this.LIZLLL -= abstractC619430OBe.LIZJ(viewRemove);
        }
        this.LIZIZ = Integer.MIN_VALUE;
    }

    public final int LIZ(int i, AbstractC619430OBe abstractC619430OBe) {
        int i2 = this.LIZJ;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (i != Integer.MIN_VALUE && this.LIZ.size() == 0) {
            int i3 = this.LJFF;
            if (i3 != Integer.MIN_VALUE) {
                return i3;
            }
            return i;
        }
        if (this.LIZ.size() == 0) {
            this.LIZJ = Integer.MIN_VALUE;
        } else {
            this.LIZJ = abstractC619430OBe.LIZIZ(this.LIZ.get(r1.size() - 1));
        }
        return this.LIZJ;
    }

    public final int LIZIZ(int i, AbstractC619430OBe abstractC619430OBe) {
        int i2 = this.LIZIZ;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (i != Integer.MIN_VALUE && this.LIZ.size() == 0) {
            int i3 = this.LJI;
            if (i3 != Integer.MIN_VALUE) {
                return i3;
            }
            return i;
        }
        if (this.LIZ.size() == 0) {
            this.LIZIZ = Integer.MIN_VALUE;
        } else {
            this.LIZIZ = abstractC619430OBe.LJ(this.LIZ.get(0));
        }
        return this.LIZIZ;
    }
}
