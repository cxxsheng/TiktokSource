package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08iH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2233408iH extends AbstractC21352718aY {
    @Override // X.AbstractC21352718aY
    public final String LJ() {
        return "SlideStyleTransitAnime";
    }

    @Override // X.AbstractC21352718aY
    public final boolean LJFF(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        return true;
    }

    @Override // X.AbstractC21352718aY
    public final boolean LJIIIIZZ(final C18Y5 styleContext) {
        final ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(styleContext.LIZ, R.id.yss);
        if (viewGroup2 != null) {
            View childAt = viewGroup2.getChildAt(0);
            if (childAt != null) {
                childAt.setVisibility(4);
            }
            View childAt2 = viewGroup2.getChildAt(1);
            if ((childAt2 instanceof ViewGroup) && (viewGroup = (ViewGroup) childAt2) != null) {
                final Rect rect = new Rect();
                viewGroup.getGlobalVisibleRect(rect);
                if (rect.top != 0 && rect.bottom != 0) {
                    final ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(styleContext.LIZLLL, R.id.ryg);
                    if (viewGroup3 == null) {
                        LIZ(styleContext, 21505, "native_btn_null", true);
                        return false;
                    }
                    final Rect rect2 = new Rect();
                    viewGroup3.getGlobalVisibleRect(rect2);
                    if (rect2.top != 0 && rect2.bottom != 0) {
                        Iterator<T> it = DitoUIUtils.INSTANCE.getChildren(viewGroup).iterator();
                        while (it.hasNext()) {
                            ((View) it.next()).setVisibility(4);
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(430L);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.08Hv
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator it2) {
                                Intrinsics.checkNotNullParameter(it2, "it");
                                Object animatedValue = it2.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                float fFloatValue = ((Float) animatedValue).floatValue();
                                ViewGroup viewGroup4 = viewGroup;
                                viewGroup4.setScaleX((((viewGroup3.getWidth() / viewGroup.getWidth()) - 1.0f) * fFloatValue) + 1.0f);
                                viewGroup4.setScaleY((((viewGroup3.getHeight() / viewGroup.getHeight()) - 1.0f) * fFloatValue) + 1.0f);
                                viewGroup4.setTranslationX((rect2.centerX() - rect.centerX()) * fFloatValue);
                                viewGroup4.setTranslationY((rect2.centerY() - rect.centerY()) * fFloatValue);
                                viewGroup4.setAlpha(1.0f - fFloatValue);
                            }
                        });
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08iI
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C2233408iH c2233408iH = this.a;
                                C18Y5 c18y5 = styleContext;
                                c2233408iH.getClass();
                                AbstractC21352718aY.LJI(c18y5, false);
                            }
                        });
                        valueAnimatorOfFloat.start();
                        return true;
                    }
                    LIZ(styleContext, 21510, "native_btn_rect_zero", true);
                    return false;
                }
                LIZ(styleContext, 21503, "button_rect_zero", true);
                return false;
            }
        }
        LIZ(styleContext, 21502, "button_null", true);
        return false;
    }
}
