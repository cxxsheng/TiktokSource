package X;

import androidx.recyclerview.widget.GridLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261911DYk extends GridLayoutManager.SpanSizeLookup {
    public final AbstractC1328450kZ6 LIZ;
    public final GridLayoutManager LIZIZ;

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        int itemViewType = this.LIZ.getItemViewType(i);
        int spanCount = this.LIZIZ.getSpanCount();
        if (itemViewType != Integer.MIN_VALUE && itemViewType != 10 && itemViewType != 12 && itemViewType != 19 && itemViewType != 21 && itemViewType != 4 && itemViewType != 5) {
            return 1;
        }
        return spanCount;
    }

    public C2261911DYk(AbstractC1328450kZ6 adapter, GridLayoutManager gridLayoutManager) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(gridLayoutManager, "gridLayoutManager");
        this.LIZ = adapter;
        this.LIZIZ = gridLayoutManager;
        setSpanIndexCacheEnabled(true);
    }
}
