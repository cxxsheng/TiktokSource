package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553340LgH extends RecyclerView.ItemDecoration {
    public final int a = 3;
    public final int b = UExKt.LIZIZ(3);
    public final int c = UExKt.LIZIZ(6);

    public final int LIZLLL() {
        int screenWidth = ScreenUtils.getScreenWidth(C1740710vI2.LIZJ());
        int i = this.c;
        int i2 = this.a;
        return (screenWidth - (i * (i2 + 1))) / i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i = this.c;
        int i2 = this.a;
        int i3 = ((i2 + 1) * i) / i2;
        int i4 = childAdapterPosition % i2;
        int i5 = i4 + 1;
        int i6 = (i * i5) - (i4 * i3);
        int i7 = (i3 * i5) - (i * i5);
        int i8 = this.b;
        outRect.set(i6, i8, i7, i8);
    }
}
