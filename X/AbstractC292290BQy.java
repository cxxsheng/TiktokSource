package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC292290BQy extends RecyclerView.OnScrollListener {
    public final Function1<Integer, Unit> a;
    public final Function1<Boolean, Unit> b;
    public int c;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC292290BQy(Function1<? super Integer, Unit> onStateChanged, Function1<? super Boolean, Unit> onUpdated) {
        Intrinsics.checkNotNullParameter(onStateChanged, "onStateChanged");
        Intrinsics.checkNotNullParameter(onUpdated, "onUpdated");
        this.a = onStateChanged;
        this.b = onUpdated;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        this.a.invoke(Integer.valueOf(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        int iFindLastVisibleItemPosition;
        int iFindFirstCompletelyVisibleItemPosition;
        int i3;
        LinearLayoutManager linearLayoutManager2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        boolean z = false;
        if (linearLayoutManager != null) {
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = 0;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null) {
            iFindFirstCompletelyVisibleItemPosition = linearLayoutManager2.findFirstCompletelyVisibleItemPosition();
        } else {
            iFindFirstCompletelyVisibleItemPosition = 0;
        }
        if (this.c <= 0 && (i3 = (iFindLastVisibleItemPosition - iFindFirstCompletelyVisibleItemPosition) + 1) > 1) {
            this.c = i3;
        }
        int i4 = this.c;
        if (i4 > 0) {
            if (iFindFirstCompletelyVisibleItemPosition >= i4) {
                z = true;
            }
            this.b.invoke(Boolean.valueOf(z));
        }
    }
}
