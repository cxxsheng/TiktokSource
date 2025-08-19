package X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617490O3s implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ShopFeedsAnchor a;
    public final /* synthetic */ int b;

    public C617490O3s(ShopFeedsAnchor shopFeedsAnchor, int i) {
        this.a = shopFeedsAnchor;
        this.b = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = this.a.V;
        if (view != null) {
            int i = this.b;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = Math.max((int) (i * (1.0f - fFloatValue)), 0);
            }
            view.requestLayout();
        }
        RemoteImageView remoteImageView = this.a.H0;
        if (remoteImageView != null) {
            remoteImageView.setAlpha(1.0f - fFloatValue);
        }
        float f = (fFloatValue * 20.0f) + 20.0f;
        RemoteImageView remoteImageView2 = this.a.L0;
        if (remoteImageView2 != null) {
            ViewGroup.LayoutParams layoutParams2 = remoteImageView2.getLayoutParams();
            if (layoutParams2 != null) {
                int iDip2Px = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), f);
                layoutParams2.width = iDip2Px;
                layoutParams2.height = iDip2Px;
            }
            remoteImageView2.setAlpha(fFloatValue);
            remoteImageView2.requestLayout();
        }
        ViewGroup viewGroup = this.a.j;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
    }
}
