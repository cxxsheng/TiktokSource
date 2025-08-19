package X;

import androidx.paging.PagedList;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NUf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC598900NUf<T, VH extends RecyclerView.ViewHolder> extends C1AJ2<T, VH> {
    public Function1<? super PagedList<T>, Unit> b;

    @Override // X.C1AJ2
    public final void LLLLLIL(PagedList<T> pagedList) {
        this.b = null;
        super.LLLLLIL(pagedList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC598900NUf(DiffUtil.ItemCallback<T> diffCallback) {
        super(diffCallback);
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
    }

    @Override // X.C1AJ2
    public final void LLLLL(PagedList<T> pagedList) {
        Function1<? super PagedList<T>, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(pagedList);
        }
        this.b = null;
    }

    public final void LLLLLILLIL(PagedList<T> pagedList, Function1<? super PagedList<T>, Unit> function1) {
        this.b = function1;
        super.LLLLLIL(pagedList);
    }
}
