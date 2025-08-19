package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.searchsimilar.view.SimilarProductFeedbackView;
import com.bytedance.android.shopping.searchsimilar.viewholder.SimilarProductCardVH;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DKJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DKJ extends AbstractC342640DOp {

    /* renamed from: t, reason: collision with root package name */
    public final SimilarProductVM f1507t;
    public final RecyclerView u;
    public String v;
    public final List<C0DE8> w;
    public final Set<String> x;

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.w).size();
    }

    public C0DKJ(SimilarProductVM vm, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.f1507t = vm;
        this.u = recyclerView;
        this.v = "";
        this.w = new ArrayList();
        this.x = new LinkedHashSet();
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new SimilarProductCardVH(new C341290DJk(context), this.u, this, this.x);
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        SimilarProductCardVH similarProductCardVH;
        C341290DJk c341290DJk;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof SimilarProductCardVH) && (similarProductCardVH = (SimilarProductCardVH) holder) != null) {
            C0DE8 c0de8 = (C0DE8) CollectionsKt___CollectionsKt.getOrNull(this.w, i);
            SimilarProductVM vm = this.f1507t;
            Integer numValueOf = Integer.valueOf(i);
            Intrinsics.checkNotNullParameter(vm, "vm");
            View view = similarProductCardVH.itemView;
            if ((view instanceof C341290DJk) && (c341290DJk = (C341290DJk) view) != null) {
                c341290DJk.LIZ(c0de8, vm, numValueOf, similarProductCardVH.a, similarProductCardVH.b, similarProductCardVH.d);
            }
        }
        if (this.f1507t.o) {
            C0DOI.LJFF(this.v).LJII();
            this.f1507t.o = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        C341290DJk c341290DJk;
        SimilarProductFeedbackView similarProductFeedbackView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.contains(1)) {
            if (holder instanceof SimilarProductCardVH) {
                View view = holder.itemView;
                if ((view instanceof C341290DJk) && (c341290DJk = (C341290DJk) view) != null && (similarProductFeedbackView = c341290DJk.h) != null) {
                    similarProductFeedbackView.LIZIZ(c341290DJk, false);
                    return;
                }
                return;
            }
            return;
        }
        super.onBindViewHolder(holder, i);
    }
}
