package X;

import Y.ASListenerS20S0100000_30;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0oLV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473780oLV<T> {
    public final RecyclerView LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final InterfaceC1473810oLY<T> LIZLLL;
    public List<? extends T> LJ;
    public boolean LJFF;
    public List<? extends T> LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final Set<T> LJIIIZ;

    public final void LIZLLL(final List<? extends T> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LJ = new ArrayList(dataList);
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable(this) { // from class: X.0oLW
            public CallbackRunnable _d_p;
            public final /* synthetic */ C1473780oLV<Object> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                final C1473780oLV<Object> c1473780oLV = this.a;
                if (c1473780oLV.LJFF) {
                    RecyclerView recyclerView = c1473780oLV.LIZ;
                    final List<Object> list = dataList;
                    TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0oLX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1473780oLV.LIZ(list);
                        }
                    });
                } else {
                    c1473780oLV.LIZ(dataList);
                }
                this.a.LJFF = false;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        LIZIZ(r4, r8.get(r4));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<? extends T> r8) {
        /*
            r7 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r7.LIZ
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r6 = r0.findFirstVisibleItemPosition()
            androidx.recyclerview.widget.RecyclerView r0 = r7.LIZ
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r5 = r0.findLastVisibleItemPosition()
            if (r6 < 0) goto L61
            int r0 = r8.size()
            if (r5 >= r0) goto L61
            if (r6 > r5) goto L55
            r4 = r6
        L2b:
            java.util.List<? extends T> r0 = r7.LJI
            java.util.Iterator r3 = r0.iterator()
        L31:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r2 = r3.next()
            X.0oLY<T> r1 = r7.LIZLLL
            java.lang.Object r0 = r8.get(r4)
            boolean r0 = r1.LIZIZ(r0, r2)
            if (r0 == 0) goto L31
            if (r2 != 0) goto L50
        L49:
            java.lang.Object r0 = r8.get(r4)
            r7.LIZIZ(r4, r0)
        L50:
            if (r4 == r5) goto L55
            int r4 = r4 + 1
            goto L2b
        L55:
            int r0 = r5 + 1
            java.util.List r0 = r8.subList(r6, r0)
            r7.LJI = r0
            r7.LJII = r6
            r7.LJIIIIZZ = r5
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1473780oLV.LIZ(java.util.List):void");
    }

    public final void LIZJ(int i) {
        int i2;
        List<? extends T> list = this.LJ;
        if (list != null) {
            RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            RecyclerView.LayoutManager layoutManager2 = this.LIZ.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition >= 0) {
                ArrayList arrayList = (ArrayList) list;
                if (iFindLastVisibleItemPosition < arrayList.size()) {
                    if (i > 0) {
                        int i3 = this.LJIIIIZZ;
                        if (i3 >= 0 && (i2 = i3 + 1) <= iFindLastVisibleItemPosition) {
                            while (true) {
                                LIZIZ(i2, arrayList.get(i2));
                                if (i2 == iFindLastVisibleItemPosition) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else if (i < 0 && this.LJII <= arrayList.size()) {
                        int i4 = this.LJII;
                        for (int i5 = iFindFirstVisibleItemPosition; i5 < i4; i5++) {
                            LIZIZ(i5, arrayList.get(i5));
                        }
                    }
                    this.LJI = arrayList.subList(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition + 1);
                    this.LJII = iFindFirstVisibleItemPosition;
                    this.LJIIIIZZ = iFindLastVisibleItemPosition;
                }
            }
        }
    }

    public final void LIZIZ(int i, Object obj) {
        boolean zContains = this.LJIIIZ.contains(obj);
        if (this.LIZJ == 2) {
            if (!zContains) {
                this.LIZLLL.LIZ(i, obj);
            } else {
                return;
            }
        } else {
            this.LIZLLL.LIZ(i, obj);
            if (zContains) {
                return;
            }
        }
        this.LJIIIZ.add(obj);
    }

    public C1473780oLV(RecyclerView recyclerView, int i, int i2, InterfaceC1473810oLY<T> callback) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = recyclerView;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = callback;
        this.LJFF = true;
        this.LJI = new ArrayList();
        this.LJII = -1;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = new LinkedHashSet();
        recyclerView.addOnScrollListener(new ASListenerS20S0100000_30(this, 7));
    }
}
