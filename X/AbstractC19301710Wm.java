package X;

import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import java.util.ArrayList;

/* renamed from: X.10Wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19301710Wm<T> extends BaseAdapter<T> {
    public boolean x;

    public final void LLLLZIL() {
        setData(new ArrayList());
        setShowFooter(true);
        resetLoadMoreState();
        notifyItemChanged(0);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (getBasicItemCount() == 0 && this.x) {
            return 1;
        }
        return super.getItemCount();
    }
}
