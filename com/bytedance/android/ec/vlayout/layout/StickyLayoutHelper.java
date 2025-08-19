package com.bytedance.android.ec.vlayout.layout;

import X.AbstractC619430OBe;
import X.AbstractC619440OBf;
import X.C0NGZ;
import X.C0NIA;
import X.C0OBZ;
import X.C619500OBl;
import X.C619540OBp;
import X.C619560OBr;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.vlayout.LayoutManagerHelper;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;

/* loaded from: classes7.dex */
public class StickyLayoutHelper extends AbstractC619440OBf {
    public int LJIILJJIL;
    public final boolean LJIILL;
    public View LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public C0NIA LJIJI;

    @Override // X.C0OBZ
    public final boolean LJJ() {
        return false;
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public View getFixedView() {
        return this.LJIILLIIL;
    }

    public StickyLayoutHelper() {
        this(0);
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LJIILIIL(int i) {
        this.LJIILJJIL = i;
    }

    public StickyLayoutHelper(int i) {
        this.LJIILJJIL = -1;
        this.LJIILL = true;
        this.LJIILL = true;
        LJIILLIIL(1);
    }

    @Override // X.C0OBZ, com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LJIILLIIL(int i) {
        if (i > 0) {
            this.LJIIJJI = 1;
        } else {
            this.LJIIJJI = 0;
        }
    }

    @Override // X.C0OBZ
    public final void LJIL(LayoutManagerHelper layoutManagerHelper) {
        View view = this.LJIILLIIL;
        if (view != null) {
            layoutManagerHelper.recycleView(view);
            layoutManagerHelper.removeChildView(this.LJIILLIIL);
            this.LJIILLIIL = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(android.view.View r13, com.bytedance.android.ec.vlayout.LayoutManagerHelper r14) {
        /*
            r12 = this;
            android.view.ViewGroup$LayoutParams r7 = r13.getLayoutParams()
            X.0OBo r7 = (X.C619530OBo) r7
            int r0 = r14.getOrientation()
            r1 = 0
            r5 = 1
            if (r0 != r5) goto L71
            r3 = 1
        Lf:
            int r6 = r14.getContentWidth()
            int r0 = r14.getPaddingLeft()
            int r6 = r6 - r0
            int r0 = r14.getPaddingRight()
            int r6 = r6 - r0
            int r2 = r14.getContentHeight()
            int r0 = r14.getPaddingTop()
            int r2 = r2 - r0
            int r0 = r14.getPaddingBottom()
            int r2 = r2 - r0
            float r8 = r7.a
            r10 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r4 = 1073741824(0x40000000, float:2.0)
            r9 = 0
            if (r3 == 0) goto L73
            int r0 = r7.width
            int r3 = r14.getChildMeasureSpec(r6, r0, r1)
            boolean r0 = java.lang.Float.isNaN(r8)
            if (r0 != 0) goto L52
            int r0 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r0 <= 0) goto L52
            float r1 = (float) r6
            float r1 = r1 / r8
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r0
            int r0 = (int) r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
        L4e:
            r14.measureChildWithMargins(r13, r3, r0)
            return
        L52:
            float r0 = r12.LJIIJ
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L6a
            float r1 = r12.LJIIJ
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 <= 0) goto L6a
            float r0 = (float) r6
            float r0 = r0 / r1
            double r1 = (double) r0
            double r1 = r1 + r10
            int r0 = (int) r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L4e
        L6a:
            int r0 = r7.height
            int r0 = r14.getChildMeasureSpec(r2, r0, r5)
            goto L4e
        L71:
            r3 = 0
            goto Lf
        L73:
            int r0 = r7.height
            int r3 = r14.getChildMeasureSpec(r2, r0, r1)
            boolean r0 = java.lang.Float.isNaN(r8)
            if (r0 != 0) goto L90
            int r0 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r0 <= 0) goto L90
            float r0 = (float) r2
            float r0 = r0 * r8
            double r1 = (double) r0
            double r1 = r1 + r10
            int r0 = (int) r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
        L8c:
            r14.measureChildWithMargins(r13, r0, r3)
            return
        L90:
            float r0 = r12.LJIIJ
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto La8
            float r1 = r12.LJIIJ
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 <= 0) goto La8
            float r0 = (float) r2
            float r0 = r0 * r1
            double r1 = (double) r0
            double r1 = r1 + r10
            int r0 = (int) r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L8c
        La8:
            int r0 = r7.width
            int r0 = r14.getChildMeasureSpec(r6, r0, r5)
            goto L8c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.vlayout.layout.StickyLayoutHelper.LJJII(android.view.View, com.bytedance.android.ec.vlayout.LayoutManagerHelper):void");
    }

    @Override // X.C0OBZ, com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LIZIZ(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutManagerHelper layoutManagerHelper) {
        super.LIZIZ(recycler, state, layoutManagerHelper);
        View view = this.LJIILLIIL;
        if (view != null && layoutManagerHelper.isViewHolderUpdated(view)) {
            if (layoutManagerHelper.getPosition(this.LJIILLIIL) == 0) {
                return;
            }
            layoutManagerHelper.removeChildView(this.LJIILLIIL);
            recycler.recycleView(this.LJIILLIIL);
            this.LJIILLIIL = null;
        }
        this.LJIIZILJ = false;
    }

    @Override // X.C0OBZ
    public final void LJIJJLI(RecyclerView.Recycler recycler, RecyclerView.State state, C619560OBr c619560OBr, C619540OBp c619540OBp, LayoutManagerHelper layoutManagerHelper) {
        int paddingTop;
        int iLIZLLL;
        int iLJIIIIZZ;
        int iLJI;
        if (LJIIIIZZ(c619560OBr.LIZ.LJFF)) {
            return;
        }
        View viewLIZ = this.LJIILLIIL;
        if (viewLIZ == null) {
            viewLIZ = c619560OBr.LIZ.LIZ(recycler);
        } else {
            C619500OBl c619500OBl = c619560OBr.LIZ;
            c619500OBl.LJFF += c619500OBl.LJI;
        }
        if (viewLIZ == null) {
            c619540OBp.LIZIZ = true;
            return;
        }
        LJJII(viewLIZ, layoutManagerHelper);
        layoutManagerHelper.getOrientation();
        AbstractC619430OBe mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        c619540OBp.LIZ = mainOrientationHelper.LIZJ(viewLIZ);
        viewLIZ.getLayoutParams();
        this.LJIIZILJ = true;
        C619500OBl c619500OBl2 = c619560OBr.LIZ;
        int i = (c619500OBl2.LJ - c619540OBp.LIZ) + c619500OBl2.LJIIIZ;
        if (layoutManagerHelper.getOrientation() == 1) {
            if (layoutManagerHelper.isDoLayoutRTL()) {
                iLJI = layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingRight();
                iLJIIIIZZ = iLJI - mainOrientationHelper.LIZLLL(viewLIZ);
            } else {
                iLJIIIIZZ = layoutManagerHelper.getPaddingLeft();
                iLJI = mainOrientationHelper.LIZLLL(viewLIZ) + iLJIIIIZZ;
            }
            C619500OBl c619500OBl3 = c619560OBr.LIZ;
            if (c619500OBl3.LJII == -1) {
                iLIZLLL = c619500OBl3.LIZLLL;
                paddingTop = iLIZLLL - c619540OBp.LIZ;
            } else if (this.LJIILL) {
                paddingTop = c619500OBl3.LIZLLL;
                iLIZLLL = paddingTop + c619540OBp.LIZ;
            } else {
                iLIZLLL = mainOrientationHelper.LJI() - this.LJIILIIL.LIZLLL;
                paddingTop = iLIZLLL - c619540OBp.LIZ;
            }
            if (!layoutManagerHelper.getReverseLayout() && this.LJIILL) {
                int i2 = this.LJIILIIL.LIZIZ;
                if ((i >= i2 || c619560OBr.LIZ.LJI != -1) && paddingTop >= i2) {
                    C0NGZ c0ngz = VirtualLayoutManager.H;
                } else {
                    this.LJIIZILJ = false;
                    this.LJIILLIIL = viewLIZ;
                    paddingTop = mainOrientationHelper.LJIIIIZZ() + this.LJIILIIL.LIZIZ;
                    iLIZLLL = c619540OBp.LIZ + paddingTop;
                }
            } else {
                int i3 = this.LJIILIIL.LIZLLL;
                if ((i < i3 && c619560OBr.LIZ.LJI == 1) || iLIZLLL > i3) {
                    this.LJIIZILJ = false;
                    this.LJIILLIIL = viewLIZ;
                    iLIZLLL = mainOrientationHelper.LJI() - this.LJIILIIL.LIZLLL;
                    paddingTop = iLIZLLL - c619540OBp.LIZ;
                }
            }
        } else {
            paddingTop = layoutManagerHelper.getPaddingTop();
            iLIZLLL = mainOrientationHelper.LIZLLL(viewLIZ) + paddingTop;
            C619500OBl c619500OBl4 = c619560OBr.LIZ;
            if (c619500OBl4.LJII == -1) {
                iLJI = c619500OBl4.LIZLLL;
                iLJIIIIZZ = iLJI - c619540OBp.LIZ;
            } else {
                iLJIIIIZZ = c619500OBl4.LIZLLL;
                iLJI = iLJIIIIZZ + c619540OBp.LIZ;
            }
            if (!layoutManagerHelper.getReverseLayout() && this.LJIILL) {
                if (i < this.LJIILIIL.LIZ) {
                    this.LJIIZILJ = false;
                    this.LJIILLIIL = viewLIZ;
                    iLJIIIIZZ = mainOrientationHelper.LJIIIIZZ() + this.LJIILIIL.LIZ;
                    iLJI = c619540OBp.LIZ;
                }
            } else if (i < this.LJIILIIL.LIZJ) {
                this.LJIIZILJ = false;
                this.LJIILLIIL = viewLIZ;
                iLJI = mainOrientationHelper.LJI() - this.LJIILIIL.LIZJ;
                iLJIIIIZZ = iLJI - c619540OBp.LIZ;
            }
        }
        LJIJJ(viewLIZ, iLJIIIIZZ, paddingTop, iLJI, iLIZLLL, layoutManagerHelper);
        c619540OBp.LIZ = c619540OBp.LIZ;
        if (state.isPreLayout()) {
            this.LJIIZILJ = true;
        }
        if (this.LJIIZILJ) {
            layoutManagerHelper.LJIILIIL(c619560OBr, viewLIZ);
            C0OBZ.LJIJI(c619540OBp, viewLIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x032d A[PHI: r6
      0x032d: PHI (r6v7 boolean) = (r6v6 boolean), (r6v8 boolean), (r6v8 boolean), (r6v8 boolean) binds: [B:172:0x0282, B:217:0x0331, B:211:0x031c, B:215:0x032b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:338:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0135 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0150  */
    @Override // X.C0OBZ, com.bytedance.android.ec.vlayout.LayoutHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(androidx.recyclerview.widget.RecyclerView.Recycler r14, androidx.recyclerview.widget.RecyclerView.State r15, int r16, int r17, int r18, com.bytedance.android.ec.vlayout.LayoutManagerHelper r19) {
        /*
            Method dump skipped, instructions count: 1248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.vlayout.layout.StickyLayoutHelper.LIZ(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, int, int, int, com.bytedance.android.ec.vlayout.LayoutManagerHelper):void");
    }
}
