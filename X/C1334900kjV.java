package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailAndInflaterSwitch;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMaterialCardViewHolder;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334900kjV extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1075010dyK<TrendsDetailActivityPageData> a;
    public List<C1334860kjR> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C1334900kjV(C1075010dyK<TrendsDetailActivityPageData> vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.a = vhContext;
        this.b = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        AbstractC1078560e43 abstractC1078560e43;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof TrendsDetailBaseViewHolder) && (abstractC1078560e43 = (AbstractC1078560e43) holder) != null) {
            abstractC1078560e43.LIZIZ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        AbstractC1078560e43 abstractC1078560e43;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof TrendsDetailBaseViewHolder) && (abstractC1078560e43 = (AbstractC1078560e43) holder) != null) {
            abstractC1078560e43.detach();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        AbstractC1078560e43 abstractC1078560e43;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof TrendsDetailBaseViewHolder) && (abstractC1078560e43 = (AbstractC1078560e43) holder) != null) {
            abstractC1078560e43.unbind();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Object orNull;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof TrendsDetailMaterialCardViewHolder) && (orNull = CollectionsKt___CollectionsKt.getOrNull(this.b, i)) != null) {
            ((AbstractC1078560e43) holder).bind(orNull, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C1332480kfb.LIZ.LIZLLL()) {
            viewLIZ = C1334910kjW.LIZ(TrendsDetailAndInflaterSwitch.LIZ(), parent.getContext(), R.layout.__res_0x7f0d1e9c, parent);
        } else if (C1334870kjS.LIZ()) {
            viewLIZ = C1334910kjW.LIZ(TrendsDetailAndInflaterSwitch.LIZ(), parent.getContext(), R.layout.__res_0x7f0d1e9e, parent);
        } else {
            viewLIZ = C1334910kjW.LIZ(TrendsDetailAndInflaterSwitch.LIZ(), parent.getContext(), R.layout.__res_0x7f0d1e9d, parent);
        }
        return new TrendsDetailMaterialCardViewHolder(viewLIZ, this.a);
    }
}
