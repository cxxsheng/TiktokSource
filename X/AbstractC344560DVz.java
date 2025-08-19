package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.jedi.ext.adapter.multitype.GenericViewHolderFactoryManagerOwner;
import com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC344560DVz<VH extends MultiTypeViewHolder<?>, M extends ViewHolderFactoryManager<VH>> extends AbstractC342630DOo implements GenericViewHolderFactoryManagerOwner<VH, M> {
    public abstract void LLLLJI(ViewHolderFactoryRegistry<VH> viewHolderFactoryRegistry);

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // X.AbstractC342630DOo, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        ((C0DW2) this).r.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        ((C0DW2) this).r.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != Integer.MAX_VALUE) {
            return ((C0DW2) this).r.createViewHolder(parent, i);
        }
        Intrinsics.checkNotNull(null);
        new MultiTypeViewHolder<Unit>() { // from class: X.0DW5
            {
                Intrinsics.checkNotNullParameter(null, "view");
            }

            @Override // com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
            public final void bind(Unit item, int i2) {
                Intrinsics.checkNotNullParameter(item, "item");
            }
        };
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (getItemViewType(i) == Integer.MIN_VALUE) {
            super.onBindViewHolder(holder, i, payloads);
        } else {
            if (getItemViewType(i) == Integer.MAX_VALUE) {
                return;
            }
            ((C0DW2) this).r.bindViewHolder((MultiTypeViewHolder) holder, ((C0D66) this).s.getItem(i, true), i, payloads);
        }
    }
}
