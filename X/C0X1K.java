package X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.face2face.ui.F2fNearbyObjectAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X1K, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X1K extends RecyclerView.ItemDecoration {
    public final int a;
    public int b;
    public boolean e;
    public final int c = 28;
    public final int d = -1;
    public final Point f = new Point(0, 0);
    public final Function2<? super RecyclerView, ? super Point, Unit> g = AFLambdaS420S0000000_7.get$arr$(37);
    public final Rect h = new Rect();
    public final int i = UnitUtils.dp2px(12);
    public final int j = 2;

    public C0X1K(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        F2fNearbyObjectAdapter f2fNearbyObjectAdapter;
        int itemCount;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        this.g.invoke(parent, this.f);
        RecyclerView.Adapter adapter = parent.getAdapter();
        Integer numValueOf = null;
        if (adapter instanceof F2fNearbyObjectAdapter) {
            f2fNearbyObjectAdapter = (F2fNearbyObjectAdapter) adapter;
        } else {
            f2fNearbyObjectAdapter = null;
        }
        RecyclerView.Adapter adapter2 = parent.getAdapter();
        if (adapter2 != null) {
            numValueOf = Integer.valueOf(adapter2.getItemViewType(childAdapterPosition));
        }
        RecyclerView.Adapter adapter3 = parent.getAdapter();
        if (adapter3 != null) {
            itemCount = adapter3.getItemCount();
        } else {
            itemCount = 0;
        }
        if (numValueOf != null && numValueOf.intValue() == -6) {
            if (f2fNearbyObjectAdapter != null) {
                childAdapterPosition = (childAdapterPosition - (f2fNearbyObjectAdapter.LLLLZLL() + f2fNearbyObjectAdapter.y.size())) - f2fNearbyObjectAdapter.LLLLZIL();
            }
            int i = this.j;
            if (childAdapterPosition % i == 0) {
                outRect.left = this.i;
            } else {
                outRect.left = (int) (this.i / 2.0f);
            }
            if ((childAdapterPosition + 1) % i == 0) {
                outRect.right = this.i;
            } else {
                outRect.right = (int) (this.i / 2.0f);
            }
            outRect.top = this.i;
            return;
        }
        Point point = this.f;
        int i2 = point.x;
        int i3 = point.y;
        if (childAdapterPosition == 0) {
            this.h.top = 0;
        } else if (childAdapterPosition == itemCount - 1) {
            this.h.bottom = this.b;
        }
        int i4 = this.d;
        if (i4 != -1 && childAdapterPosition == i4 + 1 && this.e) {
            this.h.top = this.c;
        } else {
            this.h.top = 0;
        }
        if (childAdapterPosition >= i2 && childAdapterPosition < i3 - 1) {
            this.h.bottom = this.a;
        }
        outRect.set(this.h);
    }
}
