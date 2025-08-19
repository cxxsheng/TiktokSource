package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0hcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215060hcD extends RecyclerView.ItemDecoration {
    public final View a;
    public final View b;
    public int c = -1;
    public int d = -1;
    public final InterfaceC1215070hcE e;

    public C1215060hcD(View view, View view2, InterfaceC1215070hcE interfaceC1215070hcE) {
        this.a = view;
        this.b = view2;
        this.e = interfaceC1215070hcE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDrawOver(android.graphics.Canvas r6, androidx.recyclerview.widget.RecyclerView r7, androidx.recyclerview.widget.RecyclerView.State r8) {
        /*
            r5 = this;
            super.onDrawOver(r6, r7, r8)
            int r1 = r5.c
            r4 = -1
            if (r1 == r4) goto L59
            android.view.View r0 = r5.a
            if (r0 == 0) goto L59
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r7.findViewHolderForAdapterPosition(r1)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneFoldBtnHideAbnormalExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L52
            if (r1 != 0) goto L70
            X.0hcE r0 = r5.e
            if (r0 == 0) goto L54
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L54
            X.0hcE r1 = r5.e
            int r0 = r5.c
            java.lang.Integer r0 = r1.LIZIZ(r0)
            if (r0 == 0) goto L54
            int r0 = r0.intValue()
            if (r0 != 0) goto L54
            int r0 = r5.c
            int r1 = r0 + (-1)
        L3e:
            if (r1 < 0) goto L54
            X.0hcE r0 = r5.e
            java.lang.Integer r0 = r0.LIZIZ(r1)
            if (r0 == 0) goto L54
            int r0 = r0.intValue()
            if (r0 <= 0) goto L6d
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r7.findViewHolderForAdapterPosition(r1)
        L52:
            if (r1 != 0) goto L70
        L54:
            X.0hcE r0 = r5.e
            r0.LIZ()
        L59:
            int r1 = r5.d
            if (r1 == r4) goto L6c
            android.view.View r0 = r5.b
            if (r0 == 0) goto L6c
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r7.findViewHolderForAdapterPosition(r1)
            if (r0 != 0) goto L9b
            X.0hcE r0 = r5.e
            r0.LJFF()
        L6c:
            return
        L6d:
            int r1 = r1 + (-1)
            goto L3e
        L70:
            android.view.View r0 = r1.itemView
            int r3 = r0.getBottom()
            android.view.View r0 = r5.a
            int r0 = r0.getHeight()
            int r2 = r3 - r0
            int r1 = r7.getHeight()
            android.view.View r0 = r5.a
            int r0 = r0.getHeight()
            int r0 = r0 + r2
            if (r0 < 0) goto L95
            if (r2 > r1) goto L95
            X.0hcE r1 = r5.e
            int r0 = r5.c
            r1.LIZLLL(r0, r3)
            goto L59
        L95:
            X.0hcE r0 = r5.e
            r0.LIZ()
            goto L59
        L9b:
            android.view.View r0 = r0.itemView
            int r2 = r0.getTop()
            int r1 = r7.getHeight()
            android.view.View r0 = r5.b
            int r0 = r0.getHeight()
            int r0 = r0 + r2
            if (r0 < 0) goto Lb6
            if (r2 > r1) goto Lb6
            X.0hcE r0 = r5.e
            r0.LJ(r2)
            return
        Lb6:
            X.0hcE r0 = r5.e
            r0.LJFF()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1215060hcD.onDrawOver(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }
}
