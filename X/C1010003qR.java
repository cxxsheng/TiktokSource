package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S0312000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.03qR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1010003qR implements InterfaceC1021603sJ {
    public static final C1010003qR LIZ = new C1010003qR();

    public static int LJIIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        return view.getMeasuredWidth();
    }

    public static View LJIIIIZZ(View view) {
        Object parent;
        View view2;
        ViewParent parent2;
        if (view != null && (parent2 = view.getParent()) != null) {
            parent = parent2.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View) || (view2 = (View) parent) == null || view2.getId() != R.id.d4d) {
            return null;
        }
        return view2;
    }

    public static CoinPendantView LJIIIZ(View view) {
        Object parent;
        View view2;
        ViewParent parent2;
        if (view != null && (parent2 = view.getParent()) != null) {
            parent = parent2.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View) || (view2 = (View) parent) == null || view2.getId() != R.id.gp_) {
            return null;
        }
        ViewParent parent3 = view2.getParent();
        if (!(parent3 instanceof CoinPendantView)) {
            return null;
        }
        return (CoinPendantView) parent3;
    }

    @Override // X.InterfaceC1021603sJ
    public final C1135110fXG LIZIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final C1135110fXG c1135110fXG = new C1135110fXG(context);
        C1010403qV c1010403qV = new C1010403qV() { // from class: X.03qU
            @Override // X.C1010403qV, X.InterfaceC1133320fUN
            public final void LIZIZ(boolean z) {
                ViewGroup.LayoutParams layoutParams;
                View viewLIZIZ = C1024503sm.LIZIZ(c1135110fXG);
                if (viewLIZIZ != null && (layoutParams = viewLIZIZ.getLayoutParams()) != null) {
                    layoutParams.width = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZIZ, layoutParams);
                }
                UIUtils.setViewVisibility(C1024503sm.LIZ(c1135110fXG), 0);
            }

            @Override // X.C1010403qV, X.InterfaceC1133320fUN
            public final void LJFF(int i) {
                View viewLIZJ;
                C1135110fXG c1135110fXG2 = c1135110fXG;
                if (!c1135110fXG2.u && (viewLIZJ = C1024503sm.LIZJ(c1135110fXG2)) != null) {
                    viewLIZJ.setTranslationX((C553640Lgl.LIZIZ(context) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - i);
                }
            }
        };
        c1135110fXG.p.add(c1010403qV);
        c1135110fXG.q.add(c1010403qV);
        c1135110fXG.q.add(new C1010403qV() { // from class: X.03qT
            @Override // X.C1010403qV, X.InterfaceC1133320fUN
            public final void LIZIZ(boolean z) {
                C04CE.LIZIZ.eventHelper().LIZLLL();
            }
        });
        return c1135110fXG;
    }

    @Override // X.InterfaceC1021603sJ
    public final void LJFF(View view) {
        if (view != null) {
            view.clearAnimation();
            View viewLJIIIIZZ = LJIIIIZZ(view);
            if (viewLJIIIIZZ != null) {
                viewLJIIIIZZ.clearAnimation();
            }
            Lazy lazy = UtilsKt.LIZ;
            int iDp2px = UnitUtils.dp2px(48);
            if (viewLJIIIIZZ != null) {
                ViewGroup.LayoutParams layoutParams = viewLJIIIIZZ.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iDp2px;
                }
                if (viewLJIIIIZZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIIIZZ, layoutParams);
                    viewLJIIIIZZ.setTranslationX(0.0f);
                }
            }
            UIUtils.setViewVisibility(view, 8);
            int iLIZIZ = 0;
            UIUtils.setViewVisibility(viewLJIIIIZZ, 0);
            CoinPendantView coinPendantViewLJIIIZ = LJIIIZ(viewLJIIIIZZ);
            if (coinPendantViewLJIIIZ != null && coinPendantViewLJIIIZ.getCurrentViewState() == 0) {
                if (coinPendantViewLJIIIZ.LJIL().LIZ != 1) {
                    Context context = coinPendantViewLJIIIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iLIZIZ = C553640Lgl.LIZIZ(context) - UnitUtils.dp2px(76);
                }
                coinPendantViewLJIIIZ.setTranslationX(iLIZIZ);
            }
            C04CE.LIZIZ.eventHelper().LIZLLL();
        }
    }

    @Override // X.InterfaceC1021603sJ
    public final void LIZJ(View view, boolean z) {
        CoinPendantView coinPendantViewLJIIIZ = LJIIIZ(LJIIIIZZ(view));
        if (coinPendantViewLJIIIZ != null) {
            coinPendantViewLJIIIZ.setBusinessClose(z);
        }
    }

    @Override // X.InterfaceC1021603sJ
    public final void LJI(int i, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        CoinPendantView coinPendantViewLJIIIZ = LJIIIZ(LJIIIIZZ(view));
        if (coinPendantViewLJIIIZ != null) {
            ImageView imageView = coinPendantViewLJIIIZ.V0;
            ViewGroup.LayoutParams layoutParams = null;
            if (imageView != null) {
                layoutParams = imageView.getLayoutParams();
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginStart(i);
                ImageView imageView2 = coinPendantViewLJIIIZ.V0;
                if (imageView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
                }
            }
        }
    }

    @Override // X.InterfaceC1021603sJ
    public final void LJII(View pendantView, boolean z) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        if (pendantView instanceof CoinPendantView) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pendantView, R.id.d4d);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.clearAnimation();
            }
            Lazy lazy = UtilsKt.LIZ;
            int iDp2px = UnitUtils.dp2px(48);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iDp2px;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(0.0f);
                }
            }
            int iLIZIZ = 0;
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
            UIUtils.setViewVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pendantView, R.id.d4b), 8);
            C04CE.LIZIZ.eventHelper().LIZLLL();
            if (z) {
                CoinPendantView coinPendantView = (CoinPendantView) pendantView;
                if (coinPendantView.getCurrentViewState() == 0) {
                    if (coinPendantView.LJIL().LIZ != 1) {
                        Context context = coinPendantView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        iLIZIZ = C553640Lgl.LIZIZ(context) - UnitUtils.dp2px(76);
                    }
                    coinPendantView.setTranslationX(iLIZIZ);
                    return;
                }
                return;
            }
            return;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearPendantExtendState not CoinPendantView, ");
        sb.append(pendantView);
        campaignLogger.e("ExtendUIAnimatorHelper", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1021603sJ
    public final AnimatorSet LIZ(final View view, final Function1 onEnd, final boolean z) {
        final int iDp2px;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        view.clearAnimation();
        C04CE.LIZIZ.eventHelper().LIZLLL();
        final View viewLJIIIIZZ = LJIIIIZZ(view);
        final CoinPendantView coinPendantViewLJIIIZ = LJIIIZ(viewLJIIIIZZ);
        if (!z) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLIZIZ = C553640Lgl.LIZIZ(context);
            Lazy lazy = UtilsKt.LIZ;
            iDp2px = iLIZIZ - UnitUtils.dp2px(76);
        } else {
            iDp2px = 0;
        }
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(viewLJIIIIZZ, 0);
        int iLJIIJ = LJIIJ(view);
        Lazy lazy2 = UtilsKt.LIZ;
        double d = 48;
        final int iDp2px2 = UnitUtils.dp2px(d);
        if (z) {
            ViewExtKt.setMarginStart(view, UnitUtils.dp2px(d));
            ViewExtKt.LIZJ(0, view);
            if (viewLJIIIIZZ != null) {
                viewLJIIIIZZ.setTranslationX(0.0f);
            }
        } else {
            ViewExtKt.setMarginStart(view, 0);
            ViewExtKt.LIZJ(UnitUtils.dp2px(d), view);
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("edgeExtend viewMaxWidth:");
        sb.append(iLJIIJ);
        campaignLogger.i("ExtendUIAnimatorHelper", StringBuilderCache.release(sb));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iLJIIJ + iDp2px2, iDp2px2);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(PathInterpolatorCompat.create(0.53f, 0.01f, 0.72f, 1.0f));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.campaign.coin.alienation.core.animation.ExtendUIAnimatorHelper$edgeExtend$extendAnimator$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator value) {
                Intrinsics.checkNotNullParameter(value, "value");
                ThreadUtilsKt.runOnMainThread(new ALambdaS2S0312000_1(value, viewLJIIIIZZ, z, coinPendantViewLJIIIZ, iDp2px, iDp2px2, 0));
            }
        });
        view.setAlpha(1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(83L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 271));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03cq
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                UIUtils.setViewVisibility(view, 8);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.alienation.core.animation.ExtendUIAnimatorHelper$edgeExtend$1$1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(onEnd, (Function1<? super Boolean, Unit>) 459));
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(onEnd, (Function1<? super Boolean, Unit>) 460));
            }
        });
        animatorSet.start();
        return animatorSet;
    }

    @Override // X.InterfaceC1021603sJ
    public final void LIZLLL(C1135110fXG extendView, final int i, CoinPendantConfBubble coinPendantConfBubble, boolean z, final C1010403qV c1010403qV) {
        C1132900fTh c1132900fThLIZLLL;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(extendView, "extendView");
        C1133130fU4 c1133130fU4 = null;
        C1132900fTh c1132900fThLIZLLL2 = null;
        if (coinPendantConfBubble != null) {
            CoinPendantConfText bubbleTitle = coinPendantConfBubble.getBubbleTitle();
            if (bubbleTitle != null) {
                c1132900fThLIZLLL = C1024503sm.LIZLLL(bubbleTitle);
            } else {
                c1132900fThLIZLLL = null;
            }
            CoinPendantConfText bubbleSubTitle = coinPendantConfBubble.getBubbleSubTitle();
            if (bubbleSubTitle != null) {
                c1132900fThLIZLLL2 = C1024503sm.LIZLLL(bubbleSubTitle);
            }
            Integer titleSubSpace = coinPendantConfBubble.getTitleSubSpace();
            if (titleSubSpace != null) {
                iIntValue = titleSubSpace.intValue();
            } else {
                iIntValue = 0;
            }
            Integer bubbleMarginStart = coinPendantConfBubble.getBubbleMarginStart();
            if (bubbleMarginStart != null) {
                iIntValue2 = bubbleMarginStart.intValue();
            } else {
                iIntValue2 = 5;
            }
            Integer bubbleMarginEnd = coinPendantConfBubble.getBubbleMarginEnd();
            if (bubbleMarginEnd != null) {
                iIntValue3 = bubbleMarginEnd.intValue();
            } else {
                iIntValue3 = 20;
            }
            c1133130fU4 = new C1133130fU4(c1132900fThLIZLLL, c1132900fThLIZLLL2, iIntValue, iIntValue2, iIntValue3, null, null, 480);
        }
        extendView.LJ(true, z, c1133130fU4, new InterfaceC1133320fUN() { // from class: X.03tl
            @Override // X.InterfaceC1133320fUN
            public final void onFailed() {
                InterfaceC1133320fUN interfaceC1133320fUN = c1010403qV;
                if (interfaceC1133320fUN != null) {
                    interfaceC1133320fUN.onFailed();
                }
            }

            @Override // X.InterfaceC1133320fUN
            public final void LIZJ(boolean z2) {
                InterfaceC1133320fUN interfaceC1133320fUN = c1010403qV;
                if (interfaceC1133320fUN != null) {
                    interfaceC1133320fUN.LIZJ(z2);
                }
            }

            @Override // X.InterfaceC1133320fUN
            public final void LJFF(int i2) {
                InterfaceC1133320fUN interfaceC1133320fUN = c1010403qV;
                if (interfaceC1133320fUN != null) {
                    interfaceC1133320fUN.LJFF(i2);
                }
            }

            @Override // X.InterfaceC1133320fUN
            public final void LIZIZ(boolean z2) {
                C04CE.LIZIZ.eventHelper().LJ(i);
                InterfaceC1133320fUN interfaceC1133320fUN = c1010403qV;
                if (interfaceC1133320fUN != null) {
                    interfaceC1133320fUN.LIZIZ(z2);
                }
            }
        });
    }

    @Override // X.InterfaceC1021603sJ
    public final AnimatorSet LJ(final View view, final boolean z, int i, int i2, final Function1 onEnd) {
        final int iDp2px;
        Float fValueOf;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        view.clearAnimation();
        C04CE.LIZIZ.eventHelper().LJ(i);
        final View viewLJIIIIZZ = LJIIIIZZ(view);
        final CoinPendantView coinPendantViewLJIIIZ = LJIIIZ(viewLJIIIIZZ);
        if (!z) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLIZIZ = C553640Lgl.LIZIZ(context);
            Lazy lazy = UtilsKt.LIZ;
            iDp2px = iLIZIZ - UnitUtils.dp2px(76);
        } else {
            iDp2px = 0;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showExtend leftMargin:");
        sb.append(iDp2px);
        sb.append(" x:");
        View view3 = null;
        if (coinPendantViewLJIIIZ != null) {
            fValueOf = Float.valueOf(coinPendantViewLJIIIZ.getTranslationX());
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        campaignLogger.i("ExtendUIAnimatorHelper", StringBuilderCache.release(sb));
        Lazy lazy2 = UtilsKt.LIZ;
        double d = 48;
        final int iDp2px2 = UnitUtils.dp2px(d);
        if (z) {
            ViewExtKt.setMarginStart(view, UnitUtils.dp2px(d));
            ViewExtKt.LIZJ(0, view);
        } else {
            ViewExtKt.setMarginStart(view, 0);
            ViewExtKt.LIZJ(UnitUtils.dp2px(d), view);
        }
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(viewLJIIIIZZ, 0);
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        if (view2 != null && view2.getId() == R.id.d4b) {
            view3 = view2;
        }
        UIUtils.setViewVisibility(view3, 0);
        int iLJIIJ = LJIIJ(view);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showExtend viewMaxWidth:");
        sb2.append(iLJIIJ);
        campaignLogger.i("ExtendUIAnimatorHelper", StringBuilderCache.release(sb2));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iDp2px2, iLJIIJ + iDp2px2);
        long j = i2;
        valueAnimatorOfInt.setStartDelay(j);
        valueAnimatorOfInt.setDuration(233L);
        valueAnimatorOfInt.setInterpolator(PathInterpolatorCompat.create(0.28f, 0.0f, 0.47f, 1.0f));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.campaign.coin.alienation.core.animation.ExtendUIAnimatorHelper$showExtend$extendAnimator$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator value) {
                Intrinsics.checkNotNullParameter(value, "value");
                ThreadUtilsKt.runOnMainThread(new ALambdaS2S0312000_1(value, viewLJIIIIZZ, z, coinPendantViewLJIIIZ, iDp2px, iDp2px2, 1));
            }
        });
        view.setAlpha(0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(83L);
        valueAnimatorOfFloat.setStartDelay(j + 150);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 272));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03cr
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                UIUtils.setViewVisibility(view, 0);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.alienation.core.animation.ExtendUIAnimatorHelper$showExtend$1$1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(onEnd, (Function1<? super Boolean, Unit>) 461));
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(onEnd, (Function1<? super Boolean, Unit>) 462));
            }
        });
        animatorSet.start();
        return animatorSet;
    }
}
