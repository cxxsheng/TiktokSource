package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.ViewOffsetBehavior;
import com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354941H0f extends C2354921H0d {
    public int LJJIIZI;
    public AppBarLayout LJJIJ;

    @Override // X.C2354921H0d
    public final boolean LIZ() {
        ViewGroup.LayoutParams layoutParams;
        int i;
        if (!super.LIZ()) {
            return false;
        }
        if (this.LJJIJ == null && (i = this.LJJIIZI) != 0) {
            this.LJJIJ = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, i);
        }
        AppBarLayout appBarLayout = this.LJJIJ;
        CoordinatorLayout.Behavior behavior = null;
        if (appBarLayout != null) {
            layoutParams = appBarLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
        if (layoutParams2 != null) {
            behavior = layoutParams2.getBehavior();
        }
        if (!(behavior instanceof AppBarLayout.Behavior) || ((ViewOffsetBehavior) behavior).getTopAndBottomOffset() != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2354941H0f(SwipeDismissFrameLayout layout, Context context) {
        super(layout, context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layout, "layout");
    }
}
