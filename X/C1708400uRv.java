package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import java.util.List;
import kotlin.jvm.internal.ALambdaS123S0201000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708400uRv extends AbstractC1708410uRw<SplitDataEx<?>> {
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractViewOnClickListenerC1702500uIP holder = (AbstractViewOnClickListenerC1702500uIP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LLLLJI(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractViewOnClickListenerC1702500uIP holder = (AbstractViewOnClickListenerC1702500uIP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LLLLL(holder);
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter
    public final void LLLLIL(RecyclerView.ViewHolder vh) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        if (vh instanceof BasicViewHolder) {
            ((BasicViewHolder) vh).Z2();
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        new ALambdaS123S0201000_34(this, parent, i, 6);
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        throw null;
    }
}
