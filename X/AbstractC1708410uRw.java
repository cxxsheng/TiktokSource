package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.split.mv_lib.BaseHiddenSupportAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1708410uRw<T> extends BaseHiddenSupportAdapter<AbstractViewOnClickListenerC1702500uIP<T>> {
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        throw null;
    }

    public void LLLLJI(AbstractViewOnClickListenerC1702500uIP<T> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.onAttachedToWindow();
    }

    public void LLLLL(AbstractViewOnClickListenerC1702500uIP<T> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.onDetachedFromWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractViewOnClickListenerC1702500uIP holder = (AbstractViewOnClickListenerC1702500uIP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.unbind();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }
}
