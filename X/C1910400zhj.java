package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.adapter.DitoViewHolderFactory;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zhj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910400zhj extends RecyclerView.Adapter<AbstractC1910420zhl> {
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
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractC1910420zhl holder = (AbstractC1910420zhl) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        BaseDitoView baseDitoView = holder.b;
        if ((baseDitoView instanceof BaseDitoView) && baseDitoView != null) {
            baseDitoView.LJJJI();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!this.b && !(holder instanceof C1910440zhn)) {
            ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
            if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
                layoutParams.setFullSpan(true);
            }
            holder.itemView.requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int iIntValue;
        C1910390zhi c1910390zhi = this.a.h;
        BaseDitoModel baseDitoModel = (BaseDitoModel) ((ArrayList) this.c).get(i);
        int iIntValue2 = 0;
        if (baseDitoModel == null) {
            c1910390zhi.getClass();
            return 0;
        }
        DitoViewHolderFactory ditoViewHolderFactory = c1910390zhi.LIZJ;
        ditoViewHolderFactory.getClass();
        DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
        if (ditoNode != null) {
            if (ditoNode.getMultiColumn()) {
                Pair pair = (Pair) ((LinkedHashMap) ditoViewHolderFactory.LIZ).get("list");
                if (pair != null) {
                    iIntValue = ((Number) pair.getFirst()).intValue();
                } else {
                    return -1;
                }
            } else {
                Pair pair2 = (Pair) ((LinkedHashMap) ditoViewHolderFactory.LIZ).get("default");
                if (pair2 != null) {
                    iIntValue = ((Number) pair2.getFirst()).intValue();
                } else {
                    return -1;
                }
            }
            String strLJFF = baseDitoModel.LJFF();
            if (!ditoViewHolderFactory.LIZJ.containsKey(strLJFF)) {
                Map<String, Integer> map = ditoViewHolderFactory.LIZJ;
                int i2 = ditoViewHolderFactory.LIZLLL;
                ditoViewHolderFactory.LIZLLL = i2 + 1;
                map.put(strLJFF, Integer.valueOf(i2));
            }
            Integer num = (Integer) ((LinkedHashMap) ditoViewHolderFactory.LIZJ).get(strLJFF);
            if (num != null) {
                iIntValue2 = num.intValue();
            }
            int i3 = (1073741823 & iIntValue2) | ((-1073741824) & iIntValue);
            baseDitoModel.LJIIIIZZ(i3);
            return i3;
        }
        return -1;
    }

    public C1910400zhj(DitoViewModel viewModel, boolean z) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = z;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Function2 function2;
        RecyclerView.ViewHolder viewHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1910390zhi c1910390zhi = this.a.h;
        c1910390zhi.getClass();
        DitoViewHolderFactory ditoViewHolderFactory = c1910390zhi.LIZJ;
        DitoViewModel viewModel = c1910390zhi.LIZ;
        ditoViewHolderFactory.getClass();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Pair pair = (Pair) ((LinkedHashMap) ditoViewHolderFactory.LIZ).get(((LinkedHashMap) ditoViewHolderFactory.LIZIZ).get(Integer.valueOf(i & (-1073741824))));
        if (pair == null || (function2 = (Function2) pair.getSecond()) == null || (viewHolder = (RecyclerView.ViewHolder) function2.invoke(parent, viewModel)) == null) {
            int i2 = C1910430zhm.d;
            return C1910410zhk.LIZ(parent, this.a);
        }
        return viewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c A[PHI: r1
      0x009c: PHI (r1v6 com.bytedance.locallife.dito.core.BaseDitoView<?>) = (r1v5 com.bytedance.locallife.dito.core.BaseDitoView<?>), (r1v9 com.bytedance.locallife.dito.core.BaseDitoView<?>) binds: [B:33:0x009a, B:38:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r12, int r13) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1910400zhj.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
