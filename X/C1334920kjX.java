package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailAndInflaterSwitch;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailHeadPresenter;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMusicCardViewHolder;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kjX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334920kjX extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1075010dyK<TrendsDetailActivityPageData> a;
    public final TrendsDetailHeadPresenter b;
    public List<C1334990kje> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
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

    public C1334920kjX(C1075010dyK<TrendsDetailActivityPageData> vhContext, TrendsDetailHeadPresenter trendsDetailHeadPresenter) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.a = vhContext;
        this.b = trendsDetailHeadPresenter;
        this.c = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Object orNull;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof TrendsDetailMusicCardViewHolder) && (orNull = CollectionsKt___CollectionsKt.getOrNull(this.c, i)) != null) {
            ((AbstractC1078560e43) holder).bind(orNull, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C1334870kjS.LIZ()) {
            i2 = R.layout.__res_0x7f0d1ea0;
        } else {
            i2 = R.layout.__res_0x7f0d1e9f;
        }
        return new TrendsDetailMusicCardViewHolder(C1334910kjW.LIZ(TrendsDetailAndInflaterSwitch.LIZ(), parent.getContext(), i2, parent), this.a, this.b);
    }
}
