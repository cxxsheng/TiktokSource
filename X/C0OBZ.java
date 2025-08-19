package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.vlayout.LayoutManagerHelper;

/* renamed from: X.0OBZ, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0OBZ extends AbstractC594090NBs {
    public View LJIIIIZZ;
    public int LJIIIZ;
    public InterfaceC590760MzX LJIIL;
    public final Rect LJII = new Rect();
    public final float LJIIJ = Float.NaN;
    public int LJIIJJI = 0;

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public boolean LJII() {
        return false;
    }

    public abstract void LJIJJLI(RecyclerView.Recycler recycler, RecyclerView.State state, C619560OBr c619560OBr, C619540OBp c619540OBp, LayoutManagerHelper layoutManagerHelper);

    public void LJIL(LayoutManagerHelper layoutManagerHelper) {
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public final int LJI() {
        return this.LJIIJJI;
    }

    public boolean LJJ() {
        if (this.LJIIIZ == 0 && this.LJIIL == null) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public void LJIILLIIL(int i) {
        this.LJIIJJI = i;
    }

    public void LJJI(int i) {
        this.LJIIIZ = i;
    }

    public void LJJIFFI(C589930MyC c589930MyC) {
        this.LJIIL = c589930MyC;
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LIZLLL(LayoutManagerHelper layoutManagerHelper) {
        View view = this.LJIIIIZZ;
        if (view != null) {
            layoutManagerHelper.removeChildView(view);
            this.LJIIIIZZ = null;
        }
        LJIL(layoutManagerHelper);
    }

    public static void LJIJI(C619540OBp c619540OBp, View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        boolean z = true;
        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            c619540OBp.LIZJ = true;
        }
        if (!c619540OBp.LIZLLL && !view.isFocusable()) {
            z = false;
        }
        c619540OBp.LIZLLL = z;
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public void LIZIZ(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutManagerHelper layoutManagerHelper) {
        View view;
        if (!LJJ() && (view = this.LJIIIIZZ) != null) {
            layoutManagerHelper.removeChildView(view);
            this.LJIIIIZZ = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJ(com.bytedance.android.ec.vlayout.LayoutManagerHelper r5, boolean r6, boolean r7, boolean r8) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.bytedance.android.ec.vlayout.VirtualLayoutManager
            r3 = 0
            if (r0 == 0) goto L3a
            com.bytedance.android.ec.vlayout.VirtualLayoutManager r5 = (com.bytedance.android.ec.vlayout.VirtualLayoutManager) r5
            X.0NIH r0 = r5.w
            java.util.List r2 = r0.LIZIZ()
            int r1 = r2.indexOf(r4)
            r0 = -1
            if (r1 == r0) goto L3a
            if (r7 == 0) goto L37
            int r1 = r1 + (-1)
        L18:
            if (r1 < 0) goto L3a
            int r0 = r2.size()
            if (r1 >= r0) goto L3a
            java.lang.Object r1 = r2.get(r1)
            com.bytedance.android.ec.vlayout.LayoutHelper r1 = (com.bytedance.android.ec.vlayout.LayoutHelper) r1
            if (r1 == 0) goto L3a
            boolean r0 = r1.LJII()
            if (r0 != 0) goto L3a
            boolean r0 = r1 instanceof X.AbstractC594090NBs
            if (r0 == 0) goto L33
            r3 = r1
        L33:
            r0 = 0
            if (r1 != r4) goto L3c
            return r0
        L37:
            int r1 = r1 + 1
            goto L18
        L3a:
            r1 = r3
            goto L33
        L3c:
            if (r8 != 0) goto L51
            if (r6 == 0) goto L49
            if (r7 == 0) goto L46
            int r1 = r4.LJFF
        L44:
            int r0 = r0 + r1
            return r0
        L46:
            int r1 = r4.LJI
            goto L44
        L49:
            if (r7 == 0) goto L4e
            int r1 = r4.LIZLLL
            goto L44
        L4e:
            int r1 = r4.LJ
            goto L44
        L51:
            if (r3 != 0) goto L6d
            if (r6 == 0) goto L6a
            int r1 = r4.LJFF
        L57:
            if (r6 == 0) goto L62
            if (r7 == 0) goto L5f
            int r0 = r4.LJFF
        L5d:
            int r0 = r0 + r1
            return r0
        L5f:
            int r0 = r4.LJI
            goto L5d
        L62:
            if (r7 == 0) goto L67
            int r0 = r4.LIZLLL
            goto L5d
        L67:
            int r0 = r4.LJ
            goto L5d
        L6a:
            int r1 = r4.LIZLLL
            goto L57
        L6d:
            r1 = 0
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OBZ.LJIJ(com.bytedance.android.ec.vlayout.LayoutManagerHelper, boolean, boolean, boolean):int");
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LJFF(RecyclerView.Recycler recycler, RecyclerView.State state, C619560OBr c619560OBr, C619540OBp c619540OBp, LayoutManagerHelper layoutManagerHelper) {
        LJIJJLI(recycler, state, c619560OBr, c619540OBp, layoutManagerHelper);
    }

    public final void LJIJJ(View view, int i, int i2, int i3, int i4, LayoutManagerHelper layoutManagerHelper) {
        layoutManagerHelper.layoutChildWithMargins(view, i, i2, i3, i4);
        if (LJJ()) {
            this.LJII.union(i - this.LIZLLL, i2 - this.LJFF, i3 + this.LJ, i4 + this.LJI);
        }
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public void LIZ(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper) {
        View view;
        if (LJJ()) {
            if (i3 != Integer.MAX_VALUE && i3 != Integer.MIN_VALUE && (view = this.LJIIIIZZ) != null) {
                this.LJII.union(view.getLeft(), this.LJIIIIZZ.getTop(), this.LJIIIIZZ.getRight(), this.LJIIIIZZ.getBottom());
            }
            if (!this.LJII.isEmpty()) {
                if (i3 != Integer.MAX_VALUE && i3 != Integer.MIN_VALUE) {
                    if (layoutManagerHelper.getOrientation() == 1) {
                        this.LJII.offset(0, -i3);
                    } else {
                        this.LJII.offset(-i3, 0);
                    }
                }
                int contentWidth = layoutManagerHelper.getContentWidth();
                int contentHeight = layoutManagerHelper.getContentHeight();
                if (layoutManagerHelper.getOrientation() != 1 ? this.LJII.intersects((-contentWidth) / 4, 0, contentWidth + (contentWidth / 4), contentHeight) : this.LJII.intersects(0, (-contentHeight) / 4, contentWidth, contentHeight + (contentHeight / 4))) {
                    if (this.LJIIIIZZ == null) {
                        View viewGenerateLayoutView = layoutManagerHelper.generateLayoutView();
                        this.LJIIIIZZ = viewGenerateLayoutView;
                        layoutManagerHelper.addOffFlowView(viewGenerateLayoutView, true);
                    }
                    if (layoutManagerHelper.getOrientation() == 1) {
                        this.LJII.left = layoutManagerHelper.getPaddingLeft();
                        this.LJII.right = layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingRight();
                    } else {
                        this.LJII.top = layoutManagerHelper.getPaddingTop();
                        this.LJII.bottom = layoutManagerHelper.getContentHeight() - layoutManagerHelper.getPaddingBottom();
                    }
                    View view2 = this.LJIIIIZZ;
                    view2.measure(View.MeasureSpec.makeMeasureSpec(this.LJII.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.LJII.height(), 1073741824));
                    Rect rect = this.LJII;
                    view2.layout(rect.left, rect.top, rect.right, rect.bottom);
                    view2.setBackgroundColor(this.LJIIIZ);
                    InterfaceC590760MzX interfaceC590760MzX = this.LJIIL;
                    if (interfaceC590760MzX != null) {
                        interfaceC590760MzX.LIZ(view2);
                    }
                    this.LJII.set(0, 0, 0, 0);
                    return;
                }
                this.LJII.set(0, 0, 0, 0);
                View view3 = this.LJIIIIZZ;
                if (view3 != null) {
                    view3.layout(0, 0, 0, 0);
                }
            }
        }
        View view4 = this.LJIIIIZZ;
        if (view4 != null) {
            layoutManagerHelper.removeChildView(view4);
            this.LJIIIIZZ = null;
        }
    }
}
