package X;

import Y.AObjectS337S0200000_29;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0lZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1367260lZh<T> extends AbstractC1367010lZI {

    /* renamed from: m, reason: collision with root package name */
    public List<T> f3277m;
    public int n;

    public List<T> getData() {
        return this.f3277m;
    }

    public AbstractC1367260lZh() {
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0lZg
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                AbstractC1367260lZh abstractC1367260lZh = this.LIZ;
                abstractC1367260lZh.n = abstractC1367260lZh.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                AbstractC1367260lZh abstractC1367260lZh = this.LIZ;
                abstractC1367260lZh.n = abstractC1367260lZh.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                AbstractC1367260lZh abstractC1367260lZh = this.LIZ;
                abstractC1367260lZh.n = abstractC1367260lZh.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                AbstractC1367260lZh abstractC1367260lZh = this.LIZ;
                abstractC1367260lZh.n = abstractC1367260lZh.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                AbstractC1367260lZh abstractC1367260lZh = this.LIZ;
                abstractC1367260lZh.n = abstractC1367260lZh.getItemCount();
            }
        });
    }

    @Override // X.AbstractC1367000lZH
    public int getBasicItemCount() {
        List<T> list = this.f3277m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setData(List<T> list) {
        AObjectS337S0200000_29 aObjectS337S0200000_29 = new AObjectS337S0200000_29(this, list, 0);
        TransmitHandler transmitHandler = ThreadExtensionKt.LIZ;
        ThreadExtensionKt.LIZLLL(0L, aObjectS337S0200000_29);
    }

    public final void addData(List<T> list) {
        if (C676810QZw.LIZ(list)) {
            return;
        }
        if (this.f3277m == null) {
            this.f3277m = new ArrayList();
        }
        this.f3277m.addAll(list);
        notifyDataSetChanged();
    }

    @Override // X.AbstractC1367000lZH
    public void onShowFooterChanged(boolean z) {
        if (z) {
            notifyItemInserted(getItemCount() - 1);
        } else {
            notifyItemRemoved(getItemCount());
        }
        this.n = getItemCount();
    }

    public void LLLLLIL(List<T> list) {
        this.f3277m = list;
        if (this.a) {
            notifyItemRangeInserted(this.n - 1, getItemCount() - this.n);
            notifyItemChanged(getItemCount() - 1);
        } else {
            notifyItemRangeInserted(this.n, getItemCount() - this.n);
        }
    }
}
