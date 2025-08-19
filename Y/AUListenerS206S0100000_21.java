package Y;

import X.C0YXA;
import X.C0ZCR;
import X.C0ZCS;
import X.C0ZGW;
import X.C1196180h7l;
import X.C886040Yid;
import X.C895310Yxa;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.ad.search.AdTextProgressButton;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdTagView;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter;
import com.ss.android.ugc.aweme.commercialize.views.AdProgressButton;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class AUListenerS206S0100000_21 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
        }
    }

    public AUListenerS206S0100000_21(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$1(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((BaseSearchBottomPresenter) aUListenerS206S0100000_21.l0).LIZ.setBackgroundColor(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$2(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        SearchAdTagView searchAdTagView = (SearchAdTagView) aUListenerS206S0100000_21.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        searchAdTagView.setTopMargin(((Integer) animatedValue).intValue());
    }

    public static final void onAnimationUpdate$7(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C886040Yid) aUListenerS206S0100000_21.l0).LIZ.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$0(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AdTextProgressButton adTextProgressButton = (AdTextProgressButton) aUListenerS206S0100000_21.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        adTextProgressButton.setBgColor(((Integer) animatedValue).intValue());
        ((AdTextProgressButton) aUListenerS206S0100000_21.l0).invalidate();
    }

    public static final void onAnimationUpdate$10(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator ani) {
        Float f;
        Intrinsics.checkNotNullParameter(ani, "ani");
        Object animatedValue = ani.getAnimatedValue();
        ViewGroup.LayoutParams layoutParams = null;
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            C0YXA c0yxa = (C0YXA) aUListenerS206S0100000_21.l0;
            float fFloatValue = f.floatValue();
            FrameLayout frameLayout = c0yxa.c;
            if (frameLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = (int) (c0yxa.j * fFloatValue);
                    layoutParams = layoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            }
            FrameLayout frameLayout2 = c0yxa.d;
            if (frameLayout2 != null) {
                frameLayout2.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AdProgressButton adProgressButton = (AdProgressButton) aUListenerS206S0100000_21.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        adProgressButton.h = ((Integer) animatedValue).intValue();
        ((AdProgressButton) aUListenerS206S0100000_21.l0).invalidate();
    }

    public static final void onAnimationUpdate$6(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        RecomWordsViewHolder recomWordsViewHolder = (RecomWordsViewHolder) aUListenerS206S0100000_21.l0;
        recomWordsViewHolder.LIZ.getLayoutParams().height = iIntValue;
        recomWordsViewHolder.LIZ.requestLayout();
    }

    public static final void onAnimationUpdate$8(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator it) {
        C0ZCS c0zcs;
        Intrinsics.checkNotNullParameter(it, "it");
        C0ZCR c0zcr = (C0ZCR) aUListenerS206S0100000_21.l0;
        C0ZCS c0zcs2 = c0zcr.LIZLLL;
        if (c0zcs2 != null) {
            c0zcs2.LIZ(c0zcr.LIZIZ.getTranslationY());
        }
        if (((C0ZCR) aUListenerS206S0100000_21.l0).LJIIJ() && (c0zcs = ((C0ZCR) aUListenerS206S0100000_21.l0).LIZLLL) != null) {
            c0zcs.LIZJ();
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator it) {
        C0ZCS c0zcs;
        Intrinsics.checkNotNullParameter(it, "it");
        C0ZCR c0zcr = (C0ZCR) aUListenerS206S0100000_21.l0;
        C0ZCS c0zcs2 = c0zcr.LIZLLL;
        if (c0zcs2 != null) {
            c0zcs2.LIZ(c0zcr.LIZIZ.getTranslationY());
        }
        if (((C0ZCR) aUListenerS206S0100000_21.l0).LJIIIZ() && (c0zcs = ((C0ZCR) aUListenerS206S0100000_21.l0).LIZLLL) != null) {
            c0zcs.LIZIZ();
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator animation) {
        View view;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view2 = ((C0ZGW) aUListenerS206S0100000_21.l0).LIZIZ.get();
        if (view2 == null || (view = ((C0ZGW) aUListenerS206S0100000_21.l0).LIZJ.get()) == null) {
            return;
        }
        ((C0ZGW) aUListenerS206S0100000_21.l0).getClass();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) (((C0ZGW) aUListenerS206S0100000_21.l0).LJ + ((-r0) * fFloatValue));
        view2.requestLayout();
        view.setAlpha((1 - fFloatValue) * ((C0ZGW) aUListenerS206S0100000_21.l0).LJFF);
    }

    public static final void onAnimationUpdate$12(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator animation) {
        View view;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view2 = ((C0ZGW) aUListenerS206S0100000_21.l0).LIZIZ.get();
        if (view2 == null || (view = ((C0ZGW) aUListenerS206S0100000_21.l0).LIZJ.get()) == null) {
            return;
        }
        int iIntValue = ((Number) ((C0ZGW) aUListenerS206S0100000_21.l0).LJI.getValue()).intValue();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) (((C0ZGW) aUListenerS206S0100000_21.l0).LJ + ((iIntValue - r0) * fFloatValue));
        view2.requestLayout();
        float f = ((C0ZGW) aUListenerS206S0100000_21.l0).LJFF;
        view.setAlpha(f + (fFloatValue * (1 - f)));
    }

    public static final void onAnimationUpdate$4(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator animation) {
        BulletContainerView view;
        Boolean boolValueOf;
        C1196180h7l c1196180h7l;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (Intrinsics.areEqual(((SearchGridCommodityFragment) aUListenerS206S0100000_21.l0).u5, "dragging")) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null && (boolValueOf = Boolean.valueOf(ecommerceServiceLIZIZ.LJJ())) != null && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                ViewGroup viewGroup = ((SearchGridCommodityFragment) aUListenerS206S0100000_21.l0).x2;
                if (viewGroup != null) {
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1196180h7l) || (dmtTextView = (c1196180h7l = (C1196180h7l) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).o) == null || dmtTextView.getVisibility() == 8 || ((dmtTextView2 = c1196180h7l.o) != null && dmtTextView2.getWidth() == 0)) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setAlpha(fFloatValue);
                        } else {
                            c1196180h7l.setAlpha(1.0f);
                            c1196180h7l.s = fFloatValue;
                        }
                    }
                }
            } else {
                ViewGroup viewGroup2 = ((SearchGridCommodityFragment) aUListenerS206S0100000_21.l0).x2;
                if (viewGroup2 != null) {
                    viewGroup2.setAlpha(fFloatValue);
                }
            }
            MarketingLynxService marketingLynxService = (MarketingLynxService) ((LinkedHashMap) ((SearchGridCommodityFragment) aUListenerS206S0100000_21.l0).P3).get("chatbotPendent");
            if (marketingLynxService != null && (view = marketingLynxService.getView()) != null) {
                view.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS206S0100000_21 aUListenerS206S0100000_21, ValueAnimator animation) {
        BulletContainerView view;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (Intrinsics.areEqual(((SearchGridCommodityFragment) aUListenerS206S0100000_21.l0).u5, "idle")) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null && (boolValueOf = Boolean.valueOf(ecommerceServiceLIZIZ.LJJ())) != null && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                ViewGroup viewGroup = ((SearchGridCommodityFragment) aUListenerS206S0100000_21.l0).x2;
                if (viewGroup != null) {
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setAlpha(fFloatValue);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1196180h7l) {
                            ((C1196180h7l) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).s = fFloatValue;
                        }
                    }
                }
            } else {
                ViewGroup viewGroup2 = ((SearchGridCommodityFragment) aUListenerS206S0100000_21.l0).x2;
                if (viewGroup2 != null) {
                    viewGroup2.setAlpha(fFloatValue);
                }
            }
            MarketingLynxService marketingLynxService = (MarketingLynxService) ((LinkedHashMap) ((SearchGridCommodityFragment) aUListenerS206S0100000_21.l0).P3).get("chatbotPendent");
            if (marketingLynxService != null && (view = marketingLynxService.getView()) != null) {
                view.setAlpha(fFloatValue);
            }
        }
    }
}
