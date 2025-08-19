package X;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.music.v2.widgets.MusicDetailRecyclerView;

/* renamed from: X.0koU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337990koU extends GridLayoutManager.SpanSizeLookup {
    public final /* synthetic */ MusicDetailRecyclerView LIZ;
    public final /* synthetic */ int LIZIZ;

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        RecyclerView.Adapter adapter = this.LIZ.getAdapter();
        if (adapter != null && adapter.getItemViewType(i) == 2) {
            return 1;
        }
        RecyclerView.Adapter adapter2 = this.LIZ.getAdapter();
        if (adapter2 != null && adapter2.getItemViewType(i) == 3) {
            return 1;
        }
        RecyclerView.Adapter adapter3 = this.LIZ.getAdapter();
        if (adapter3 != null && adapter3.getItemViewType(i) == 4) {
            return 1;
        }
        RecyclerView.Adapter adapter4 = this.LIZ.getAdapter();
        if (adapter4 != null && adapter4.getItemViewType(i) == 7) {
            return 1;
        }
        return this.LIZIZ;
    }

    public C1337990koU(MusicDetailRecyclerView musicDetailRecyclerView, int i) {
        this.LIZ = musicDetailRecyclerView;
        this.LIZIZ = i;
    }
}
