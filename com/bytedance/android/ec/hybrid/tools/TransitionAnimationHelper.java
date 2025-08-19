package com.bytedance.android.ec.hybrid.tools;

import X.C0N43;
import X.C0N44;
import X.C599430NWg;
import X.InterpolatorC616690O0q;
import android.R;
import android.animation.Animator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.tools.UIToolsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TransitionAnimationHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(101));

    public static boolean LIZ(ImageView imageView, int i, int i2, int i3, int i4) {
        return imageView != null && i > 0 && i2 > 0 && i3 > 0 && i4 > 0;
    }

    public static void LIZIZ(Window window, Bitmap bitmap, C0N43 c0n43, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(window, bitmap, c0n43, transmitHandler);
            return;
        }
        Object[] objArr = {window, bitmap, c0n43, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(window, bitmap, c0n43, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(970130291);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(window, bitmap, c0n43, transmitHandler);
    }

    public static void LIZJ(Window window, Rect rect, Bitmap bitmap, C0N44 c0n44, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(window, rect, bitmap, c0n44, transmitHandler);
            return;
        }
        Object[] objArr = {window, rect, bitmap, c0n44, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(window, rect, bitmap, c0n44, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(970130291);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(window, rect, bitmap, c0n44, transmitHandler);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0N43] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0N44] */
    public static void LJII(View mainContainerView, final String type) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(mainContainerView, "mainContainerView");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                if (((Boolean) LIZ.getValue()).booleanValue()) {
                    ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.event.mallCardClickAnimation", "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enable", Boolean.TRUE)), true, false));
                }
                Rect rect = new Rect();
                boolean globalVisibleRect = mainContainerView.getGlobalVisibleRect(rect);
                Activity activityLIZ = C599430NWg.LIZ(mainContainerView.getContext());
                if (globalVisibleRect && activityLIZ != null) {
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLIZ.getWindow()).getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLIZ.getWindow()).getHeight(), Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Window window = activityLIZ.getWindow();
                    ?? r2 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0N43
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) {
                            IHybridHostService iHybridHostServiceObtainECHostService;
                            IHybridLynxHostService hybridLynxHostService;
                            if (i == 0 && (iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService()) != null && (hybridLynxHostService = iHybridHostServiceObtainECHostService.getHybridLynxHostService()) != null) {
                                hybridLynxHostService.setGylActivityBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, type);
                            }
                        }
                    };
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "TransitionAnimationHelper_sendBitmap");
                    LIZIZ(window, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, r2, transmitHandler);
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(rect.width(), rect.height(), Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                    Window window2 = activityLIZ.getWindow();
                    ?? r22 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0N44
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) {
                            IHybridHostService iHybridHostServiceObtainECHostService;
                            IHybridLynxHostService hybridLynxHostService;
                            if (i == 0 && (iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService()) != null && (hybridLynxHostService = iHybridHostServiceObtainECHostService.getHybridLynxHostService()) != null) {
                                hybridLynxHostService.setGylItemViewBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, type);
                            }
                        }
                    };
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler2, "TransitionAnimationHelper_sendBitmap");
                    LIZJ(window2, rect, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, r22, transmitHandler2);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.t.tra64", "senbit", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
    }

    public static ImageView LIZLLL(Activity activity, Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (bitmap == null) {
            return null;
        }
        ImageView imageView = new ImageView(activity);
        imageView.setImageBitmap(bitmap);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams(-2, -2));
        if (z) {
            LJIIIIZZ(12.0f, imageView, false);
        }
        return imageView;
    }

    public static void LJIIIIZZ(float f, View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        final float fDip2Px = UIUtils.dip2Px(view.getContext(), f);
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08L1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), fDip2Px);
            }
        });
        view.setClipToOutline(true);
        if (f == 0.0f && z) {
            view.setClipToOutline(false);
        }
    }

    public static void LJI(Activity targetActivity, ImageView imageView, ImageView imageView2, int i, int i2, int i3, int i4, long j, float f, final Animator.AnimatorListener animatorListener) {
        ViewGroup viewGroup;
        float f2;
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
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        if (LIZ(imageView, i, i2, i3, i4)) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(targetActivity.getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
            View viewFindViewById = targetActivity.findViewById(R.id.content);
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
            float f3 = i4;
            float fMax2 = f3 / Math.max(viewFindViewById.getMeasuredHeight(), 1);
            float f4 = i - iArr[0];
            float f5 = i2 - iArr[1];
            int screenWidth = (UIUtils.getScreenWidth(targetActivity) * 3) / 2;
            float fMax3 = Math.max(screenWidth, 1) / f3;
            float measuredHeight = (viewFindViewById.getMeasuredHeight() - screenWidth) / 2.0f;
            if (fMax > 0.0f) {
                f2 = 1 / fMax;
            } else {
                f2 = 1.0f;
            }
            imageView2.setPivotX(0.0f);
            imageView2.setPivotY(0.0f);
            imageView2.setScaleX(f2);
            imageView2.setScaleY(fMax3);
            imageView2.setTranslationY(measuredHeight);
            imageView2.setAlpha(0.0f);
            viewFindViewById.setPivotX(0.0f);
            viewFindViewById.setPivotY(0.0f);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = viewFindViewById.animate();
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (viewPropertyAnimatorTranslationX2 = viewPropertyAnimatorAlpha2.translationX(f4)) != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorTranslationX2.translationY(f5)) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorTranslationY2.scaleX(fMax)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(fMax2)) != null && (interpolator2 = viewPropertyAnimatorScaleY2.setInterpolator(new InterpolatorC616690O0q(f))) != null && (duration2 = interpolator2.setDuration(j)) != null && (listener2 = duration2.setListener(new Animator.AnimatorListener() { // from class: X.03rj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationCancel(animation);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationEnd(animation);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationRepeat(animation);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationStart(animation);
                    }
                }
            })) != null) {
                listener2.start();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = imageView2.animate();
            if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAlpha.translationX(i)) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorTranslationX.translationY(i2)) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorTranslationY.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (interpolator = viewPropertyAnimatorScaleY.setInterpolator(new InterpolatorC616690O0q(f))) != null && (duration = interpolator.setDuration(j)) != null && (listener = duration.setListener(new Animator.AnimatorListener() { // from class: X.0O0r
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
                return;
            }
            return;
        }
        targetActivity.finish();
    }

    public static void LJ(final float f, final int i, final int i2, final int i3, final int i4, final long j, final Animator.AnimatorListener animatorListener, final Activity targetActivity, final View targetView, final View view, final ImageView imageView, final ImageView imageView2) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (!LIZ(imageView, i, i2, i3, i4)) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(targetActivity.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        targetActivity.overridePendingTransition(0, 0);
        boolean z = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup;
        ViewGroup viewGroup2 = null;
        if (z && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            viewGroup.addView(imageView, 0);
        }
        int[] iArr = new int[2];
        if (imageView2 != null) {
            if (z) {
                viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            }
            if (viewGroup2 != null) {
                viewGroup2.addView(imageView2, 1);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(imageView2, iArr);
            imageView2.setPivotX(0.0f);
            imageView2.setPivotY(0.0f);
            imageView2.setTranslationX(i - iArr[0]);
            imageView2.setTranslationY(i2 - iArr[1]);
            imageView2.setAlpha(1.0f);
            targetView.setAlpha(0.0f);
        }
        ViewTreeObserver viewTreeObserver = targetView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0BjA
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    float f2;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate;
                    ViewPropertyAnimator viewPropertyAnimatorAlpha;
                    ViewPropertyAnimator viewPropertyAnimatorTranslationX;
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY;
                    ViewPropertyAnimator viewPropertyAnimatorScaleX;
                    ViewPropertyAnimator viewPropertyAnimatorScaleY;
                    ViewPropertyAnimator interpolator;
                    ViewPropertyAnimator duration;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                    ViewPropertyAnimator viewPropertyAnimatorAlpha2;
                    ViewPropertyAnimator duration2;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate3;
                    ViewPropertyAnimator viewPropertyAnimatorTranslationX2;
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
                    ViewPropertyAnimator viewPropertyAnimatorScaleX2;
                    ViewPropertyAnimator viewPropertyAnimatorScaleY2;
                    ViewPropertyAnimator interpolator2;
                    ViewPropertyAnimator duration3;
                    ViewPropertyAnimator listener;
                    ViewTreeObserver viewTreeObserver2 = targetView.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    int[] iArr2 = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(targetView, iArr2);
                    float fMax = i3 / Math.max(targetView.getMeasuredWidth(), 1);
                    float f3 = i - iArr2[0];
                    float f4 = i2 - iArr2[1];
                    View view2 = targetView;
                    view2.setPivotX(0.0f);
                    view2.setPivotY(0.0f);
                    view2.setScaleX(fMax);
                    view2.setScaleY(i4 / Math.max(targetView.getMeasuredHeight(), 1));
                    view2.setTranslationX(f3);
                    view2.setTranslationY(f4);
                    int screenWidth = (UIUtils.getScreenWidth(targetActivity) * 3) / 2;
                    float fMax2 = Math.max(screenWidth, 1) / i4;
                    float measuredHeight = (targetView.getMeasuredHeight() - screenWidth) / 2.0f;
                    if (fMax > 0.0f) {
                        f2 = 1 / fMax;
                    } else {
                        f2 = 1.0f;
                    }
                    ImageView imageView3 = imageView2;
                    if (imageView3 != null && (viewPropertyAnimatorAnimate3 = imageView3.animate()) != null && (viewPropertyAnimatorTranslationX2 = viewPropertyAnimatorAnimate3.translationX(0.0f)) != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorTranslationX2.translationY(measuredHeight)) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorTranslationY2.scaleX(f2)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(fMax2)) != null && (interpolator2 = viewPropertyAnimatorScaleY2.setInterpolator(new InterpolatorC616690O0q(f))) != null && (duration3 = interpolator2.setDuration(j)) != null && (listener = duration3.setListener(new Animator.AnimatorListener() { // from class: X.0BjB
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
                    ImageView imageView4 = imageView2;
                    if (imageView4 != null && (viewPropertyAnimatorAnimate2 = imageView4.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(j / 2)) != null) {
                        duration2.start();
                    }
                    View view3 = targetView;
                    if (view3 != null && (viewPropertyAnimatorAnimate = view3.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAlpha.translationX(0.0f)) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorTranslationX.translationY(0.0f)) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorTranslationY.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (interpolator = viewPropertyAnimatorScaleY.setInterpolator(new InterpolatorC616690O0q(f))) != null && (duration = interpolator.setDuration(j)) != null) {
                        final Animator.AnimatorListener animatorListener2 = animatorListener;
                        final ImageView imageView5 = imageView2;
                        final ImageView imageView6 = imageView;
                        ViewPropertyAnimator listener2 = duration.setListener(new Animator.AnimatorListener() { // from class: X.0BoN
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Animator.AnimatorListener animatorListener3 = animatorListener2;
                                if (animatorListener3 != null) {
                                    animatorListener3.onAnimationRepeat(animation);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Animator.AnimatorListener animatorListener3 = animatorListener2;
                                if (animatorListener3 != null) {
                                    animatorListener3.onAnimationStart(animation);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                ImageView imageView7 = imageView5;
                                if (imageView7 != null) {
                                    UIToolsKt.LIZIZ(imageView7);
                                }
                                ImageView imageView8 = imageView6;
                                if (imageView8 != null) {
                                    UIToolsKt.LIZIZ(imageView8);
                                }
                                Animator.AnimatorListener animatorListener3 = animatorListener2;
                                if (animatorListener3 != null) {
                                    animatorListener3.onAnimationCancel(animation);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                ImageView imageView7 = imageView5;
                                if (imageView7 != null) {
                                    UIToolsKt.LIZIZ(imageView7);
                                }
                                ImageView imageView8 = imageView6;
                                if (imageView8 != null) {
                                    UIToolsKt.LIZIZ(imageView8);
                                }
                                Animator.AnimatorListener animatorListener3 = animatorListener2;
                                if (animatorListener3 != null) {
                                    animatorListener3.onAnimationEnd(animation);
                                }
                            }
                        });
                        if (listener2 != null) {
                            listener2.start();
                        }
                    }
                    View view4 = view;
                    if (view4 != null) {
                        long j2 = j;
                        view4.setAlpha(0.0f);
                        view4.animate().alpha(1.0f).setDuration(j2 / 2).start();
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
    }
}
