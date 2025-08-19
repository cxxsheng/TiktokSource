package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import com.tt.miniapphost.util.UIUtils;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0J1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489610J1w {
    public final BdpAppContext LIZ;
    public final ViewGroup LIZIZ;
    public final Stack<View> LIZJ;
    public ImmersedStatusBarHelper LIZLLL;
    public InterfaceC489640J1z LJ;

    public final boolean LIZIZ() {
        if (this.LIZJ.size() < 1) {
            BdpLogger.e("InteractSimpleMenuView", "navigate back empty menu stack");
            return false;
        }
        final View viewPop = this.LIZJ.pop();
        if (viewPop == null) {
            return false;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.LIZ.getApplicationContext(), UIUtils.getSlideOutAnimation());
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0J1x
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                final View view = viewPop;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0J1y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.bytedance.bdp.bdpbase.util.UIUtils.removeParentView(view);
                    }
                });
            }
        });
        viewPop.startAnimation(animationLoadAnimation);
        return true;
    }

    public final void LIZ(C489340J0v view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() == null) {
            this.LIZJ.push(view);
            this.LIZIZ.addView(view, new ViewGroup.LayoutParams(-1, -1));
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.LIZ.getApplicationContext(), UIUtils.getSlideInAnimation());
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0J20
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }
            });
            view.startAnimation(animationLoadAnimation);
            return;
        }
        throw new RuntimeException("view is already added on window");
    }

    public C489610J1w(BdpAppContext context, InnerInteractAppView container) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = context;
        this.LIZIZ = container;
        this.LIZJ = new Stack<>();
    }
}
