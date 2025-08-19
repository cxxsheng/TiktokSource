package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288080BAt extends RecyclerView.OnScrollListener {
    public final LinearLayoutManager a;
    public final Function0<Unit> b;
    public final Function1<Integer, Unit> c;
    public final Function2<Integer, Integer, Unit> d;
    public int e;
    public int f;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            int itemCount = this.a.getItemCount();
            if (this.f == 0 && this.e == itemCount - 1) {
                this.f = 1;
                this.b.invoke();
            }
        }
        this.c.invoke(Integer.valueOf(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        this.e = this.a.findLastVisibleItemPosition();
        this.d.invoke(Integer.valueOf(this.a.findFirstVisibleItemPosition()), Integer.valueOf(this.e));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C288080BAt(LinearLayoutManager layoutManager, Function0<Unit> loadMore, Function1<? super Integer, Unit> scrollStateChanged, Function2<? super Integer, ? super Integer, Unit> visibleRangeChange) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(loadMore, "loadMore");
        Intrinsics.checkNotNullParameter(scrollStateChanged, "scrollStateChanged");
        Intrinsics.checkNotNullParameter(visibleRangeChange, "visibleRangeChange");
        this.a = layoutManager;
        this.b = loadMore;
        this.c = scrollStateChanged;
        this.d = visibleRangeChange;
    }
}
