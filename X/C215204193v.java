package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.drawable.Animatable;
import android.widget.FrameLayout;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunView;
import com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.193v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215204193v extends AnonymousClass1942 {
    public Animator LIZLLL;
    public AnimatedDrawable2 LJ;

    @Override // X.AnonymousClass1941
    public final void LIZ() {
        if (this.LIZ.LJFF()) {
            LJI();
        }
        Runnable runnable = new Runnable() { // from class: X.193u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float showDuration;
                long j;
                AwemePlayFunModel awemePlayFunModel = this.a.LIZ.LIZLLL;
                if (awemePlayFunModel != null) {
                    showDuration = awemePlayFunModel.getShowDuration();
                } else {
                    showDuration = 0.0f;
                }
                float f = showDuration * 1000;
                C215204193v c215204193v = this.a;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                if (f > 0.0f) {
                    j = (long) f;
                } else {
                    j = PageSessionHandleDelay.DEFAULT;
                }
                valueAnimatorOfFloat.setDuration(j);
                c215204193v.LJFF(valueAnimatorOfFloat);
                Animator animator = this.a.LIZJ;
                if (animator != null) {
                    animator.start();
                }
                C215201193s c215201193s = this.a.LIZ;
                DmtTextView dmtTextView = c215201193s.LJIIIIZZ;
                FrameLayout frameLayout = c215201193s.LJFF;
                dmtTextView.setAlpha(0.0f);
                dmtTextView.setVisibility(0);
                dmtTextView.setTextSize(15.0f);
                dmtTextView.measure(0, 0);
                int measuredWidth = dmtTextView.getMeasuredWidth();
                C215204193v c215204193v2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("eggTitleViewWidth: ");
                sb.append(measuredWidth);
                String msg = StringBuilderCache.release(sb);
                c215204193v2.getClass();
                Intrinsics.checkNotNullParameter(msg, "msg");
                dmtTextView.setTranslationX((frameLayout.getTranslationX() + (frameLayout.getWidth() / 2.0f)) - (measuredWidth / 2.0f));
                float translationY = frameLayout.getTranslationY();
                C215204193v c215204193v3 = this.a;
                float f2 = translationY + c215204193v3.LIZ.LIZIZ.LIZ;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dmtTextView, "translationY", UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 25.0f) + f2, f2);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dmtTextView, "alpha", 0.0f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(200L);
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                c215204193v3.LIZLLL = animatorSet;
                Animator animator2 = this.a.LIZLLL;
                if (animator2 != null) {
                    animator2.start();
                }
                C215201193s c215201193s2 = this.a.LIZ;
                Point point = new Point((int) frameLayout.getTranslationX(), (int) frameLayout.getTranslationY());
                Point point2 = new Point((int) dmtTextView.getTranslationX(), (int) f2);
                c215201193s2.getClass();
                AdPlayFunView adPlayFunView = c215201193s2.LIZ;
                adPlayFunView.getClass();
                C21415818kj.LIZLLL(adPlayFunView.j, true, "show_in_center", point, point2);
            }
        };
        this.LIZIZ = runnable;
        TimonTransmit.android_view_View_post(this.LIZ.LIZ, runnable);
    }

    @Override // X.AnonymousClass1941
    public final void LIZLLL() {
        Animator animator = this.LIZJ;
        if (animator != null) {
            animator.cancel();
        }
        LJFF(null);
        Animator animator2 = this.LIZLLL;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.LIZLLL = null;
        AnimatedDrawable2 animatedDrawable2 = this.LJ;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
    }

    public final void LJI() {
        Animatable animatable;
        this.LIZ.LJIIIIZZ.setTextSize(13.0f);
        DraweeController controller = this.LIZ.LJI.getController();
        AnimatedDrawable2 animatedDrawable2 = null;
        if (controller != null) {
            animatable = controller.getAnimatable();
        } else {
            animatable = null;
        }
        if (animatable instanceof AnimatedDrawable2) {
            animatedDrawable2 = (AnimatedDrawable2) animatable;
        }
        this.LJ = animatedDrawable2;
        if (animatedDrawable2 != null) {
            animatedDrawable2.setLoopCount(1);
            if (!animatedDrawable2.isRunning()) {
                animatedDrawable2.start();
                animatedDrawable2.setAnimationListener(new C21421618lf(animatedDrawable2.getFrameCount()));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C215204193v(C215201193s stateContext) {
        super(stateContext);
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
    }
}
