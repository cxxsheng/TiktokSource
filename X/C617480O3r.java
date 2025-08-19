package X;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O3r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617480O3r implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ ShopFeedsAnchor a;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
    }

    public C617480O3r(ShopFeedsAnchor shopFeedsAnchor) {
        this.a = shopFeedsAnchor;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(animator, "animator");
        View view = this.a.V;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        ViewGroup viewGroup = this.a.j;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.height = -2;
            marginLayoutParams.leftMargin = 0;
            this.a.getClass();
            marginLayoutParams.setMarginStart(0);
        }
        viewGroup.setVisibility(0);
        viewGroup.setAlpha(0.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        View view = this.a.V;
        if (view != null) {
            C589700Mxp.LJFF(view);
        }
        RemoteImageView remoteImageView = this.a.H0;
        if (remoteImageView != null) {
            C589700Mxp.LJFF(remoteImageView);
        }
        RemoteImageView remoteImageView2 = this.a.L0;
        if (remoteImageView2 != null) {
            ViewGroup.LayoutParams layoutParams = remoteImageView2.getLayoutParams();
            if (layoutParams != null) {
                int iDip2Px = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 40.0f);
                layoutParams.width = iDip2Px;
                layoutParams.height = iDip2Px;
            }
            remoteImageView2.setAlpha(1.0f);
        }
        ViewGroup viewGroup = this.a.j;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        View view = this.a.V;
        if (view != null) {
            C589700Mxp.LJFF(view);
        }
        RemoteImageView remoteImageView = this.a.H0;
        if (remoteImageView != null) {
            C589700Mxp.LJFF(remoteImageView);
        }
        RemoteImageView remoteImageView2 = this.a.L0;
        if (remoteImageView2 != null) {
            ViewGroup.LayoutParams layoutParams = remoteImageView2.getLayoutParams();
            if (layoutParams != null) {
                int iDip2Px = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 40.0f);
                layoutParams.width = iDip2Px;
                layoutParams.height = iDip2Px;
            }
            remoteImageView2.setAlpha(1.0f);
        }
        ViewGroup viewGroup = this.a.j;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
    }
}
