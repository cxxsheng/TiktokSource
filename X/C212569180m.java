package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.180m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212569180m extends RecyclerView.ItemDecoration implements InterfaceC212570180n {
    public final int a;
    public final int b;
    public final boolean c;
    public final int d;
    public InterfaceC212571180o e;

    @Override // X.InterfaceC212568180l
    public final RecyclerView.ItemDecoration LIZJ() {
        return this;
    }

    @Override // X.InterfaceC212570180n
    public final void LIZ(C2311991FVa c2311991FVa) {
        this.e = c2311991FVa;
    }

    public C212569180m(int i, int i2, boolean z, int i3) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        InterfaceC212571180o interfaceC212571180o = this.e;
        if (interfaceC212571180o != null) {
            childAdapterPosition = interfaceC212571180o.LIZ(childAdapterPosition);
        }
        int i = this.a;
        int i2 = childAdapterPosition % i;
        if (this.c) {
            int i3 = this.b;
            outRect.left = i3 - ((i2 * i3) / i);
            outRect.right = ((i2 + 1) * i3) / i;
            if (childAdapterPosition < i) {
                outRect.top = i3;
            }
            outRect.bottom = i3;
        } else {
            int i4 = this.b;
            outRect.left = (i2 * i4) / i;
            outRect.right = i4 - (((i2 + 1) * i4) / i);
            if (childAdapterPosition >= i) {
                outRect.top = i4;
            }
        }
        if (this.d > 0 && (adapter = parent.getAdapter()) != null) {
            int itemCount = adapter.getItemCount();
            int i5 = this.a;
            int i6 = itemCount % i5;
            if (i6 != 0) {
                i5 = i6;
            }
            if ((itemCount - childAdapterPosition) - 1 < i5) {
                outRect.bottom = this.d;
            }
        }
    }
}
