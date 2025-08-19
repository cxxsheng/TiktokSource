package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;

/* renamed from: X.0keZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1331840keZ<DATA> extends BaseAdapter<DATA> {
    public static int A = 10000;
    public View x;
    public int y;
    public GridLayoutManager.SpanSizeLookup z;

    public void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
    }

    public RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup) {
        return null;
    }

    public AbstractC1331840keZ() {
        this(false);
    }

    public final boolean LLLLZIL() {
        if (this.x != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemCount() {
        int i;
        if (this.x == null) {
            i = 0;
        } else {
            i = 1;
        }
        return super.getBasicItemCount() + i;
    }

    public final void LLLLZLLLI() {
        if (this.x != null) {
            A++;
            this.x = null;
            notifyItemRemoved(0);
        }
    }

    public final void LLLZ(View view) {
        if (view == null) {
            return;
        }
        this.x = view;
        notifyItemInserted(0);
    }

    public AbstractC1331840keZ(boolean z) {
        super(z);
        this.y = -1;
        this.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.0kea
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                if (i == 0 && this.LIZ.getBasicItemViewType(i) == AbstractC1331840keZ.A) {
                    int i2 = this.LIZ.y;
                    if (i2 > 0) {
                        return i2;
                    }
                    return 2;
                }
                GridLayoutManager.SpanSizeLookup spanSizeLookup = this.LIZ.z;
                if (spanSizeLookup != null) {
                    return spanSizeLookup.getSpanSize(i);
                }
                return 1;
            }
        };
        LLLLLJIL(R.string.__res_0x7f11226e);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemViewType(int i) {
        if (this.x == null) {
            return 0;
        }
        if (i == 0) {
            return A;
        }
        if (!this.mShowFooter || i != getItemCount() - 1) {
            return 0;
        }
        return 20000;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        if (this.x != null && i == A) {
            final View view = this.x;
            return new RecyclerView.ViewHolder(view) { // from class: X.0keb
            };
        }
        return LLLLZLLIL(i, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 0) {
            if (this.x != null && i != 0) {
                i--;
            }
            LLLLZLL(i, viewHolder);
            return;
        }
        if (getItemViewType(i) != 20000 || !(viewHolder instanceof C1334180kiL)) {
            return;
        }
        ((C1334180kiL) viewHolder).bind();
    }
}
