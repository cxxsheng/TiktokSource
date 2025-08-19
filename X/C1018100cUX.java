package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cUX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1018100cUX<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1018110cUY<List<T>> a = new C1018110cUY<>();
    public final List<T> b = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public final void LLLLIL(AbstractC1018040cUR delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a.LIZIZ(delegate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.LIZLLL(i, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1018110cUY<List<T>> c1018110cUY = this.a;
        c1018110cUY.getClass();
        if (c1018110cUY.LIZJ(holder.getItemViewType()) != null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No delegate found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(holder.getAdapterPosition());
        sb.append(" for viewType = ");
        sb.append(holder.getItemViewType());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1018110cUY<List<T>> c1018110cUY = this.a;
        c1018110cUY.getClass();
        if (c1018110cUY.LIZJ(holder.getItemViewType()) != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No delegate found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(holder.getAdapterPosition());
        sb.append(" for viewType = ");
        sb.append(holder.getItemViewType());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1018110cUY<List<T>> c1018110cUY = this.a;
        c1018110cUY.getClass();
        if (c1018110cUY.LIZJ(holder.getItemViewType()) != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No delegate found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(holder.getAdapterPosition());
        sb.append(" for viewType = ");
        sb.append(holder.getItemViewType());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1018110cUY<List<T>> c1018110cUY = this.a;
        c1018110cUY.getClass();
        if (c1018110cUY.LIZJ(holder.getItemViewType()) != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No delegate found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(holder.getAdapterPosition());
        sb.append(" for viewType = ");
        sb.append(holder.getItemViewType());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.a.LJ(i, holder, this.b, C1018110cUY.LIZIZ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView.ViewHolder viewHolderLJFF = this.a.LJFF(parent, i);
        Intrinsics.checkNotNullExpressionValue(viewHolderLJFF, "onCreateViewHolder(...)");
        return viewHolderLJFF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.a.LJ(i, holder, this.b, payloads);
    }
}
