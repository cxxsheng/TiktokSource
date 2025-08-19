package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.interest.card.SearchInterestFilterCard;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0h3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193730h3o extends RecyclerView.AdapterDataObserver {
    public final /* synthetic */ SearchInterestFilterCard LIZ;

    public C1193730h3o(SearchInterestFilterCard searchInterestFilterCard) {
        this.LIZ = searchInterestFilterCard;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeInserted(int i, int i2) {
        C898510Z6o c898510Z6oLJJZZI;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        super.onItemRangeInserted(i, i2);
        if (this.LIZ.getBindPosition() + 1 == i && (c898510Z6oLJJZZI = this.LIZ.LJJZZI()) != null && c898510Z6oLJJZZI.getFlatList() != null && (recyclerView = this.LIZ.A) != null && (adapter = recyclerView.getAdapter()) != null) {
            C898510Z6o c898510Z6oLJJZZI2 = this.LIZ.LJJZZI();
            Intrinsics.checkNotNull(c898510Z6oLJJZZI2);
            adapter.notifyItemRangeChanged(i, RangesKt___RangesKt.coerceAtMost(i2 + 1, c898510Z6oLJJZZI2.getFlatList().size() - i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeRemoved(int i, int i2) {
        C898510Z6o c898510Z6oLJJZZI;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        super.onItemRangeRemoved(i, i2);
        if (this.LIZ.getBindPosition() + 1 == i && (c898510Z6oLJJZZI = this.LIZ.LJJZZI()) != null && c898510Z6oLJJZZI.getFlatList() != null && (recyclerView = this.LIZ.A) != null && (adapter = recyclerView.getAdapter()) != null) {
            C898510Z6o c898510Z6oLJJZZI2 = this.LIZ.LJJZZI();
            Intrinsics.checkNotNull(c898510Z6oLJJZZI2);
            adapter.notifyItemRangeChanged(i, RangesKt___RangesKt.coerceAtMost(i2 + 1, c898510Z6oLJJZZI2.getFlatList().size() - i));
        }
    }
}
