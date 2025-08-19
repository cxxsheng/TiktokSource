package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.180k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212567180k extends RecyclerView.ItemDecoration implements InterfaceC212568180l {
    public final InterfaceC212570180n a;
    public final Function0<Boolean> b;
    public final Function0<Boolean> c;
    public final Function0<Boolean> d;
    public final Function0<Boolean> e;

    @Override // X.InterfaceC212568180l
    public final RecyclerView.ItemDecoration LIZJ() {
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            if (childAdapterPosition != 0 || !this.b.invoke().booleanValue() || !this.c.invoke().booleanValue()) {
                if (childAdapterPosition != itemCount - 1 || !this.d.invoke().booleanValue() || !this.e.invoke().booleanValue()) {
                    this.a.LIZJ().getItemOffsets(outRect, view, parent, state);
                }
            }
        }
    }

    public C212567180k(InterfaceC212570180n delegate, Function0<Boolean> enableHeader, Function0<Boolean> headerFullSpan, Function0<Boolean> enableFooter, Function0<Boolean> footerFullSpan) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(enableHeader, "enableHeader");
        Intrinsics.checkNotNullParameter(headerFullSpan, "headerFullSpan");
        Intrinsics.checkNotNullParameter(enableFooter, "enableFooter");
        Intrinsics.checkNotNullParameter(footerFullSpan, "footerFullSpan");
        this.a = delegate;
        this.b = enableHeader;
        this.c = headerFullSpan;
        this.d = enableFooter;
        this.e = footerFullSpan;
    }
}
