package X;

import android.graphics.Rect;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0MQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572570MQy {
    public final InterfaceC572550MQw LIZ;
    public final InterfaceC572560MQx LIZIZ;
    public final InterfaceC572390MQg LIZJ;
    public final C572460MQn LIZLLL;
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
    
        r4 = r4 + r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZ(android.view.View r10, androidx.recyclerview.widget.RecyclerView r11) {
        /*
            r9 = this;
            X.0MQx r0 = r9.LIZIZ
            boolean r0 = r0.LIZ(r11)
            r6 = -1
            r5 = 1
            if (r0 == 0) goto L75
            r8 = -1
            int r4 = r11.getChildCount()
            int r4 = r4 - r5
        L10:
            if (r4 < 0) goto L78
        L12:
            int r0 = r11.getChildCount()
            int r0 = r0 - r5
            if (r4 > r0) goto L78
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r11, r4)
            X.0MQx r0 = r9.LIZIZ
            int r2 = r0.LIZIZ(r11)
            android.view.ViewGroup$LayoutParams r7 = r3.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            X.0MQn r1 = r9.LIZLLL
            android.graphics.Rect r0 = r9.LJ
            r1.getClass()
            X.C572460MQn.LIZ(r0, r10)
            int r1 = r11.getChildAdapterPosition(r3)
            if (r1 == r6) goto L5a
            X.0MQg r0 = r9.LIZJ
            android.view.View r0 = r0.LIZ(r11, r1)
            if (r0 != r10) goto L5a
            if (r2 != r5) goto L5b
            int r2 = r3.getTop()
            int r0 = r7.topMargin
            int r2 = r2 - r0
            int r1 = LIZJ(r11)
            int r0 = r10.getBottom()
            int r1 = r1 + r0
            android.graphics.Rect r0 = r9.LJ
            int r0 = r0.bottom
            int r1 = r1 + r0
            if (r2 < r1) goto L73
        L5a:
            return r3
        L5b:
            int r2 = r3.getLeft()
            int r0 = r7.leftMargin
            int r2 = r2 - r0
            int r1 = LIZIZ(r11)
            int r0 = r10.getRight()
            int r1 = r1 + r0
            android.graphics.Rect r0 = r9.LJ
            int r0 = r0.right
            int r1 = r1 + r0
            if (r2 < r1) goto L73
            return r3
        L73:
            int r4 = r4 + r8
            goto L10
        L75:
            r8 = 1
            r4 = 0
            goto L12
        L78:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C572570MQy.LIZ(android.view.View, androidx.recyclerview.widget.RecyclerView):android.view.View");
    }

    public final boolean LIZLLL(int i, boolean z) {
        int i2;
        String strLJIIJJI;
        int itemCount;
        if (i < 0 || i >= this.LIZ.getItemCount()) {
            return false;
        }
        String strLJIIJJI2 = this.LIZ.LJIIJJI(i);
        if (strLJIIJJI2.isEmpty()) {
            return false;
        }
        if (z) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        int i3 = i2 + i;
        if (i3 >= 0 && i3 < this.LIZ.getItemCount()) {
            strLJIIJJI = this.LIZ.LJIIJJI(i3);
        } else {
            strLJIIJJI = "";
        }
        if (z) {
            itemCount = this.LIZ.getItemCount() - 1;
        } else {
            itemCount = 0;
        }
        if (i != itemCount && TextUtils.equals(strLJIIJJI2, strLJIIJJI)) {
            return false;
        }
        return true;
    }

    public C572570MQy(C0MR7 c0mr7, C572540MQv c572540MQv, C0MR0 c0mr0, C572460MQn c572460MQn) {
        this.LIZ = c0mr7;
        this.LIZJ = c572540MQv;
        this.LIZIZ = c0mr0;
        this.LIZLLL = c572460MQn;
    }
}
