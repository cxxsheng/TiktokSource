package X;

import X.C0OV6;
import X.InterpolatorC1365440lWl;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.CartCardLinkedAnimController;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0410001_51;
import kotlin.jvm.internal.ALambdaS20S0410000_51;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365450lWm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(View view, final Function0 onAnimEnd) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        view.animate().alpha(0.0f).setDuration(300L).setInterpolator(new LinearInterpolator()).setListener(new AnimatorListenerAdapter() { // from class: X.03Zb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                onAnimEnd.invoke();
            }
        }).start();
    }

    public static void LJ(final View view, final Function1 callback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Integer numValueOf = Integer.valueOf(view.getMeasuredHeight());
        if (numValueOf.intValue() > 0) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            if (iArr[0] > 0) {
                callback.invoke(Integer.valueOf(numValueOf.intValue()));
                return;
            }
        }
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.03d4
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int measuredHeight;
                view.removeOnLayoutChangeListener(this);
                Function1<Integer, Unit> function1 = callback;
                if (view2 != null) {
                    measuredHeight = view2.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                function1.invoke(Integer.valueOf(measuredHeight));
            }
        });
        view.requestLayout();
    }

    public static void LIZLLL(final View view, final boolean z, final Function0 onAnimEnd) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        LJ(view, new Function1<Integer, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.anim.BottomRightAnim$showSwitchAnimation$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                int iIntValue = num.intValue();
                View view2 = view;
                boolean z2 = z;
                final Function0<Unit> function0 = onAnimEnd;
                view2.setScaleX(0.9f);
                view2.setScaleY(0.9f);
                float width = 0.0f;
                view2.setAlpha(0.0f);
                if (z2) {
                    width = view2.getWidth();
                }
                view2.setPivotX(width);
                view2.setPivotY(iIntValue);
                view2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(new LinearInterpolator()).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.03Za
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        function0.invoke();
                    }
                }).start();
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(final View view, final C0OV6 contextController, final Function0 onAnimEnd) {
        final float f;
        Intrinsics.checkNotNullParameter(contextController, "contextController");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        if (!contextController.LJIL()) {
            ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
            if (eCLiveABUtils.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2()) {
                if (eCLiveABUtils.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() == 1) {
                    f = 0.9f;
                } else {
                    f = 0.5f;
                }
                LJ(view, new Function1<Integer, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.widgets.anim.BottomRightAnim$hideLinkedAnimationV2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        int iIntValue = num.intValue();
                        final View view2 = view;
                        float f2 = f;
                        final Function0<Unit> function0 = onAnimEnd;
                        final C0OV6 c0ov6 = contextController;
                        view2.setAlpha(0.0f);
                        view2.setScaleX(0.0f);
                        view2.setScaleY(0.0f);
                        view2.setPivotX(view2.getWidth() / 2.0f);
                        view2.setPivotY(iIntValue * f2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, new int[2]);
                        final float scaleX = r1[0] + ((view2.getScaleX() * view2.getWidth()) / 2);
                        view2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(160L).setInterpolator(new InterpolatorC1365440lWl()).setListener(new AnimatorListenerAdapter() { // from class: X.1Gni
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                C0OV6 c0ov6LIZLLL;
                                InterfaceC1702306eo<CartCardLinkedAnimController> interfaceC1702306eoNl1;
                                CartCardLinkedAnimController value;
                                float f3;
                                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtWl1;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                function0.invoke();
                                if (c0ov6.LJIL()) {
                                    c0ov6LIZLLL = c0ov6;
                                } else {
                                    c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
                                }
                                C2346411GmK c2346411GmKLJIILLIIL = c0ov6LIZLLL.LJIILLIIL();
                                if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoNl1 = c2346411GmKLJIILLIIL.nl1()) != null && (value = interfaceC1702306eoNl1.getValue()) != null) {
                                    View cardView = view2;
                                    float f4 = scaleX;
                                    Intrinsics.checkNotNullParameter(cardView, "cardView");
                                    InterfaceC2347291Gnk interfaceC2347291Gnk = value.LJFF;
                                    if (interfaceC2347291Gnk != null && interfaceC2347291Gnk.LIZ() && !value.LIZJ && value.LJFF != null) {
                                        C2346411GmK c2346411GmKLIZ = C2346551GmY.LIZ(Integer.valueOf(value.LIZIZ), value.LIZ);
                                        if (c2346411GmKLIZ != null && (interfaceC1162204ZtWl1 = c2346411GmKLIZ.wl1()) != null && interfaceC1162204ZtWl1.getValue().booleanValue()) {
                                            return;
                                        }
                                        InterfaceC2347291Gnk interfaceC2347291Gnk2 = value.LJFF;
                                        if (interfaceC2347291Gnk2 != null) {
                                            interfaceC2347291Gnk2.LIZJ(value.LJ(false), false);
                                        }
                                        final View view3 = value.LJI;
                                        if (view3 != null) {
                                            view3.setTranslationX(0.0f);
                                            view3.setTranslationY(0.0f);
                                            view3.setRotation(0.0f);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, new int[2]);
                                            float width = f4 - (r0[0] + (view3.getWidth() / 2));
                                            float fLJII = CartCardLinkedAnimController.LJII(cardView);
                                            view3.setTranslationX(width);
                                            view3.setTranslationY(fLJII);
                                            view3.setVisibility(0);
                                            ECLiveABUtils eCLiveABUtils2 = ECLiveABUtils.INSTANCE;
                                            if (eCLiveABUtils2.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() == 1) {
                                                f3 = 4.0f;
                                            } else {
                                                f3 = 3.0f;
                                            }
                                            Animator animatorLIZJ = CartCardLinkedAnimController.LIZJ(view3, width, fLJII, 0.0f, 0.0f, fLJII / f3);
                                            Animator animatorLIZLLL = CartCardLinkedAnimController.LIZLLL(view3, width, 0.0f, false);
                                            Animator animatorLIZIZ = CartCardLinkedAnimController.LIZIZ(view3);
                                            AnimatorSet animatorSet = new AnimatorSet();
                                            if (eCLiveABUtils2.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() != 1 && eCLiveABUtils2.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() != 2) {
                                                animatorSet.playTogether(animatorLIZJ, animatorLIZLLL, animatorLIZIZ);
                                            } else {
                                                animatorSet.playTogether(animatorLIZJ, animatorLIZLLL);
                                            }
                                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1GFM
                                                public DelegateAnimatorListener _d_p;
                                                public final /* synthetic */ C1GFL b = null;

                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                public final void onAnimationEnd(Animator animation2) {
                                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                                    super.onAnimationEnd(animation2);
                                                    view3.setVisibility(4);
                                                    C1GFL c1gfl = this.b;
                                                    if (c1gfl != null) {
                                                        c1gfl.onAnimEnd();
                                                    }
                                                }
                                            });
                                            animatorSet.start();
                                        }
                                        UtilityKotlinExtentionsKt.LIZIZ.postDelayed(value.LJII, 1000L);
                                    }
                                }
                            }
                        }).start();
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
        }
        LJ(view, new ALambdaS252S0300000_29(view, (View) contextController, (C0OV6) onAnimEnd, (Function0<Unit>) 0));
    }

    public static void LIZJ(View view, C0OV6 contextController, Function0 onAnimEnd, Function0 onAnimStart) {
        float f;
        Intrinsics.checkNotNullParameter(contextController, "contextController");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        Intrinsics.checkNotNullParameter(onAnimStart, "onAnimStart");
        if (!contextController.LJIL()) {
            ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
            if (eCLiveABUtils.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2()) {
                if (eCLiveABUtils.getECOM_LIVE_CART_CARD_LINKED_ANIM_V2_TUNING() == 1) {
                    f = 0.9f;
                } else {
                    f = 0.5f;
                }
                LJ(view, new ALambdaS0S0410001_51(view, (View) false, (boolean) contextController, (C0OV6) onAnimEnd, (Function0<Unit>) f, (float) onAnimStart, (Function0<Unit>) 12));
                return;
            }
        }
        LJ(view, new ALambdaS20S0410000_51(view, (View) false, (boolean) contextController, (C0OV6) onAnimEnd, (Function0<Unit>) onAnimStart, (Function0<Unit>) 1));
    }
}
