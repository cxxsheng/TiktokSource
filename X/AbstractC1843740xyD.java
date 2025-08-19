package X;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1843740xyD<VH extends RecyclerView.ViewHolder, T> extends BaseAdapter<T> implements InterfaceC1843750xyE<T> {
    public final C1843780xyH<T> x;

    public int LLLLZIL() {
        return 0;
    }

    @Override // X.InterfaceC1843750xyE
    public final C1843780xyH<T> getMDiffer() {
        return this.x;
    }

    public final List<T> getCurrentList() {
        List<? extends T> list = this.x.LJ;
        if (list == null) {
            List<T> listEmptyList = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
            return listEmptyList;
        }
        return list;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.x.LIZ() + LLLLZIL();
    }

    public final void LLLLZLL(List<? extends T> list) {
        C1843780xyH<T> c1843780xyH = this.x;
        c1843780xyH.LJ = list;
        c1843780xyH.LIZ.notifyDataSetChanged();
    }

    public AbstractC1843740xyD(Object obj) {
        C1843820xyL config = C1847790y4k.LIZ(new DiffUtil.ItemCallback<T>() { // from class: X.0DZ1
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(T p0, T p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0, p1);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(T p0, T p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0, p1);
            }
        });
        Intrinsics.checkNotNullParameter(config, "config");
        this.x = new C1843780xyH<>(new C0DXD(this, new ALambdaS892S0100000_8(this, (AbstractC1843740xyD<RecyclerView.ViewHolder, Object>) 227)), config);
        this.mShowFooter = false;
    }

    public T getItem(int i) {
        if (i < LLLLZIL() || i >= getItemCount()) {
            return null;
        }
        C1843780xyH<T> c1843780xyH = this.x;
        int iLLLLZIL = i - LLLLZIL();
        List<? extends T> list = c1843780xyH.LJ;
        if (list == null || iLLLLZIL >= list.size() || iLLLLZIL < 0) {
            return null;
        }
        return list.get(iLLLLZIL);
    }

    public final void submitList(List<? extends T> list, Function0<Unit> function0) {
        C1843770xyG.LIZ(this, list, function0);
    }
}
