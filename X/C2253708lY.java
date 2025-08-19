package X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageEditPanelStyleOptExpr;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08lY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2253708lY extends RecyclerView.ItemDecoration {
    public final boolean a;
    public Drawable b;
    public final Rect c;
    public final int d;

    public C2253708lY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = false;
        int[] iArr = {R.attr.listDivider};
        this.c = new Rect();
        this.d = (int) UIUtils.dip2Px(context, 16.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        int paddingLeft;
        int width;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (!HomepageEditPanelStyleOptExpr.LIZ() && parent.getLayoutManager() != null && this.b != null) {
            c.save();
            if (parent.getClipToPadding()) {
                paddingLeft = parent.getPaddingLeft() + this.d;
                width = (parent.getWidth() - parent.getPaddingRight()) - this.d;
                c.clipRect(paddingLeft, parent.getPaddingTop(), width, parent.getHeight() - parent.getPaddingBottom());
            } else {
                paddingLeft = this.d;
                width = parent.getWidth() - this.d;
            }
            int childCount = parent.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (i < childCount - 1 || this.a) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                    parent.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.c);
                    int iRoundToInt = this.c.bottom + MathKt__MathJVMKt.roundToInt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTranslationY());
                    Drawable drawable = this.b;
                    Intrinsics.checkNotNull(drawable);
                    int intrinsicHeight = iRoundToInt - drawable.getIntrinsicHeight();
                    Drawable drawable2 = this.b;
                    Intrinsics.checkNotNull(drawable2);
                    drawable2.setBounds(paddingLeft, intrinsicHeight, width, iRoundToInt);
                    Drawable drawable3 = this.b;
                    Intrinsics.checkNotNull(drawable3);
                    drawable3.draw(c);
                }
            }
            c.restore();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (HomepageEditPanelStyleOptExpr.LIZ()) {
            outRect.set(DuxUnitExtensionKt.dp2px(4), 0, DuxUnitExtensionKt.dp2px(4), DuxUnitExtensionKt.dp2px(8));
            return;
        }
        Drawable drawable = this.b;
        if (drawable == null) {
            outRect.set(0, 0, 0, 0);
        } else {
            Intrinsics.checkNotNull(drawable);
            outRect.set(0, 0, 0, drawable.getIntrinsicHeight());
        }
    }
}
