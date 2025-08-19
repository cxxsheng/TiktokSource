package com.bytedance.android.ec.vlayout;

import X.C619450OBg;
import X.C619540OBp;
import X.C619560OBr;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class LayoutHelper {
    public static final Range<Integer> LIZJ;
    public Range<Integer> LIZ = LIZJ;
    public final List<View> LIZIZ = new LinkedList();

    public abstract void LIZ(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper);

    public abstract void LIZIZ(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutManagerHelper layoutManagerHelper);

    public void LIZJ(RecyclerView.State state, C619450OBg c619450OBg, LayoutManagerHelper layoutManagerHelper) {
    }

    public abstract void LIZLLL(LayoutManagerHelper layoutManagerHelper);

    public abstract int LJ(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper);

    public abstract void LJFF(RecyclerView.Recycler recycler, RecyclerView.State state, C619560OBr c619560OBr, C619540OBp c619540OBp, LayoutManagerHelper layoutManagerHelper);

    public abstract int LJI();

    public abstract boolean LJII();

    public void LJIIIZ(int i, LayoutManagerHelper layoutManagerHelper, boolean z) {
    }

    public void LJIIJ() {
    }

    public void LJIIJJI(int i, LayoutManagerHelper layoutManagerHelper) {
    }

    public void LJIIL(int i, LayoutManagerHelper layoutManagerHelper) {
    }

    public void LJIILIIL(int i) {
    }

    public void LJIILJJIL(C619450OBg c619450OBg) {
    }

    public void LJIILL(int i, int i2, int i3) {
    }

    public abstract void LJIILLIIL(int i);

    public View getFixedView() {
        return null;
    }

    public int getZIndex() {
        return 0;
    }

    public List<View> getOffFlowViews() {
        return this.LIZIZ;
    }

    public final Range<Integer> getRange() {
        return this.LIZ;
    }

    static {
        new Range(Integer.MIN_VALUE, Integer.valueOf(UserPublishActiveness.INVALID_VALUE));
        LIZJ = new Range<>(-1, -1);
    }

    public boolean LJIIIIZZ(int i) {
        return !this.LIZ.LIZ(Integer.valueOf(i));
    }

    public final void LJIIZILJ(int i, int i2) {
        if (i2 >= i) {
            if (i == -1 && i2 == -1) {
                this.LIZ = LIZJ;
                LJIILIIL(i);
                return;
            }
            if ((i2 - i) + 1 == LJI()) {
                if (i == ((Integer) this.LIZ.LIZIZ).intValue() && i2 == ((Integer) this.LIZ.LIZ).intValue()) {
                    return;
                }
                this.LIZ = new Range<>(Integer.valueOf(i), Integer.valueOf(i2));
                LJIILIIL(i);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ItemCount mismatch when range: ");
            sb.append(this.LIZ.toString());
            sb.append(" childCount: ");
            sb.append(LJI());
            throw new MismatchChildCountException(StringBuilderCache.release(sb));
        }
        throw new IllegalArgumentException("end should be larger or equeal then start position");
    }
}
