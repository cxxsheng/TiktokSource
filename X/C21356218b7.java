package X;

import Y.AUListenerS0S0300001_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkStyleWrapper;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.commercialize.uikit.animator.CubicBezierInterpolator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.18b7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21356218b7 extends AbstractC21352718aY {
    public final TopViewSdkStyleWrapper LIZLLL;
    public final View LJ;
    public final AnonymousClass0427 LJFF;

    @Override // X.AbstractC21352718aY
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC21352718aY
    public final String LJ() {
        return "FrameStyleTransitAnime";
    }

    @Override // X.AbstractC21352718aY
    public final boolean LJFF(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        return true;
    }

    @Override // X.AbstractC21352718aY
    public final boolean LJIIIIZZ(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        return true;
    }

    @Override // X.AbstractC21352718aY
    public final boolean LJIIIZ(final C18Y5 styleContext) {
        final C21356418b9 c21356418b9;
        Object parent;
        View view;
        C18ZZ c18zzLIZJ;
        ViewGroup viewGroupLIZIZ;
        C1673830tYA<C21401418iP> c1673830tYA;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        final View view2 = this.LJ;
        if (view2 == null) {
            return new C20263014Af().LJIIIZ(styleContext);
        }
        AnonymousClass0427 anonymousClass0427 = this.LJFF;
        if (anonymousClass0427 == null) {
            return new C20263014Af().LJIIIZ(styleContext);
        }
        ViewOutlineProvider outlineProvider = view2.getOutlineProvider();
        Object obj = null;
        if (outlineProvider instanceof C21356418b9) {
            c21356418b9 = (C21356418b9) outlineProvider;
        } else {
            c21356418b9 = null;
        }
        if (c21356418b9 == null) {
            return false;
        }
        Object obj2 = ((LinkedHashMap) anonymousClass0427.a).get("content_container_image_view");
        if (obj2 == null) {
            obj2 = null;
        }
        View view3 = (View) obj2;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View) || (view = (View) parent) == null) {
            return false;
        }
        Object obj3 = ((LinkedHashMap) anonymousClass0427.a).get("label_image_view");
        if (obj3 != null) {
            obj = obj3;
        }
        View view4 = (View) obj;
        if (view4 == null || (c18zzLIZJ = this.LIZLLL.LIZJ()) == null || (viewGroupLIZIZ = c18zzLIZJ.LIZIZ()) == null) {
            return false;
        }
        AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(styleContext.LJ);
        if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.e) != null) {
            c1673830tYA.setValue(new C21401418iP(true, "loki_jsb", false));
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float scaleX = view2.getScaleX();
        final float scaleY = view2.getScaleY();
        final float f = c21356418b9.LIZ;
        final int i = c21356418b9.LIZIZ;
        final int i2 = c21356418b9.LIZJ;
        final int width = view2.getWidth() - i;
        final int height = view2.getHeight() - i2;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.18b8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                View view5 = view2;
                float f2 = scaleX;
                float f3 = 1;
                view5.setScaleX(f2 + ((f3 - f2) * fFloatValue));
                View view6 = view2;
                float f4 = scaleY;
                view6.setScaleY(f4 + ((f3 - f4) * fFloatValue));
                C21356418b9 c21356418b92 = c21356418b9;
                c21356418b92.LIZ = f * (f3 - fFloatValue);
                c21356418b92.LIZIZ = (int) (i + (width * fFloatValue));
                c21356418b92.LIZJ = (int) (i2 + (fFloatValue * height));
                view2.invalidateOutline();
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.18bA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                InterfaceC21352818aZ transitListener = styleContext.LIZ.getTransitListener();
                if (transitListener != null) {
                    transitListener.onEnd();
                }
            }
        });
        valueAnimatorOfFloat.setStartDelay(this.LIZ);
        valueAnimatorOfFloat.setDuration(this.LIZIZ);
        valueAnimatorOfFloat.setInterpolator(new CubicBezierInterpolator(0.52f, 0.0f, 0.74f, 0.0f));
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS0S0300001_1(view2.getScaleY(), view, view4, viewGroupLIZIZ, 0));
        valueAnimatorOfFloat2.setStartDelay(this.LIZ);
        valueAnimatorOfFloat2.setDuration(this.LIZIZ);
        valueAnimatorOfFloat2.setInterpolator(new CubicBezierInterpolator(0.4f, 0.0f, 0.68f, 0.06f));
        valueAnimatorOfFloat2.start();
        return new C20263014Af().LJIIIZ(styleContext);
    }

    public C21356218b7(TopViewSdkStyleWrapper wrapper, View view, AnonymousClass0427 anonymousClass0427) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        this.LIZLLL = wrapper;
        this.LJ = view;
        this.LJFF = anonymousClass0427;
    }
}
