package X;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nyd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC615680Nyd extends C0NUU<AbstractC615760Nyl, RecyclerView.ViewHolder> {
    public static final C615700Nyf f = new DiffUtil.ItemCallback<AbstractC615760Nyl>() { // from class: X.0Nyf
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(AbstractC615760Nyl oldItem, AbstractC615760Nyl newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (oldItem == newItem) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(AbstractC615760Nyl abstractC615760Nyl, AbstractC615760Nyl abstractC615760Nyl2) {
            AbstractC615760Nyl oldItem = abstractC615760Nyl;
            AbstractC615760Nyl newItem = abstractC615760Nyl2;
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if ((oldItem instanceof C615750Nyk) && (newItem instanceof C615750Nyk)) {
                C615750Nyk c615750Nyk = (C615750Nyk) oldItem;
                if (AnchorV3ParamKt.isNotNullOrEmpty(c615750Nyk.LIZIZ.getItemId())) {
                    C615750Nyk c615750Nyk2 = (C615750Nyk) newItem;
                    if (AnchorV3ParamKt.isNotNullOrEmpty(c615750Nyk2.LIZIZ.getItemId()) && Intrinsics.areEqual(c615750Nyk.LIZIZ.getItemId(), c615750Nyk2.LIZIZ.getItemId())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };
    public final QLiveData<LoadStatus> c;
    public final LifecycleOwner d;
    public int e;

    public abstract void LLLLLJIL();

    public abstract RecyclerView.ViewHolder LLLLLJLJLL(ViewGroup viewGroup);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // X.C0NUU
    public final int getBasicItemViewType(int i) {
        ShopFeedItemType shopFeedItemType;
        AbstractC615760Nyl item = getItem(i);
        if (item != null && (shopFeedItemType = item.LIZ) != null) {
            return shopFeedItemType.getTypeValue();
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC615680Nyd(QLiveData<LoadStatus> loadStatus, LifecycleOwner lifecycleOwner) {
        super(f);
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.c = loadStatus;
        this.d = lifecycleOwner;
        setHasStableIds(true);
        LLLLLJIL();
        if (true != this.b) {
            this.b = true;
        }
    }

    @Override // X.C0NUU
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        C615750Nyk c615750Nyk;
        AbstractC615770Nym abstractC615770Nym;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AbstractC615760Nyl item = getItem(i);
        if (item != null && (item instanceof C615750Nyk) && (c615750Nyk = (C615750Nyk) item) != null && (holder instanceof AbstractC615770Nym) && (abstractC615770Nym = (AbstractC615770Nym) holder) != null) {
            abstractC615770Nym.h2(c615750Nyk, i, this.e);
        }
    }

    @Override // X.C0NUU
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == ShopFeedItemType.LYNX_CARD.getTypeValue()) {
            return LLLLLJLJLL(parent);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unexpected viewType: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
