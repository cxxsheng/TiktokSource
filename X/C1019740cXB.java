package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cXB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019740cXB extends RecyclerView.OnScrollListener {
    public final RecyclerView a;
    public final InterfaceC1017920cUF b;
    public final int c;
    public int d;
    public boolean e;
    public boolean f;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    static {
        new Object() { // from class: X.0cXD
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLJJIJIL() {
        /*
            r7 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r7.a
            androidx.recyclerview.widget.RecyclerView$LayoutManager r6 = r0.getLayoutManager()
            boolean r5 = r6 instanceof androidx.recyclerview.widget.GridLayoutManager
            r4 = 1
            if (r5 == 0) goto L16
            r0 = r6
            androidx.recyclerview.widget.GridLayoutManager r0 = (androidx.recyclerview.widget.GridLayoutManager) r0
            int r3 = r0.getSpanCount()
        L12:
            r2 = 0
            if (r3 > 0) goto L24
            return r2
        L16:
            boolean r0 = r6 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto L22
            r0 = r6
            androidx.recyclerview.widget.StaggeredGridLayoutManager r0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r0
            int r3 = r0.getSpanCount()
            goto L12
        L22:
            r3 = 1
            goto L12
        L24:
            int r0 = r7.d
            r1 = -1
            if (r1 != r0) goto L33
            if (r5 == 0) goto L38
            androidx.recyclerview.widget.LinearLayoutManager r6 = (androidx.recyclerview.widget.LinearLayoutManager) r6
            int r0 = r6.findLastVisibleItemPosition()
        L31:
            r7.d = r0
        L33:
            int r0 = r7.d
            if (r1 != r0) goto L5b
            return r2
        L38:
            boolean r0 = r6 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L43
            androidx.recyclerview.widget.LinearLayoutManager r6 = (androidx.recyclerview.widget.LinearLayoutManager) r6
            int r0 = r6.findLastVisibleItemPosition()
            goto L31
        L43:
            boolean r0 = r6 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto L59
            int[] r0 = new int[r3]
            androidx.recyclerview.widget.StaggeredGridLayoutManager r6 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r6
            r6.findLastVisibleItemPositions(r0)
            java.lang.Integer r0 = kotlin.collections.ArraysKt.maxOrNull(r0)
            if (r0 == 0) goto L59
            int r0 = r0.intValue()
            goto L31
        L59:
            r0 = -1
            goto L31
        L5b:
            androidx.recyclerview.widget.RecyclerView r0 = r7.a
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
            if (r0 == 0) goto L72
            int r1 = r0.getItemCount()
        L67:
            int r1 = r1 - r4
            int r0 = r7.d
            int r1 = r1 - r0
            int r1 = r1 / r3
            int r0 = r7.c
            if (r1 <= r0) goto L71
            r4 = 0
        L71:
            return r4
        L72:
            r1 = 1
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1019740cXB.LLJJIJIL():boolean");
    }

    public C1019740cXB(RecyclerView recyclerView, InterfaceC1017920cUF loadMoreListener, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(loadMoreListener, "loadMoreListener");
        this.a = recyclerView;
        this.b = loadMoreListener;
        this.c = i;
        this.d = -1;
        recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0cXC
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) {
                RecyclerView.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(view, "view");
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if ((layoutParams2 instanceof RecyclerView.LayoutParams) && (layoutParams = (RecyclerView.LayoutParams) layoutParams2) != null) {
                    C1019740cXB c1019740cXB = this.a;
                    int viewAdapterPosition = layoutParams.getViewAdapterPosition();
                    if (viewAdapterPosition == 0) {
                        c1019740cXB.f = false;
                        c1019740cXB.d = -1;
                    } else {
                        if (!c1019740cXB.e || viewAdapterPosition <= c1019740cXB.d) {
                            return;
                        }
                        c1019740cXB.f = false;
                        c1019740cXB.d = viewAdapterPosition;
                    }
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (z && !this.f) {
            this.f = true;
            try {
                if (LLJJIJIL()) {
                    this.b.hasMore();
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        adapter.getItemCount();
                    }
                    if (this.b.hasMore()) {
                        this.b.preload();
                    } else {
                        this.b.handleHasMore(false);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lis2.onl6", "oscr3", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th, String.valueOf(this.b));
            }
        }
    }
}
