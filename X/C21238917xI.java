package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17xI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21238917xI extends RecyclerView.OnScrollListener {
    public final LinearLayoutManager a;
    public final InterfaceC21239017xJ b;

    public C21238917xI(LinearLayoutManager layoutManager, InterfaceC21239017xJ loadMoreSubject) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(loadMoreSubject, "loadMoreSubject");
        this.a = layoutManager;
        this.b = loadMoreSubject;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i2 >= 0 && !this.b.isLoading()) {
            if (this.a.findLastCompletelyVisibleItemPosition() >= (this.a.getItemCount() - 1) - this.b.LIZ()) {
                this.b.onLoadMore();
            }
        }
    }
}
