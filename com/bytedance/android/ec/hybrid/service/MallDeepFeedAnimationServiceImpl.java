package com.bytedance.android.ec.hybrid.service;

import X.C303620BoT;
import X.InterpolatorC616690O0q;
import android.R;
import android.animation.Animator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.android.ec.hybrid.tools.UIToolsKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MallDeepFeedAnimationServiceImpl implements IMallDeepFeedAnimationService {
    public static volatile MallDeepFeedAnimationServiceImpl LIZ;

    public static MallDeepFeedAnimationServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (MallDeepFeedAnimationServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MallDeepFeedAnimationServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.service.IMallDeepFeedAnimationService
    public final void clear() {
        C303620BoT.LIZ = null;
        C303620BoT.LIZIZ = null;
        C303620BoT.LIZJ = 0;
        C303620BoT.LIZLLL = 0;
        C303620BoT.LJ = 0;
        C303620BoT.LJFF = 0;
    }

    public static IMallDeepFeedAnimationService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMallDeepFeedAnimationService.class, false);
        if (serviceFromMap != null) {
            return (IMallDeepFeedAnimationService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.bytedance.android.ec.hybrid.service.IMallDeepFeedAnimationService
    public final void LIZJ(int i) {
        C303620BoT.LJ = i;
    }

    @Override // com.bytedance.android.ec.hybrid.service.IMallDeepFeedAnimationService
    public final void LIZLLL(int i) {
        C303620BoT.LJFF = i;
    }

    @Override // com.bytedance.android.ec.hybrid.service.IMallDeepFeedAnimationService
    public final void LJ(int i) {
        C303620BoT.LIZLLL = i;
    }

    @Override // com.bytedance.android.ec.hybrid.service.IMallDeepFeedAnimationService
    public final void LJFF(int i) {
        C303620BoT.LIZJ = i;
    }

    @Override // com.bytedance.android.ec.hybrid.service.IMallDeepFeedAnimationService
    public final void LIZIZ(Activity anchorActivity) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(anchorActivity, "anchorActivity");
        Lazy lazy = TransitionAnimationHelper.LIZ;
        final ImageView imageViewLIZLLL = TransitionAnimationHelper.LIZLLL(anchorActivity, C303620BoT.LIZ, true);
        final ImageView imageViewLIZLLL2 = TransitionAnimationHelper.LIZLLL(anchorActivity, C303620BoT.LIZIZ, false);
        int i = C303620BoT.LIZJ;
        int i2 = C303620BoT.LIZLLL;
        int i3 = C303620BoT.LJ;
        int i4 = C303620BoT.LJFF;
        if (imageViewLIZLLL2 != null && imageViewLIZLLL != null && i > 0 && i2 > 0 && i3 > 0 && i4 > 0) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(anchorActivity.getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
            final View viewFindViewById = anchorActivity.findViewById(R.id.content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            anchorActivity.overridePendingTransition(0, 0);
            int[] iArr = new int[2];
            if (imageViewLIZLLL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(imageViewLIZLLL, iArr);
                imageViewLIZLLL.setPivotX(0.0f);
                imageViewLIZLLL.setPivotY(0.0f);
                imageViewLIZLLL.setTranslationX(C303620BoT.LIZJ - iArr[0]);
                imageViewLIZLLL.setTranslationY(C303620BoT.LIZLLL - iArr[1]);
                imageViewLIZLLL.setAlpha(1.0f);
                imageViewLIZLLL.setVisibility(8);
            }
            boolean z = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup;
            if (z) {
                ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                if (viewGroup2 != null) {
                    viewGroup2.addView(imageViewLIZLLL2, 0);
                }
                if (z && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                    viewGroup.addView(imageViewLIZLLL, 1);
                }
            }
            ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0BoR
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        float f;
                        float f2;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate;
                        ViewPropertyAnimator viewPropertyAnimatorAlpha;
                        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
                        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
                        ViewPropertyAnimator viewPropertyAnimatorScaleX;
                        ViewPropertyAnimator viewPropertyAnimatorScaleY;
                        ViewPropertyAnimator duration;
                        ViewPropertyAnimator interpolator;
                        ViewPropertyAnimator listener;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
                        ViewPropertyAnimator viewPropertyAnimatorTranslationX2;
                        ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
                        ViewPropertyAnimator viewPropertyAnimatorScaleX2;
                        ViewPropertyAnimator viewPropertyAnimatorScaleY2;
                        ViewPropertyAnimator duration2;
                        ViewPropertyAnimator interpolator2;
                        ViewTreeObserver viewTreeObserver2 = viewFindViewById.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                        }
                        int[] iArr2 = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewById, iArr2);
                        float fMax = C303620BoT.LJ / Math.max(viewFindViewById.getMeasuredWidth(), 1);
                        float fMax2 = C303620BoT.LJFF / Math.max(viewFindViewById.getMeasuredHeight(), 1);
                        float f3 = C303620BoT.LIZJ - iArr2[0];
                        float f4 = C303620BoT.LIZLLL - iArr2[1];
                        View view = viewFindViewById;
                        view.setPivotX(0.0f);
                        view.setPivotY(0.0f);
                        view.setScaleX(fMax);
                        view.setScaleY(fMax2);
                        view.setTranslationX(f3);
                        view.setTranslationY(f4);
                        view.setAlpha(0.0f);
                        if (fMax > 0.0f) {
                            f = 1 / fMax;
                        } else {
                            f = 1.0f;
                        }
                        if (fMax2 > 0.0f) {
                            f2 = 1 / fMax2;
                        } else {
                            f2 = 1.0f;
                        }
                        ImageView imageView = imageViewLIZLLL;
                        if (imageView != null && (viewPropertyAnimatorAnimate2 = imageView.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null && (viewPropertyAnimatorTranslationX2 = viewPropertyAnimatorAlpha2.translationX(0.0f)) != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorTranslationX2.translationY(0.0f)) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorTranslationY2.scaleX(f)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(f2)) != null && (duration2 = viewPropertyAnimatorScaleY2.setDuration(343L)) != null && (interpolator2 = duration2.setInterpolator(new InterpolatorC616690O0q(2.0f))) != null) {
                            final ImageView imageView2 = imageViewLIZLLL;
                            final ImageView imageView3 = imageViewLIZLLL2;
                            ViewPropertyAnimator listener2 = interpolator2.setListener(new Animator.AnimatorListener() { // from class: X.0BoQ
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    imageView2.setVisibility(0);
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    UIToolsKt.LIZIZ(imageView2);
                                    ImageView imageView4 = imageView3;
                                    if (imageView4 != null) {
                                        UIToolsKt.LIZIZ(imageView4);
                                    }
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    UIToolsKt.LIZIZ(imageView2);
                                    ImageView imageView4 = imageView3;
                                    if (imageView4 != null) {
                                        UIToolsKt.LIZIZ(imageView4);
                                    }
                                }
                            });
                            if (listener2 != null) {
                                listener2.start();
                            }
                        }
                        View view2 = viewFindViewById;
                        if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAlpha.translationX(0.0f)) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorTranslationX.translationY(0.0f)) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorTranslationY.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(343L)) != null && (interpolator = duration.setInterpolator(new InterpolatorC616690O0q(2.0f))) != null && (listener = interpolator.setListener(new Animator.AnimatorListener() { // from class: X.0BoS
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }
                        })) != null) {
                            listener.start();
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.service.IMallDeepFeedAnimationService
    public final boolean LJI(final Activity anchorActivity) {
        float f;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
        ViewPropertyAnimator viewPropertyAnimatorScaleX2;
        ViewPropertyAnimator viewPropertyAnimatorScaleY2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator interpolator2;
        ViewPropertyAnimator listener2;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(anchorActivity, "anchorActivity");
        Lazy lazy = TransitionAnimationHelper.LIZ;
        ImageView imageViewLIZLLL = TransitionAnimationHelper.LIZLLL(anchorActivity, C303620BoT.LIZ, true);
        ImageView imageViewLIZLLL2 = TransitionAnimationHelper.LIZLLL(anchorActivity, C303620BoT.LIZIZ, false);
        int i = C303620BoT.LIZJ;
        int i2 = C303620BoT.LIZLLL;
        int i3 = C303620BoT.LJ;
        int i4 = C303620BoT.LJFF;
        if (imageViewLIZLLL2 != null && imageViewLIZLLL != null && i > 0 && i2 > 0 && i3 > 0 && i4 > 0) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(anchorActivity.getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
            View viewFindViewById = anchorActivity.findViewById(R.id.content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            boolean z = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup;
            if (z) {
                ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                if (viewGroup2 != null) {
                    viewGroup2.addView(imageViewLIZLLL2, 0);
                }
                if (z && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                    viewGroup.addView(imageViewLIZLLL, 1);
                }
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewById, iArr);
            float fMax = C303620BoT.LJ / Math.max(viewFindViewById.getMeasuredWidth(), 1);
            float fMax2 = C303620BoT.LJFF / Math.max(viewFindViewById.getMeasuredHeight(), 1);
            float f2 = C303620BoT.LIZJ - iArr[0];
            float f3 = C303620BoT.LIZLLL - iArr[1];
            int screenWidth = (UIUtils.getScreenWidth(anchorActivity) * 3) / 2;
            float fMax3 = Math.max(screenWidth, 1) / C303620BoT.LJFF;
            float measuredHeight = (viewFindViewById.getMeasuredHeight() - screenWidth) / 2.0f;
            if (fMax > 0.0f) {
                f = 1 / fMax;
            } else {
                f = 1.0f;
            }
            if (imageViewLIZLLL != null) {
                imageViewLIZLLL.setPivotX(0.0f);
                imageViewLIZLLL.setPivotY(0.0f);
                imageViewLIZLLL.setScaleX(f);
                imageViewLIZLLL.setScaleY(fMax3);
                imageViewLIZLLL.setTranslationY(measuredHeight);
                imageViewLIZLLL.setAlpha(0.0f);
            }
            viewFindViewById.setPivotX(0.0f);
            viewFindViewById.setPivotY(0.0f);
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = viewFindViewById.animate();
            if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null && (viewPropertyAnimatorTranslationX2 = viewPropertyAnimatorAlpha2.translationX(f2)) != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorTranslationX2.translationY(f3)) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorTranslationY2.scaleX(fMax)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(fMax2)) != null && (duration2 = viewPropertyAnimatorScaleY2.setDuration(343L)) != null && (interpolator2 = duration2.setInterpolator(new InterpolatorC616690O0q(2.0f))) != null && (listener2 = interpolator2.setListener(new Animator.AnimatorListener() { // from class: X.03Yz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    anchorActivity.finish();
                    anchorActivity.overridePendingTransition(0, com.ss.android.ugc.aweme.R.anim.__res_0x7f010418);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    anchorActivity.finish();
                    anchorActivity.overridePendingTransition(0, com.ss.android.ugc.aweme.R.anim.__res_0x7f010418);
                }
            })) != null) {
                listener2.start();
            }
            if (imageViewLIZLLL != null && (viewPropertyAnimatorAnimate = imageViewLIZLLL.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAlpha.translationX(C303620BoT.LIZJ)) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorTranslationX.translationY(C303620BoT.LIZLLL)) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorTranslationY.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(343L)) != null && (interpolator = duration.setInterpolator(new InterpolatorC616690O0q(2.0f))) != null && (listener = interpolator.setListener(new Animator.AnimatorListener() { // from class: X.0BoU
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            })) != null) {
                listener.start();
            }
            return true;
        }
        anchorActivity.finish();
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.service.IMallDeepFeedAnimationService
    public final ImageView LIZ(Activity activity, Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy lazy = TransitionAnimationHelper.LIZ;
        return TransitionAnimationHelper.LIZLLL(activity, bitmap, z);
    }
}
