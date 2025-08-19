package X;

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
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BoV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303640BoV {
    public static Bitmap LIZ;
    public static Bitmap LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static int LJFF;

    public static boolean LIZ(ImageView imageView, ImageView imageView2, int i, int i2, int i3, int i4) {
        return imageView != null && imageView2 != null && i > 0 && i2 > 0 && i3 > 0 && i4 > 0;
    }

    public static void LIZIZ() {
        LIZ = null;
        LIZIZ = null;
        LIZJ = 0;
        LIZLLL = 0;
        LJ = 0;
        LJFF = 0;
    }

    public static void LIZJ(Activity anchorActivity, final ImageView imageView, final ImageView imageView2, final int i, final int i2, final int i3, final int i4) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(anchorActivity, "anchorActivity");
        if (!LIZ(imageView, imageView2, i, i2, i3, i4)) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(anchorActivity.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        final View viewFindViewById = anchorActivity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        anchorActivity.overridePendingTransition(0, 0);
        int[] iArr = new int[2];
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(imageView2, iArr);
            imageView2.setPivotX(0.0f);
            imageView2.setPivotY(0.0f);
            imageView2.setTranslationX(i - iArr[0]);
            imageView2.setTranslationY(i2 - iArr[1]);
            imageView2.setAlpha(1.0f);
            imageView2.setVisibility(8);
        }
        boolean z = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup;
        if (z) {
            ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            if (viewGroup2 != null) {
                viewGroup2.addView(imageView, 0);
            }
            if (z && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                viewGroup.addView(imageView2, 1);
            }
        }
        ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0Bcl
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    float f;
                    float f2;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate;
                    ViewPropertyAnimator viewPropertyAnimatorTranslationX;
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY;
                    ViewPropertyAnimator viewPropertyAnimatorScaleX;
                    ViewPropertyAnimator viewPropertyAnimatorScaleY;
                    ViewPropertyAnimator interpolator;
                    ViewPropertyAnimator duration;
                    ViewPropertyAnimator listener;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                    ViewPropertyAnimator viewPropertyAnimatorAlpha;
                    ViewPropertyAnimator interpolator2;
                    ViewPropertyAnimator duration2;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate3;
                    ViewPropertyAnimator viewPropertyAnimatorAlpha2;
                    ViewPropertyAnimator viewPropertyAnimatorTranslationX2;
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
                    ViewPropertyAnimator viewPropertyAnimatorScaleX2;
                    ViewPropertyAnimator viewPropertyAnimatorScaleY2;
                    ViewPropertyAnimator interpolator3;
                    ViewPropertyAnimator duration3;
                    ViewTreeObserver viewTreeObserver2 = viewFindViewById.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    int[] iArr2 = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewById, iArr2);
                    float fMax = i3 / Math.max(viewFindViewById.getMeasuredWidth(), 1);
                    float fMax2 = i4 / Math.max(viewFindViewById.getMeasuredHeight(), 1);
                    float f3 = i - iArr2[0];
                    float f4 = i2 - iArr2[1];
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
                    ImageView imageView3 = imageView2;
                    if (imageView3 != null && (viewPropertyAnimatorAnimate3 = imageView3.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate3.alpha(0.0f)) != null && (viewPropertyAnimatorTranslationX2 = viewPropertyAnimatorAlpha2.translationX(0.0f)) != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorTranslationX2.translationY(0.0f)) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorTranslationY2.scaleX(f)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(f2)) != null && (interpolator3 = viewPropertyAnimatorScaleY2.setInterpolator(new InterpolatorC291810BPc(0.0f, 0.45f, 0.25f))) != null && (duration3 = interpolator3.setDuration(300L)) != null) {
                        final ImageView imageView4 = imageView2;
                        final ImageView imageView5 = imageView;
                        ViewPropertyAnimator listener2 = duration3.setListener(new Animator.AnimatorListener() { // from class: X.0Bcm
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                ExtensionsKt.visible(imageView4);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LJIILJJIL(imageView4);
                                ImageView imageView6 = imageView5;
                                if (imageView6 != null) {
                                    com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LJIILJJIL(imageView6);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LJIILJJIL(imageView4);
                                ImageView imageView6 = imageView5;
                                if (imageView6 != null) {
                                    com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LJIILJJIL(imageView6);
                                }
                            }
                        });
                        if (listener2 != null) {
                            listener2.start();
                        }
                    }
                    View view2 = viewFindViewById;
                    if (view2 != null && (viewPropertyAnimatorAnimate2 = view2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (interpolator2 = viewPropertyAnimatorAlpha.setInterpolator(new InterpolatorC291810BPc(0.0f, 0.45f, 0.25f))) != null && (duration2 = interpolator2.setDuration(150L)) != null) {
                        duration2.start();
                    }
                    View view3 = viewFindViewById;
                    if (view3 != null && (viewPropertyAnimatorAnimate = view3.animate()) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(0.0f)) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorTranslationX.translationY(0.0f)) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorTranslationY.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (interpolator = viewPropertyAnimatorScaleY.setInterpolator(new InterpolatorC291810BPc(0.0f, 0.45f, 0.25f))) != null && (duration = interpolator.setDuration(300L)) != null && (listener = duration.setListener(new Animator.AnimatorListener() { // from class: X.0Bcn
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

    public static void LIZLLL(final Activity anchorActivity, ImageView imageView, ImageView imageView2, int i, int i2, int i3, int i4) {
        ViewGroup viewGroup;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
        ViewPropertyAnimator viewPropertyAnimatorScaleX2;
        ViewPropertyAnimator viewPropertyAnimatorScaleY2;
        ViewPropertyAnimator interpolator2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator listener2;
        Intrinsics.checkNotNullParameter(anchorActivity, "anchorActivity");
        if (!LIZ(imageView, imageView2, i, i2, i3, i4)) {
            anchorActivity.finish();
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(anchorActivity.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        View viewFindViewById = anchorActivity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        boolean z = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup;
        ViewGroup viewGroup2 = null;
        if (z) {
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.addView(imageView, 0);
        }
        if (z) {
            viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        }
        if (viewGroup2 != null) {
            viewGroup2.addView(imageView2, 1);
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewById, iArr);
        float fMax = i3 / Math.max(viewFindViewById.getMeasuredWidth(), 1);
        float fMax2 = i4 / Math.max(viewFindViewById.getMeasuredHeight(), 1);
        float f = i - iArr[0];
        float f2 = i2 - iArr[1];
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = viewFindViewById.animate();
        if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null && (viewPropertyAnimatorTranslationX2 = viewPropertyAnimatorAlpha2.translationX(f)) != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorTranslationX2.translationY(f2)) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorTranslationY2.scaleX(fMax)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(fMax2)) != null && (interpolator2 = viewPropertyAnimatorScaleY2.setInterpolator(new InterpolatorC291810BPc(0.0f, 0.45f, 0.25f))) != null && (duration2 = interpolator2.setDuration(230L)) != null && (listener2 = duration2.setListener(new Animator.AnimatorListener() { // from class: X.03Z1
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
                anchorActivity.overridePendingTransition(0, com.ss.android.ugc.aweme.R.anim.__res_0x7f010419);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                anchorActivity.finish();
                anchorActivity.overridePendingTransition(0, com.ss.android.ugc.aweme.R.anim.__res_0x7f010419);
            }
        })) != null) {
            listener2.start();
        }
        if (imageView2 != null && (viewPropertyAnimatorAnimate = imageView2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAlpha.translationX(f)) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorTranslationX.translationY(f2)) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorTranslationY.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (interpolator = viewPropertyAnimatorScaleY.setInterpolator(new InterpolatorC291810BPc(0.0f, 0.45f, 0.25f))) != null && (duration = interpolator.setDuration(230L)) != null && (listener = duration.setListener(new Animator.AnimatorListener() { // from class: X.0BoW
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
    }
}
