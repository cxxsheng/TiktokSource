package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05TS, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05TS extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final Integer c;
    public final Integer d;
    public final Integer e;
    public final Integer f;
    public final Integer g;
    public final Integer h;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        Integer num;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        Integer num2 = this.g;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = this.a;
        }
        outRect.left = iIntValue;
        Integer num3 = this.h;
        int itemCount = 0;
        if (num3 != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = 0;
        }
        outRect.right = iIntValue2;
        Integer num4 = this.e;
        if (num4 != null) {
            iIntValue3 = num4.intValue();
        } else {
            iIntValue3 = this.b;
        }
        outRect.top = iIntValue3;
        Integer num5 = this.f;
        if (num5 != null) {
            iIntValue4 = num5.intValue();
        } else {
            iIntValue4 = this.b;
        }
        outRect.bottom = iIntValue4;
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (parent.getChildAdapterPosition(view) == 0) {
            Integer numValueOf = this.c;
            if (numValueOf != null || ((num = this.g) != null && (numValueOf = Integer.valueOf(num.intValue() * 2)) != null)) {
                iIntValue7 = numValueOf.intValue();
            } else {
                iIntValue7 = this.a * 2;
            }
            outRect.left = iIntValue7;
        }
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (layoutManager != null) {
            itemCount = layoutManager.getItemCount();
        }
        if (childAdapterPosition == itemCount - 1) {
            Integer num6 = this.g;
            if (num6 != null) {
                iIntValue5 = num6.intValue();
            } else {
                iIntValue5 = this.a;
            }
            outRect.left = iIntValue5;
            Integer num7 = this.d;
            if (num7 == null && (num7 = this.h) == null) {
                iIntValue6 = this.a;
            } else {
                iIntValue6 = num7.intValue();
            }
            outRect.right = iIntValue6;
        }
    }

    public C05TS(int i, int i2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, int i3) {
        i = (i3 & 1) != 0 ? 0 : i;
        i2 = (i3 & 2) != 0 ? 0 : i2;
        num = (i3 & 4) != 0 ? null : num;
        num2 = (i3 & 8) != 0 ? null : num2;
        num3 = (i3 & 16) != 0 ? null : num3;
        num4 = (i3 & 32) != 0 ? null : num4;
        num5 = (i3 & 64) != 0 ? null : num5;
        num6 = (i3 & 128) != 0 ? null : num6;
        this.a = i;
        this.b = i2;
        this.c = num;
        this.d = num2;
        this.e = num3;
        this.f = num4;
        this.g = num5;
        this.h = num6;
    }
}
