package X;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21254017zj extends RecyclerView.OnScrollListener {
    public final GridLayoutManager a;
    public final Function0<Unit> b;
    public int c;
    public int d;

    public C21254017zj(GridLayoutManager layoutManager, Function0<Unit> loadMore) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(loadMore, "loadMore");
        this.a = layoutManager;
        this.b = loadMore;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            int itemCount = this.a.getItemCount();
            if (this.d == 0 && this.c == itemCount - 1) {
                this.d = 1;
                this.b.invoke();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        this.c = this.a.findLastVisibleItemPosition();
    }
}
