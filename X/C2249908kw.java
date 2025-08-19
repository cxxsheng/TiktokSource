package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2249908kw extends RecyclerView.ItemDecoration {
    public final int a = 2;
    public final int b;
    public final int c;
    public final boolean d;
    public final Paint e;

    public C2249908kw(int i, int i2, boolean z) {
        this.b = i;
        this.c = i2;
        this.d = z;
        if (C1295300jhd.LIZ()) {
            Paint paint = new Paint();
            this.e = paint;
            paint.setAntiAlias(true);
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(UiExtKt.LJI().getResources(), R.color.BGPrimary));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (C1295300jhd.LIZ()) {
            Paint paint = this.e;
            if (paint != null) {
                canvas.drawRect(new Rect((parent.getLeft() + parent.getPaddingLeft()) - (this.b / this.a), parent.getTop(), (parent.getRight() - parent.getPaddingRight()) + (this.b / this.a), parent.getBottom()), paint);
                return;
            }
            return;
        }
        super.onDraw(canvas, parent, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        boolean z;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = parent.getAdapter();
        if ((adapter instanceof AbstractC1331840keZ) && ((AbstractC1331840keZ) adapter).x != null) {
            if (childAdapterPosition == 0) {
                return;
            }
            childAdapterPosition--;
            z = true;
        } else {
            z = false;
        }
        int i = this.a;
        int i2 = childAdapterPosition % i;
        if (this.d) {
            int i3 = this.b;
            outRect.left = i3 - ((i2 * i3) / i);
            outRect.right = ((i2 + 1) * i3) / i;
            if (childAdapterPosition < i) {
                if (z) {
                    outRect.top = i3;
                } else {
                    outRect.top = this.c;
                }
            }
            outRect.bottom = i3;
            return;
        }
        int i4 = this.b;
        outRect.left = (i2 * i4) / i;
        outRect.right = i4 - (((i2 + 1) * i4) / i);
        if (childAdapterPosition < i) {
            if (z) {
                return;
            }
            outRect.top = this.c;
            return;
        }
        outRect.top = i4;
    }
}
