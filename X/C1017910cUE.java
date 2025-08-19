package X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0cUE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017910cUE extends RecyclerView.OnFlingListener {
    public final RecyclerView LIZ;
    public final InterfaceC1017920cUF LIZIZ;
    public int[] LIZLLL;
    public int[] LJ;
    public int LJI;
    public final boolean LIZJ = true;
    public int LJFF = -1;

    public C1017910cUE(RecyclerView recyclerView, InterfaceC1017920cUF interfaceC1017920cUF) {
        this.LIZ = recyclerView;
        this.LIZIZ = interfaceC1017920cUF;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onFling(int r9, int r10) {
        /*
            r8 = this;
            boolean r0 = r8.LIZJ
            r2 = 0
            if (r0 == 0) goto L5d
            androidx.recyclerview.widget.RecyclerView r0 = r8.LIZ
            androidx.recyclerview.widget.RecyclerView$LayoutManager r4 = r0.getLayoutManager()
            boolean r0 = r4 instanceof androidx.recyclerview.widget.GridLayoutManager
            r5 = 1
            r3 = -1
            if (r0 == 0) goto L67
            r1 = r4
            androidx.recyclerview.widget.GridLayoutManager r1 = (androidx.recyclerview.widget.GridLayoutManager) r1
            int r7 = r1.findFirstVisibleItemPosition()
            int r6 = r1.findLastVisibleItemPosition()
            int r0 = r8.LJFF
            if (r0 != r3) goto L26
            int r0 = r1.getSpanCount()
            r8.LJFF = r0
        L26:
            int r0 = r4.getChildCount()
            int r5 = r4.getItemCount()
            if (r0 <= 0) goto L5d
            android.view.View r0 = r4.findViewByPosition(r7)
            if (r0 == 0) goto L5d
            int r1 = r0.getHeight()
            if (r1 == 0) goto L5d
            int r0 = r8.LJFF
            if (r0 != r3) goto L5e
            int r0 = r8.LJI
            if (r0 <= 0) goto L46
            if (r0 <= r5) goto L49
        L46:
            r0 = 2
            r8.LJI = r0
        L49:
            int r10 = r10 / r1
            int r10 = r10 + r6
            int r0 = r8.LJI
            int r5 = r5 - r0
            if (r10 < r5) goto L5d
        L50:
            X.0cUF r0 = r8.LIZIZ
            boolean r0 = r0.hasMore()
            if (r0 == 0) goto Lb6
            X.0cUF r0 = r8.LIZIZ
            r0.preload()
        L5d:
            return r2
        L5e:
            int r5 = r5 / r0
            int r6 = r6 / r0
            int r10 = r10 / r1
            int r10 = r10 + r6
            int r0 = r10 + 3
            if (r0 < r5) goto L5d
            goto L50
        L67:
            boolean r0 = r4 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L77
            r0 = r4
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r7 = r0.findFirstVisibleItemPosition()
            int r6 = r0.findLastVisibleItemPosition()
            goto L26
        L77:
            boolean r0 = r4 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto Lbc
            r1 = r4
            androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r1
            int r0 = r8.LJFF
            if (r0 != r3) goto L88
            int r0 = r1.getSpanCount()
            r8.LJFF = r0
        L88:
            int[] r0 = r8.LIZLLL
            if (r0 != 0) goto L94
            int r0 = r1.getSpanCount()
            int[] r0 = new int[r0]
            r8.LIZLLL = r0
        L94:
            int[] r0 = r8.LJ
            if (r0 != 0) goto La0
            int r0 = r1.getSpanCount()
            int[] r0 = new int[r0]
            r8.LJ = r0
        La0:
            int[] r0 = r8.LIZLLL
            r1.findFirstVisibleItemPositions(r0)
            int[] r0 = r8.LJ
            r1.findLastVisibleItemPositions(r0)
            int[] r0 = r8.LIZLLL
            r7 = r0[r2]
            int[] r1 = r8.LJ
            int r0 = r1.length
            int r0 = r0 - r5
            r6 = r1[r0]
            goto L26
        Lb6:
            X.0cUF r0 = r8.LIZIZ
            r0.handleHasMore(r2)
            return r2
        Lbc:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Unsupported LayoutManager used. Valid ones are LinearLayoutManager, GridLayoutManager and StaggeredGridLayoutManager"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1017910cUE.onFling(int, int):boolean");
    }
}
