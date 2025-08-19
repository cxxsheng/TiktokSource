package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c6B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003000c6B extends RecyclerView.Adapter<C1003010c6C> {
    public final List<AbsElement<?>> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewAttachedToWindow ");
        sb.append(((AbsElement) ((ArrayList) this.a).get(holder.getItemViewType())).LJFF());
        StringBuilderCache.release(sb);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewDetachedFromWindow ");
        sb.append(((AbsElement) ((ArrayList) this.a).get(holder.getItemViewType())).LJFF());
        StringBuilderCache.release(sb);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder ");
        sb.append(i);
        StringBuilderCache.release(sb);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Exception {
        Intrinsics.checkNotNullParameter(parent, "parent");
        AbsElement absElement = (AbsElement) ((ArrayList) this.a).get(i);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final View viewLIZJ = absElement.LIZJ(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateViewHolder ");
        sb.append(i);
        sb.append(" id ");
        sb.append(((AbsElement) ((ArrayList) this.a).get(i)).LJFF());
        StringBuilderCache.release(sb);
        return new RecyclerView.ViewHolder(viewLIZJ) { // from class: X.0c6C
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewLIZJ);
                Intrinsics.checkNotNullParameter(viewLIZJ, "view");
            }
        };
    }
}
