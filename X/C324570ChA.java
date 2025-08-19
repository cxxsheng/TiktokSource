package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterListener;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter;
import com.bytedance.android.ecom.arch.slice.adapter.SlcAdapterHelper;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ChA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324570ChA extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ISlcRecyclerAdapter {
    public final List<ISlice> a = new ArrayList();
    public List<? extends ISlice> b = CollectionsKt__CollectionsKt.emptyList();
    public final SlcContext c;

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter
    public final List<ISlice> getFlattenList() {
        return this.b;
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter
    public final SlcAdapterHelper getAdapterHelper() {
        return this.c.getAdapterHelper();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter
    public final void addAdapterLifecycleListener(ISlcAdapterListener iSlcAdapterListener) {
        ISlcRecyclerAdapter.DefaultImpls.addAdapterLifecycleListener(this, iSlcAdapterListener);
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter
    public final void removeAdapterLifecycleListener(ISlcAdapterListener iSlcAdapterListener) {
        ISlcRecyclerAdapter.DefaultImpls.removeAdapterLifecycleListener(this, iSlcAdapterListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
        getAdapterHelper().recycleViewHolder(viewHolder);
    }

    public C324570ChA(SlcContext slcContext) {
        this.c = slcContext;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return getAdapterHelper().getViewType(this.b.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        getAdapterHelper().LIZ(viewHolder, this.b.get(i), i, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        RecyclerView.ViewHolder viewHolderCreateViewHolder = getAdapterHelper().createViewHolder(this.c, i);
        if (viewHolderCreateViewHolder == null) {
            return new C324410Cgu(this.c);
        }
        return viewHolderCreateViewHolder;
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter
    public final boolean removeSlice(boolean z, Function1<? super ISlice, Boolean> function1) {
        SlcDebug.assertMainThread();
        SlcAdapterHelper.Companion companion = SlcAdapterHelper.Companion;
        List<ISlice> list = this.a;
        companion.getClass();
        boolean zLIZIZ = SlcAdapterHelper.Companion.LIZIZ(list, function1, z);
        if (zLIZIZ) {
            LLLLIL(SlcAdapterHelper.Companion.LIZ(this.a), false);
        }
        return zLIZIZ;
    }

    public final void LLLLIL(final List<? extends ISlice> list, boolean z) {
        final List<? extends ISlice> list2 = this.b;
        this.b = list;
        if (!list2.isEmpty() && !list.isEmpty() && !z) {
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list2, list) { // from class: X.0ChM
                public final List<ISlcAdapterItem> a;
                public final List<ISlcAdapterItem> b;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return this.a.size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = list2;
                    this.b = list;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i, int i2) {
                    return this.a.get(i).areContentsTheSame(this.b.get(i2));
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i, int i2) {
                    return this.a.get(i).areItemsTheSame(this.b.get(i2));
                }
            });
            Intrinsics.checkExpressionValueIsNotNull(diffResultCalculateDiff, "DiffUtil.calculateDiff(\n…          )\n            )");
            diffResultCalculateDiff.dispatchUpdatesTo(this);
            return;
        }
        notifyDataSetChanged();
    }
}
