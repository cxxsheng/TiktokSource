package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20568015Tn extends RecyclerView.ItemDecoration {
    public final C15R4 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final int g;
    public final int h;
    public final int i;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Integer numValueOf;
        RecyclerView.Adapter adapter;
        RecyclerView.Adapter adapter2;
        RecyclerView.Adapter adapter3;
        RecyclerView.Adapter adapter4;
        Integer numValueOf2;
        RecyclerView.Adapter adapter5;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter6 = parent.getAdapter();
        if (adapter6 != null) {
            numValueOf = Integer.valueOf(adapter6.getItemViewType(childAdapterPosition));
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && (numValueOf.intValue() == 5 || numValueOf.intValue() == 51 || numValueOf.intValue() == 8 || numValueOf.intValue() == Integer.MIN_VALUE || numValueOf.intValue() == 2 || numValueOf.intValue() == 21 || numValueOf.intValue() == 10 || numValueOf.intValue() == 11 || numValueOf.intValue() == 13 || numValueOf.intValue() == 14)) {
            outRect.left = 0;
            outRect.right = 0;
            if (childAdapterPosition < 1 || numValueOf.intValue() != 51 || ((adapter5 = parent.getAdapter()) != null && adapter5.getItemViewType(childAdapterPosition - 1) == 21)) {
                outRect.top = 0;
            } else {
                outRect.top = ECDensityUtil.INSTANCE.getDp(8);
            }
            if (numValueOf.intValue() == 11) {
                outRect.bottom = this.e;
            } else if (numValueOf.intValue() == 13 && !this.f) {
                outRect.bottom = ECDensityUtil.INSTANCE.getDp(8);
            } else {
                outRect.bottom = 0;
            }
            if ((numValueOf.intValue() == Integer.MIN_VALUE || numValueOf.intValue() == 2) && childAdapterPosition > 1 && (adapter4 = parent.getAdapter()) != null && (numValueOf2 = Integer.valueOf(adapter4.getItemViewType(childAdapterPosition - 1))) != null && numValueOf2.intValue() == 6) {
                outRect.bottom = ECDensityUtil.INSTANCE.getDp(220);
                return;
            }
            return;
        }
        if (!this.a.LIZ()) {
            outRect.left = 0;
            outRect.right = 0;
            if (childAdapterPosition >= 1 && (((adapter = parent.getAdapter()) != null && adapter.getItemViewType(childAdapterPosition - 1) == 5) || (((adapter2 = parent.getAdapter()) != null && adapter2.getItemViewType(childAdapterPosition - 1) == 51) || ((adapter3 = parent.getAdapter()) != null && adapter3.getItemViewType(childAdapterPosition - 1) == 8)))) {
                outRect.top = 0;
            } else {
                outRect.top = this.d;
            }
            outRect.bottom = 0;
            return;
        }
        if (C359210Dvw.LIZ()) {
            return;
        }
        int i = (childAdapterPosition - 1) % this.b;
        int i2 = this.i;
        int i3 = this.h;
        int i4 = (i * (i2 - i3)) + this.g;
        outRect.left = i4;
        outRect.right = i3 - i4;
        outRect.top = 0;
        outRect.bottom = this.c;
    }

    public C20568015Tn(C15R4 viewModelListener, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        Intrinsics.checkNotNullParameter(viewModelListener, "viewModelListener");
        this.a = viewModelListener;
        this.b = 3;
        this.c = i3;
        this.d = i4;
        this.e = i6;
        this.f = z;
        int i7 = i - (i5 * 3);
        this.g = i2;
        this.h = i7 / 3;
        this.i = (i7 - (i2 * 2)) / 2;
    }
}
