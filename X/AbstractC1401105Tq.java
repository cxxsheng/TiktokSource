package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractC1401105Tq extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final Rect f;

    public abstract int LIZLLL(View view, RecyclerView recyclerView);

    public AbstractC1401105Tq(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int screenWidth = UIUtils.getScreenWidth(context);
        int iDip2Px = (int) UIUtils.dip2Px(context, 63.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 30.0f);
        int i = ((screenWidth - (iDip2Px2 * 2)) - (iDip2Px * 4)) / 3;
        this.a = (int) UIUtils.dip2Px(context, 32.0f);
        this.b = (int) UIUtils.dip2Px(context, 24.0f);
        int i2 = (screenWidth / 4) - iDip2Px;
        int i3 = i2 - iDip2Px2;
        Rect rect = new Rect(iDip2Px2, 0, i3, 0);
        this.c = rect;
        Rect rect2 = new Rect(i3, 0, iDip2Px2, 0);
        this.d = rect2;
        int i4 = i - rect.right;
        this.e = new Rect(i4, 0, i2 - i4, 0);
        int i5 = i - rect2.left;
        this.f = new Rect(i2 - i5, 0, i5, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int iLIZLLL = LIZLLL(view, parent);
        if (iLIZLLL < 0) {
            return;
        }
        int i = iLIZLLL % 4;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Rect rect = this.d;
                        outRect.left = rect.left;
                        outRect.right = rect.right;
                    }
                } else {
                    Rect rect2 = this.f;
                    outRect.left = rect2.left;
                    outRect.right = rect2.right;
                }
            } else {
                Rect rect3 = this.e;
                outRect.left = rect3.left;
                outRect.right = rect3.right;
            }
        } else {
            Rect rect4 = this.c;
            outRect.left = rect4.left;
            outRect.right = rect4.right;
        }
        if (iLIZLLL < 4) {
            outRect.top = this.a;
        } else {
            outRect.top = this.b;
        }
    }
}
