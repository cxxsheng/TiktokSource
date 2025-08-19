package X;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.14Jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20287514Jq extends GridLayoutManager.SpanSizeLookup {
    public RecyclerView LIZ;
    public GridLayoutManager LIZIZ;
    public GridLayoutManager.SpanSizeLookup LIZJ;

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        if (i < this.LIZ.getAdapter().getItemCount() - 1) {
            return this.LIZJ.getSpanSize(i);
        }
        return this.LIZIZ.getSpanCount();
    }
}
