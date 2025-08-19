package X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.05Xs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1411705Xs extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;

    public C1411705Xs(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getItemOffsets(android.graphics.Rect r8, android.view.View r9, androidx.recyclerview.widget.RecyclerView r10, androidx.recyclerview.widget.RecyclerView.State r11) {
        /*
            r7 = this;
            java.lang.String r0 = "outRect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            super.getItemOffsets(r8, r9, r10, r11)
            android.view.ViewGroup$LayoutParams r1 = r9.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.recyclerview.widget.RecyclerView$LayoutParams r1 = (androidx.recyclerview.widget.RecyclerView.LayoutParams) r1
            int r3 = r1.getViewLayoutPosition()
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r10.getLayoutManager()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r0 == 0) goto L83
            androidx.recyclerview.widget.GridLayoutManager r1 = (androidx.recyclerview.widget.GridLayoutManager) r1
            int r6 = r1.getSpanCount()
        L34:
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r10.getAdapter()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r5 = r0.getItemCount()
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r10.getLayoutManager()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.GridLayoutManager
            r4 = 1
            r2 = 0
            if (r0 == 0) goto L69
            int r0 = r5 % r6
            int r5 = r5 / r6
            if (r0 == 0) goto L50
            int r5 = r5 + 1
        L50:
            int r0 = r3 / r6
            int r0 = r0 + 1
            if (r5 != r0) goto L81
        L56:
            int r1 = r6 + (-1)
            int r0 = r7.a
            int r1 = r1 * r0
            int r1 = r1 / r6
            int r0 = r0 - r1
            int r3 = r3 % r6
            int r3 = r3 * r0
            int r1 = r1 - r3
            int r0 = r7.b
            if (r4 == 0) goto L65
            r0 = 0
        L65:
            r8.set(r3, r2, r1, r0)
            return
        L69:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto L81
            androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r1
            int r0 = r1.getOrientation()
            if (r0 != r4) goto L7b
            int r0 = r5 % r6
            int r5 = r5 - r0
            if (r3 < r5) goto L81
            goto L56
        L7b:
            int r0 = r3 + 1
            int r0 = r0 % r6
            if (r0 != 0) goto L81
            goto L56
        L81:
            r4 = 0
            goto L56
        L83:
            boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto L8e
            androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r1
            int r6 = r1.getSpanCount()
            goto L34
        L8e:
            r6 = -1
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1411705Xs.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }
}
