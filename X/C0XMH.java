package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0XMH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XMH {
    public final C0XMP LIZ;
    public final C0XML LIZIZ;
    public final C0XMK LIZJ;
    public final C851320XLb LIZLLL;
    public final Rect LJ = new Rect();
    public final Rect LJFF = new Rect();

    public static int LIZIZ(RecyclerView recyclerView) {
        if (recyclerView.getLayoutManager().getClipToPadding()) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public static int LIZJ(RecyclerView recyclerView) {
        if (recyclerView.getLayoutManager().getClipToPadding()) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0010, code lost:
    
        r5 = r5 + r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZ(android.view.View r10, androidx.recyclerview.widget.RecyclerView r11) {
        /*
            r9 = this;
            X.0XML r0 = r9.LIZIZ
            boolean r0 = r0.LIZ(r11)
            r7 = -1
            r6 = 1
            if (r0 == 0) goto L7b
            r8 = -1
            int r5 = r11.getChildCount()
            int r5 = r5 - r6
        L10:
            if (r5 < 0) goto L7e
        L12:
            int r0 = r11.getChildCount()
            int r0 = r0 - r6
            if (r5 > r0) goto L7e
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r11, r5)
            X.0XML r0 = r9.LIZIZ
            int r3 = r0.LIZIZ(r11)
            android.view.ViewGroup$LayoutParams r2 = r4.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            X.0XLb r1 = r9.LIZLLL
            android.graphics.Rect r0 = r9.LJ
            r1.getClass()
            X.C851320XLb.LIZ(r0, r10)
            int r1 = r11.getChildAdapterPosition(r4)
            if (r1 == r7) goto L5d
            X.0XMK r0 = r9.LIZJ
            android.view.View r0 = r0.LIZ(r11, r1)
            if (r0 != r10) goto L5d
            if (r3 != r6) goto L5e
            int r3 = r4.getTop()
            int r0 = r2.topMargin
            int r3 = r3 - r0
            int r2 = LIZJ(r11)
            int r0 = r10.getBottom()
            int r2 = r2 + r0
            android.graphics.Rect r1 = r9.LJ
            int r0 = r1.bottom
            int r2 = r2 + r0
            int r0 = r1.top
            int r2 = r2 + r0
            if (r3 < r2) goto L79
        L5d:
            return r4
        L5e:
            int r3 = r4.getLeft()
            int r0 = r2.leftMargin
            int r3 = r3 - r0
            int r2 = LIZIZ(r11)
            int r0 = r10.getRight()
            int r2 = r2 + r0
            android.graphics.Rect r1 = r9.LJ
            int r0 = r1.right
            int r2 = r2 + r0
            int r0 = r1.left
            int r2 = r2 + r0
            if (r3 < r2) goto L79
            return r4
        L79:
            int r5 = r5 + r8
            goto L10
        L7b:
            r8 = 1
            r5 = 0
            goto L12
        L7e:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0XMH.LIZ(android.view.View, androidx.recyclerview.widget.RecyclerView):android.view.View");
    }

    public final boolean LIZLLL(int i, boolean z) {
        int i2;
        long jLJIIJJI;
        int itemCount;
        if (i < 0 || i >= this.LIZ.getItemCount()) {
            return false;
        }
        long jLJIIJJI2 = this.LIZ.LJIIJJI(i);
        if (jLJIIJJI2 < 0) {
            return false;
        }
        if (z) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        int i3 = i2 + i;
        if (i3 >= 0 && i3 < this.LIZ.getItemCount()) {
            jLJIIJJI = this.LIZ.LJIIJJI(i3);
        } else {
            jLJIIJJI = -1;
        }
        if (z) {
            itemCount = this.LIZ.getItemCount() - 1;
        } else {
            itemCount = 0;
        }
        if (i != itemCount && jLJIIJJI2 == jLJIIJJI) {
            return false;
        }
        return true;
    }

    public final boolean LJ(int i, int i2, View view) {
        int left;
        int i3;
        C851320XLb c851320XLb = this.LIZLLL;
        Rect rect = this.LJ;
        c851320XLb.getClass();
        C851320XLb.LIZ(rect, view);
        if (i == 1) {
            left = view.getTop();
            i3 = this.LJ.top;
        } else {
            left = view.getLeft();
            i3 = this.LJ.left;
        }
        if (left <= i3 && this.LIZ.LJIIJJI(i2) >= 0) {
            return true;
        }
        return false;
    }

    public C0XMH(C0XMP c0xmp, C0XMK c0xmk, C0XMT c0xmt, C851320XLb c851320XLb) {
        this.LIZ = c0xmp;
        this.LIZJ = c0xmk;
        this.LIZIZ = c0xmt;
        this.LIZLLL = c851320XLb;
    }

    public final void LJFF(Rect rect, RecyclerView recyclerView, View view, View view2, boolean z) {
        int i;
        int i2;
        int top;
        int iMax;
        View viewLIZ;
        int childAdapterPosition;
        int iLIZIZ = this.LIZIZ.LIZIZ(recyclerView);
        C851320XLb c851320XLb = this.LIZLLL;
        Rect rect2 = this.LJ;
        c851320XLb.getClass();
        C851320XLb.LIZ(rect2, view);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i2 = marginLayoutParams.leftMargin;
            i = marginLayoutParams.topMargin;
        } else {
            i = 0;
            i2 = 0;
        }
        if (iLIZIZ == 1) {
            iMax = (view2.getLeft() - i2) + this.LJ.left;
            top = Math.max(((view2.getTop() - i) - view.getHeight()) - this.LJ.bottom, LIZJ(recyclerView) + this.LJ.top);
        } else {
            top = (view2.getTop() - i) + this.LJ.top;
            iMax = Math.max(((view2.getLeft() - i2) - view.getWidth()) - this.LJ.right, LIZIZ(recyclerView) + this.LJ.left);
        }
        rect.set(iMax, top, view.getWidth() + iMax, view.getHeight() + top);
        if (z && (childAdapterPosition = recyclerView.getChildAdapterPosition((viewLIZ = LIZ(view, recyclerView)))) != -1) {
            boolean zLIZ = this.LIZIZ.LIZ(recyclerView);
            if (childAdapterPosition > 0 && LIZLLL(childAdapterPosition, zLIZ)) {
                View viewLIZ2 = this.LIZJ.LIZ(recyclerView, childAdapterPosition);
                C851320XLb c851320XLb2 = this.LIZLLL;
                Rect rect3 = this.LJ;
                c851320XLb2.getClass();
                C851320XLb.LIZ(rect3, viewLIZ2);
                C851320XLb c851320XLb3 = this.LIZLLL;
                Rect rect4 = this.LJFF;
                c851320XLb3.getClass();
                C851320XLb.LIZ(rect4, view);
                if (this.LIZIZ.LIZIZ(recyclerView) == 1) {
                    int top2 = ((viewLIZ.getTop() - this.LJ.bottom) - viewLIZ2.getHeight()) - this.LJ.top;
                    int paddingTop = recyclerView.getPaddingTop() + view.getBottom();
                    Rect rect5 = this.LJFF;
                    if (top2 >= paddingTop + rect5.top + rect5.bottom) {
                        return;
                    }
                } else {
                    int left = ((viewLIZ.getLeft() - this.LJ.right) - viewLIZ2.getWidth()) - this.LJ.left;
                    int paddingLeft = recyclerView.getPaddingLeft() + view.getRight();
                    Rect rect6 = this.LJFF;
                    if (left >= paddingLeft + rect6.left + rect6.right) {
                        return;
                    }
                }
                View viewLIZ3 = LIZ(view, recyclerView);
                View viewLIZ4 = this.LIZJ.LIZ(recyclerView, recyclerView.getChildAdapterPosition(viewLIZ3));
                int iLIZIZ2 = this.LIZIZ.LIZIZ(recyclerView);
                C851320XLb c851320XLb4 = this.LIZLLL;
                Rect rect7 = this.LJ;
                c851320XLb4.getClass();
                C851320XLb.LIZ(rect7, viewLIZ4);
                C851320XLb c851320XLb5 = this.LIZLLL;
                Rect rect8 = this.LJFF;
                c851320XLb5.getClass();
                C851320XLb.LIZ(rect8, view);
                if (iLIZIZ2 == 1) {
                    int iLIZJ = LIZJ(recyclerView);
                    Rect rect9 = this.LJFF;
                    int i3 = iLIZJ + rect9.top + rect9.bottom;
                    int top3 = viewLIZ3.getTop() - viewLIZ4.getHeight();
                    Rect rect10 = this.LJ;
                    int height = (((top3 - rect10.bottom) - rect10.top) - view.getHeight()) - i3;
                    if (height < i3) {
                        rect.top += height;
                        return;
                    }
                    return;
                }
                int iLIZIZ3 = LIZIZ(recyclerView);
                Rect rect11 = this.LJFF;
                int i4 = iLIZIZ3 + rect11.left + rect11.right;
                int left2 = viewLIZ3.getLeft() - viewLIZ4.getWidth();
                Rect rect12 = this.LJ;
                int width = (((left2 - rect12.right) - rect12.left) - view.getWidth()) - i4;
                if (width >= i4) {
                    return;
                }
                rect.left += width;
            }
        }
    }
}
