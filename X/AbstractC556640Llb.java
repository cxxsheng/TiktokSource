package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Llb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC556640Llb<VH extends RecyclerView.ViewHolder> extends BaseAdapter<Aweme> implements InterfaceC556620LlZ {
    public InterfaceC556660Lld x;

    public abstract void LLLLZIL(int i, RecyclerView.ViewHolder viewHolder);

    public abstract RecyclerView.ViewHolder LLLLZLL(int i, ViewGroup viewGroup);

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i < 0) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        List<T> list = this.mItems;
        if (list == 0) {
            return 0;
        }
        return list.size();
    }

    @Override // X.InterfaceC556620LlZ
    public final void LLLILZ(C557370Lmm preloader) {
        Intrinsics.checkNotNullParameter(preloader, "preloader");
        this.x = preloader;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        InterfaceC556660Lld interfaceC556660Lld = this.x;
        if (interfaceC556660Lld != null) {
            interfaceC556660Lld.LIZ(holder);
        }
        holder.getItemViewType();
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder.getItemViewType() != 0) {
            holder.getItemViewType();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) != Integer.MAX_VALUE) {
            if (viewHolder == null) {
                viewHolder = null;
            }
            LLLLZIL(i, viewHolder);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (Integer.MAX_VALUE != i) {
            return LLLLZLL(i, parent);
        }
        Intrinsics.checkNotNull(null);
        new RecyclerView.ViewHolder() { // from class: X.0Llc
            {
                Intrinsics.checkNotNullParameter(null, "itemView");
            }
        };
        throw null;
    }
}
