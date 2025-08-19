package X;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant_base.presenter.exp.PendantLayoutClipChildrenOptExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1138480fch implements Runnable {
    public CallbackRunnable _d_p;
    public float a;
    public float b;
    public InterfaceC1134090fVc c;
    public final /* synthetic */ C1136770fZw d;

    @Override // java.lang.Runnable
    public final void run() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.08f, 1.0f, 1.08f, this.a, this.b);
        scaleAnimation.setDuration(150L);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setInterpolator(new C1138540fcn());
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.08f, 0.0f, 1.08f, 0.0f, this.a, this.b);
        scaleAnimation2.setDuration(300L);
        scaleAnimation2.setFillAfter(true);
        scaleAnimation2.setStartOffset(150L);
        scaleAnimation2.setInterpolator(new C1138540fcn());
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(scaleAnimation2);
        animationSet.setFillAfter(true);
        final C1136770fZw c1136770fZw = this.d;
        animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0fZy
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TextView textView = c1136770fZw.e;
                if (textView != null) {
                    UIUtils.setViewVisibility(textView, 0);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                ViewParent parent;
                Intrinsics.checkNotNullParameter(animation, "animation");
                TextView textView = c1136770fZw.e;
                if (textView != null) {
                    Intrinsics.checkNotNull(textView);
                    textView.setScaleX(1.0f);
                    TextView textView2 = c1136770fZw.e;
                    Intrinsics.checkNotNull(textView2);
                    textView2.setScaleY(1.0f);
                    UIUtils.setViewVisibility(c1136770fZw.e, 8);
                }
                C1126910fK2.LIZ = true;
                InterfaceC1134090fVc interfaceC1134090fVc = this.c;
                if (interfaceC1134090fVc != null) {
                    interfaceC1134090fVc.LIZIZ();
                }
                if (PendantLayoutClipChildrenOptExp.LIZ()) {
                    ViewGroup viewGroup = c1136770fZw.c;
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(true);
                        parent = viewGroup.getParent();
                    } else {
                        parent = null;
                    }
                    if (parent instanceof ViewGroup) {
                        ViewParent parent2 = viewGroup.getParent();
                        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup) parent2).setClipChildren(true);
                    }
                }
            }
        });
        TextView textView = this.d.e;
        if (textView != null) {
            Intrinsics.checkNotNull(textView);
            textView.startAnimation(animationSet);
        }
    }

    public RunnableC1138480fch(C1136770fZw c1136770fZw) {
        this.d = c1136770fZw;
    }
}
