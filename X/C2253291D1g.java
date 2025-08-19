package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253291D1g extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final Function0<C2253301D1h> c;
    public Function0<Integer> d;
    public Function1<? super Integer, ? extends Pair<? extends C1D0J, Integer>> e;
    public final Rect f;

    public C2253291D1g(int i, int i2, Function0 uiConfigProvider) {
        Intrinsics.checkNotNullParameter(uiConfigProvider, "uiConfigProvider");
        this.a = i;
        this.b = i2;
        this.c = uiConfigProvider;
        this.d = new ALambdaS879S0100000_48(this, 560);
        this.f = new Rect();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        boolean z;
        Pair<? extends C1D0J, Integer> pairInvoke;
        C1D0J first;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        boolean z2 = true;
        if (childAdapterPosition < this.d.invoke().intValue()) {
            outRect.top = this.a;
            z = true;
        } else {
            z = false;
        }
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null && adapter.getItemCount() == childAdapterPosition + 1) {
            outRect.bottom = this.b;
        } else {
            z2 = false;
        }
        Function1<? super Integer, ? extends Pair<? extends C1D0J, Integer>> function1 = this.e;
        if (function1 != null && (pairInvoke = function1.invoke(Integer.valueOf(childAdapterPosition))) != null && (first = pairInvoke.getFirst()) != null) {
            this.f.set(-1, -1, -1, -1);
            first.LIZJ().LIZIZ(this.c.invoke(), pairInvoke.getSecond().intValue(), this.f);
            Rect rect = this.f;
            int i = rect.left;
            if (i != -1) {
                outRect.left = i;
            }
            int i2 = rect.right;
            if (i2 != -1) {
                outRect.right = i2;
            }
            int i3 = rect.top;
            if (i3 != -1 && !z) {
                outRect.top = i3;
            }
            int i4 = rect.bottom;
            if (i4 != -1 && !z2) {
                outRect.bottom = i4;
            }
        }
    }
}
