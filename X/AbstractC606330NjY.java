package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.window.shop.widget.ECShopRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC606330NjY<R extends RecyclerView> extends RecyclerView.OnScrollListener {
    public final Function1<Integer, Unit> a;
    public final Function1<Boolean, Unit> b;
    public int c;

    public final void LLJJIJIL(int i) {
        boolean z;
        int i2 = this.c;
        if (i2 <= 0) {
            return;
        }
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        this.b.invoke(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC606330NjY(Function1<? super Integer, Unit> onStateChanged, Function1<? super Boolean, Unit> onUpdated) {
        Intrinsics.checkNotNullParameter(onStateChanged, "onStateChanged");
        Intrinsics.checkNotNullParameter(onUpdated, "onUpdated");
        this.a = onStateChanged;
        this.b = onUpdated;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        this.a.invoke(Integer.valueOf(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ECShopRecyclerView eCShopRecyclerView = (ECShopRecyclerView) recyclerView;
        int iLJJ = eCShopRecyclerView.LJJ();
        Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type com.bytedance.android.window.shop.widget.ECShopRecyclerView");
        int iLJIJJLI = eCShopRecyclerView.LJIJJLI();
        if (this.c <= 0 && (i3 = (iLJJ - iLJIJJLI) + 1) > 1) {
            this.c = i3;
        }
        LLJJIJIL(iLJIJJLI);
    }
}
