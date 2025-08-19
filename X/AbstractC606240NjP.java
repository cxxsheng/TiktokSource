package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC606240NjP<R extends RecyclerView> extends RecyclerView.OnScrollListener {
    public final int a = RangesKt___RangesKt.coerceAtLeast(10, 1);
    public boolean b;
    public boolean c;

    public abstract int LLJJIJIL(R r);

    public abstract void LLJJJIL();

    public abstract void LLJJJJ();

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (!this.b && !this.c) {
            int iLLJJIJIL = LLJJIJIL(recyclerView);
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null && iLLJJIJIL >= layoutManager.getItemCount() - this.a) {
                this.b = true;
                LLJJJIL();
                if (!this.c) {
                    if (i == 0 && i2 == 0 && recyclerView.getScrollState() == 0) {
                        return;
                    }
                    LLJJJJ();
                }
            }
        }
    }
}
