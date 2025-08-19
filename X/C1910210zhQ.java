package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.adapter.DitoViewHolderFactory;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zhQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1910210zhQ extends RecyclerView.Adapter<AbstractC1910230zhS> {
    public final DitoViewModel a;
    public final boolean b;
    public final List<BaseDitoModel<?>> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLIL(List<? extends BaseDitoModel<?>> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(dataList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.h.LIZLLL((BaseDitoModel) ((ArrayList) this.c).get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractC1910230zhS holder = (AbstractC1910230zhS) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        BaseDitoView baseDitoView = holder.b;
        if ((baseDitoView instanceof BaseDitoView) && baseDitoView != null) {
            baseDitoView.LJJJJJL();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!this.b && !(holder instanceof C1910250zhU)) {
            ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
            if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
                layoutParams.setFullSpan(true);
            }
            holder.itemView.requestLayout();
        }
    }

    public C1910210zhQ(DitoViewModel viewModel, boolean z) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = z;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLJI, reason: merged with bridge method [inline-methods] */
    public AbstractC1910230zhS onCreateViewHolder(int i, ViewGroup parent) {
        Function2 function2;
        AbstractC1910230zhS abstractC1910230zhS;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1910190zhO c1910190zhO = this.a.h;
        c1910190zhO.getClass();
        DitoViewHolderFactory ditoViewHolderFactory = c1910190zhO.LIZJ;
        DitoViewModel viewModel = c1910190zhO.LIZ;
        ditoViewHolderFactory.getClass();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Pair pair = (Pair) ((LinkedHashMap) ditoViewHolderFactory.LIZ).get(((LinkedHashMap) ditoViewHolderFactory.LIZIZ).get(Integer.valueOf(i & (-1073741824))));
        if (pair == null || (function2 = (Function2) pair.getSecond()) == null || (abstractC1910230zhS = (AbstractC1910230zhS) function2.invoke(parent, viewModel)) == null) {
            int i2 = C1910240zhT.d;
            return C1910220zhR.LIZ(parent, this.a);
        }
        return abstractC1910230zhS;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c A[PHI: r1
      0x009c: PHI (r1v6 com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?>) = 
      (r1v5 com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?>)
      (r1v9 com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?>)
     binds: [B:33:0x009a, B:38:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r12, int r13) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1910210zhQ.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
