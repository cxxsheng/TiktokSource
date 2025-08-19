package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283391EJa extends RecyclerView.OnScrollListener {
    public final LinearLayoutManager a;
    public final Function0<Unit> b;
    public final int c;
    public int d;
    public boolean e;

    public C2283391EJa(LinearLayoutManager layoutManager, Function0<Unit> loadMoreListener) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(loadMoreListener, "loadMoreListener");
        this.a = layoutManager;
        this.b = loadMoreListener;
        this.c = 5;
        this.e = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        int itemCount = this.a.getItemCount();
        int iFindLastVisibleItemPosition = this.a.findLastVisibleItemPosition();
        if (itemCount < this.d) {
            this.d = itemCount;
            if (itemCount == 0) {
                this.e = true;
            }
        }
        if (this.e && itemCount > this.d) {
            this.e = false;
            this.d = itemCount;
        }
        if (!this.e && iFindLastVisibleItemPosition + this.c > itemCount) {
            this.b.invoke();
            this.e = true;
        }
    }
}
