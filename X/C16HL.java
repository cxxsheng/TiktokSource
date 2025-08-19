package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* renamed from: X.16HL, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C16HL<T> extends C16HI {
    public List<T> j;

    public C16HL() {
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.16HP
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                C16HL c16hl = this.LIZ;
                c16hl.getItemCount();
                c16hl.getClass();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                C16HL c16hl = this.LIZ;
                c16hl.getItemCount();
                c16hl.getClass();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                C16HL c16hl = this.LIZ;
                c16hl.getItemCount();
                c16hl.getClass();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                C16HL c16hl = this.LIZ;
                c16hl.getItemCount();
                c16hl.getClass();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                C16HL c16hl = this.LIZ;
                c16hl.getItemCount();
                c16hl.getClass();
            }
        });
    }

    @Override // X.C16HJ
    public final int getBasicItemCount() {
        List<T> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final void onShowFooterChanged(boolean z) {
        notifyItemInserted(getItemCount() - 1);
        getItemCount();
    }
}
