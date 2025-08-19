package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.jedi.ext.adapter.multitype.GenericViewHolderFactoryManagerOwner;
import com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DW0, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DW0<VH extends MultiTypeViewHolder<?>, M extends ViewHolderFactoryManager<VH>> extends AbstractC342640DOp implements GenericViewHolderFactoryManagerOwner<VH, M> {

    /* renamed from: t, reason: collision with root package name */
    public View f1519t;

    public abstract Object LLLLLJLJLL(int i, boolean z);

    public abstract void LLLLLL(ViewHolderFactoryRegistry<VH> viewHolderFactoryRegistry);

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    static {
        new Object() { // from class: X.0CRH
        };
    }

    public final int LLLLLJIL() {
        if (this.f1519t == null) {
            return 0;
        }
        return 1;
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public int getBasicItemViewType(int i) {
        if (i < LLLLLJIL()) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return 0;
    }

    @Override // X.AbstractC342640DOp, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        getManager().onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        getManager().onDetachedFromRecyclerView(recyclerView);
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == Integer.MAX_VALUE) {
            final View view = this.f1519t;
            Intrinsics.checkNotNull(view);
            return new MultiTypeViewHolder<Unit>(view) { // from class: X.0DW6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(view);
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
                public final void bind(Unit item, int i2) {
                    Intrinsics.checkNotNullParameter(item, "item");
                }
            };
        }
        return getManager().createViewHolder(parent, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            getManager().bindViewHolder((MultiTypeViewHolder) holder, LLLLLJLJLL(i, true), i - LLLLLJIL(), payloads);
        }
    }
}
