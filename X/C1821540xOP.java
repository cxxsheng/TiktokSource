package X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.floatwindow.MovedFrameLayout;
import com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout;
import com.bytedance.android.xr.business.preview.AvCallPreviewConfig;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0xOP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821540xOP {
    public static final C1821540xOP LIZ = new C1821540xOP();
    public static final long LIZIZ = 460;
    public static final long LIZJ = 460;

    static {
        Intrinsics.checkNotNullExpressionValue(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f), "create(...)");
    }

    public static void LJIIIZ(float f, View view) {
        if (!Float.isNaN(f) && f < Float.MAX_VALUE && f > 0.0f) {
            view.setScaleX(f);
        }
    }

    public static void LJIIJ(float f, View view) {
        if (!Float.isNaN(f) && f < Float.MAX_VALUE && f > 0.0f) {
            view.setScaleY(f);
        }
    }

    public static void LJI(View floatingView, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(floatingView, "floatingView");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animateHalfTranslate, transTop = ");
        sb.append(z2);
        sb.append(", floatingView = ");
        sb.append(floatingView);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallPreviewZoomHelper", StringBuilderCache.release(sb), 1);
        if (z) {
            Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
            ViewPropertyAnimator viewPropertyAnimatorAnimate = floatingView.animate();
            int height = floatingView.getHeight();
            if (z2) {
                height = -height;
            }
            viewPropertyAnimatorAnimate.translationY(height / 4.0f);
            viewPropertyAnimatorAnimate.translationX(0.0f);
            viewPropertyAnimatorAnimate.setInterpolator(interpolatorCreate);
            viewPropertyAnimatorAnimate.setDuration(LIZIZ);
            viewPropertyAnimatorAnimate.start();
            return;
        }
        floatingView.animate().cancel();
        int height2 = floatingView.getHeight();
        if (z2) {
            height2 = -height2;
        }
        floatingView.setTranslationY(height2 / 4.0f);
        floatingView.setTranslationX(0.0f);
        LJIIIZ(1.0f, floatingView);
        LJIIJ(0.5f, floatingView);
    }

    public static void LJII(final View floatingView, float f, float f2) {
        Intrinsics.checkNotNullParameter(floatingView, "floatingView");
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        floatingView.animate().cancel();
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 0.2383808f;
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        floatRef2.element = floatingView.getScaleY();
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = floatingView.animate();
        viewPropertyAnimatorAnimate.scaleY(floatRef.element);
        viewPropertyAnimatorAnimate.scaleX(0.24f);
        viewPropertyAnimatorAnimate.setInterpolator(interpolatorCreate);
        viewPropertyAnimatorAnimate.setDuration(LIZIZ);
        viewPropertyAnimatorAnimate.translationX(f - (floatingView.getWidth() / 2.0f));
        viewPropertyAnimatorAnimate.translationY(f2 - (floatingView.getHeight() / 2.0f));
        viewPropertyAnimatorAnimate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xOq
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                float scaleY = floatingView.getScaleY();
                float f3 = floatRef2.element;
                float f4 = (scaleY - f3) / (floatRef.element - f3);
                floatingView.setAlpha(1.0f - RangesKt___RangesKt.coerceAtMost(1.0f, ((C1821540xOP.LIZIZ * 1.0f) / C1821540xOP.LIZJ) * f4));
                if (f4 == 1.0f) {
                    viewPropertyAnimatorAnimate.setUpdateListener(null);
                    C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                    View view = floatingView;
                    c1821540xOP.getClass();
                    C1821540xOP.LJIIJ(0.2383808f, view);
                    C1821540xOP.LJIIIZ(0.24f, floatingView);
                    floatingView.setAlpha(0.0f);
                }
            }
        });
        viewPropertyAnimatorAnimate.start();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.view.View] */
    public static void LIZIZ(final C1821610xOW floatingView, final int i, final int i2, boolean z) {
        Intrinsics.checkNotNullParameter(floatingView, "floatingView");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animToFullScreen, floatingView = ");
        sb.append(floatingView);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallPreviewZoomHelper", StringBuilderCache.release(sb), 1);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatingView, R.id.qpa);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatingView, R.id.bcf);
        if (z) {
            Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
            floatingView.animate().cancel();
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = floatingView.getScaleY();
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            floatRef2.element = 1.0f;
            final Ref.FloatRef floatRef3 = new Ref.FloatRef();
            floatRef3.element = floatingView.getCornerRadius();
            final Ref.FloatRef floatRef4 = new Ref.FloatRef();
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = floatingView.animate();
            viewPropertyAnimatorAnimate.scaleY(floatRef2.element);
            viewPropertyAnimatorAnimate.scaleX(1.0f);
            viewPropertyAnimatorAnimate.setInterpolator(interpolatorCreate);
            viewPropertyAnimatorAnimate.setDuration(LIZIZ);
            viewPropertyAnimatorAnimate.translationY(0.0f);
            viewPropertyAnimatorAnimate.translationX(0.0f);
            viewPropertyAnimatorAnimate.start();
            if (floatingView.getChildCount() > 0) {
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = floatingView.getWidth();
                final Ref.IntRef intRef2 = new Ref.IntRef();
                intRef2.element = (int) (((floatingView.getWidth() * i2) * 1.0f) / i);
                viewPropertyAnimatorAnimate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xOV
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        int width;
                        int height;
                        Intrinsics.checkNotNullParameter(it, "it");
                        float scaleY = floatingView.getScaleY();
                        float f = floatRef.element;
                        float f2 = (scaleY - f) / (floatRef2.element - f);
                        View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        if (view != null) {
                            width = view.getWidth();
                        } else {
                            width = 0;
                        }
                        View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        if (view2 != null) {
                            height = view2.getHeight();
                        } else {
                            height = 0;
                        }
                        if (width <= 0 || height <= 0) {
                            height = i2;
                            width = i;
                        }
                        float f3 = 1;
                        float f4 = f3 - f2;
                        float f5 = ((((intRef2.element * 2.0f) / height) - f3) * f4) + f3;
                        float f6 = f3 + ((((intRef.element * 1.0f) / width) - f3) * f4);
                        if (!Float.isNaN(f5) && !Float.isNaN(f6)) {
                            View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            if (view3 != null) {
                                C1821540xOP.LIZ.getClass();
                                C1821540xOP.LJIIJ(f5, view3);
                            }
                            View view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            if (view4 != null) {
                                C1821540xOP.LIZ.getClass();
                                C1821540xOP.LJIIIZ(f6, view4);
                            }
                            View view5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            if (view5 != null) {
                                C1821540xOP.LIZ.getClass();
                                C1821540xOP.LJIIJ(1.0f, view5);
                            }
                            View view6 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            if (view6 != null) {
                                C1821540xOP.LIZ.getClass();
                                C1821540xOP.LJIIIZ(1.0f, view6);
                            }
                        }
                        MovedFrameLayout movedFrameLayout = floatingView;
                        float f7 = floatRef3.element;
                        movedFrameLayout.setCornerRadius(f7 + ((floatRef4.element - f7) * f2));
                        if (f2 == 1.0f) {
                            floatingView.setScaleX(1.0f);
                            floatingView.setScaleY(1.0f);
                            viewPropertyAnimatorAnimate.setUpdateListener(null);
                        }
                    }
                });
                floatingView.LJIIIZ(false);
                return;
            }
            return;
        }
        LJIIJ(1.0f, floatingView);
        LJIIIZ(1.0f, floatingView);
        floatingView.setTranslationY(0.0f);
        floatingView.setTranslationX(0.0f);
        floatingView.setCornerRadius(0.0f);
        if (floatingView.getChildCount() <= 0) {
            return;
        }
        int childCount = floatingView.getChildCount();
        if (childCount >= 0) {
            int i3 = 0;
            while (true) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? childAt = floatingView.getChildAt(i3);
                objectRef.element = childAt;
                if (childAt instanceof FrameLayout) {
                    TimonTransmit.android_view_View_post(childAt, new Runnable() { // from class: X.0xPF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                            View view = objectRef.element;
                            c1821540xOP.getClass();
                            C1821540xOP.LJIIJ(1.0f, view);
                            C1821540xOP.LJIIIZ(1.0f, objectRef.element);
                        }
                    });
                }
                if (i3 == childCount) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        floatingView.LJIIIZ(false);
    }

    public static void LJIIIIZZ(final View floatingView, float f, float f2, boolean z, final Function0 function0) {
        Intrinsics.checkNotNullParameter(floatingView, "floatingView");
        floatingView.animate().cancel();
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        floatingView.setTranslationX(f);
        floatingView.setTranslationY(f2);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = floatingView.getScaleY();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        floatRef2.element = 0.5f;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = floatingView.animate();
        viewPropertyAnimatorAnimate.scaleY(floatRef2.element);
        viewPropertyAnimatorAnimate.scaleX(1.0f);
        viewPropertyAnimatorAnimate.translationX(0.0f);
        int height = floatingView.getHeight();
        if (z) {
            height = -height;
        }
        viewPropertyAnimatorAnimate.translationY(height / 4.0f);
        viewPropertyAnimatorAnimate.setInterpolator(interpolatorCreate);
        viewPropertyAnimatorAnimate.setDuration(LIZIZ);
        viewPropertyAnimatorAnimate.start();
        viewPropertyAnimatorAnimate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xOk
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                float scaleY = floatingView.getScaleY();
                float f3 = floatRef.element;
                float f4 = (scaleY - f3) / (floatRef2.element - f3);
                floatingView.setAlpha(RangesKt___RangesKt.coerceAtMost(1.0f, ((C1821540xOP.LIZIZ * 1.0f) / C1821540xOP.LIZJ) * f4));
                if (f4 == 1.0f) {
                    viewPropertyAnimatorAnimate.setUpdateListener(null);
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    floatingView.setScaleX(1.0f);
                    floatingView.setScaleY(0.5f);
                }
            }
        });
    }

    public static void LIZ(final View floatingView, float f, float f2, final Function0 animateFinish, final Function0 function0) {
        float scaleX;
        Intrinsics.checkNotNullParameter(floatingView, "floatingView");
        Intrinsics.checkNotNullParameter(animateFinish, "animateFinish");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animHalfToSmallWindow, floatingView = ");
        sb.append(floatingView);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallPreviewZoomHelper", StringBuilderCache.release(sb), 1);
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatingView, R.id.qpa);
        final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatingView, R.id.bcf);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        float scaleY = 1.0f;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        floatingView.animate().cancel();
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = floatingView.getScaleY();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        floatRef2.element = 0.2383808f;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = floatingView.animate();
        viewPropertyAnimatorAnimate.scaleY(floatRef2.element);
        viewPropertyAnimatorAnimate.scaleX(0.24f);
        viewPropertyAnimatorAnimate.setInterpolator(interpolatorCreate);
        viewPropertyAnimatorAnimate.setDuration(LIZIZ);
        viewPropertyAnimatorAnimate.translationX(f - (floatingView.getWidth() / 2.0f));
        viewPropertyAnimatorAnimate.translationY(f2 - (floatingView.getHeight() / 2.0f));
        viewPropertyAnimatorAnimate.start();
        if (floatingView instanceof MovedFrameLayout) {
            final Ref.FloatRef floatRef3 = new Ref.FloatRef();
            RoundKornerFrameLayout roundKornerFrameLayout = (RoundKornerFrameLayout) floatingView;
            View childAt = roundKornerFrameLayout.getChildAt(0);
            if (childAt != null) {
                scaleX = childAt.getScaleX();
            } else {
                scaleX = 1.0f;
            }
            floatRef3.element = scaleX;
            final Ref.FloatRef floatRef4 = new Ref.FloatRef();
            View childAt2 = roundKornerFrameLayout.getChildAt(0);
            if (childAt2 != null) {
                scaleY = childAt2.getScaleY();
            }
            floatRef4.element = scaleY;
            final Ref.FloatRef floatRef5 = new Ref.FloatRef();
            floatRef5.element = roundKornerFrameLayout.getCornerRadius();
            final Ref.FloatRef floatRef6 = new Ref.FloatRef();
            AvCallPreviewConfig.LIZ.getClass();
            floatRef6.element = AvCallPreviewConfig.LJI;
            viewPropertyAnimatorAnimate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xOT
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    float scaleY2 = floatingView.getScaleY();
                    float f3 = floatRef.element;
                    float f4 = (scaleY2 - f3) / (floatRef2.element - f3);
                    Function0<Unit> function02 = function0;
                    if (function02 != null && f4 > 0.1f) {
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        if (!booleanRef2.element) {
                            booleanRef2.element = true;
                            function02.invoke();
                        }
                    }
                    C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                    FrameLayout frameLayout2 = frameLayout;
                    Intrinsics.checkNotNull(frameLayout2);
                    float f5 = floatRef4.element;
                    c1821540xOP.getClass();
                    C1821540xOP.LJIIJ(f5 + ((1.0f - f5) * f4), frameLayout2);
                    FrameLayout frameLayout3 = frameLayout;
                    Intrinsics.checkNotNull(frameLayout3);
                    float f6 = floatRef3.element;
                    C1821540xOP.LJIIIZ(f6 + ((1.0f - f6) * f4), frameLayout3);
                    LinearLayout linearLayout2 = linearLayout;
                    Intrinsics.checkNotNull(linearLayout2);
                    float f7 = 1;
                    C1821540xOP.LJIIJ(f7 / floatingView.getScaleX(), linearLayout2);
                    LinearLayout linearLayout3 = linearLayout;
                    Intrinsics.checkNotNull(linearLayout3);
                    C1821540xOP.LJIIIZ(f7 / floatingView.getScaleX(), linearLayout3);
                    RoundKornerFrameLayout roundKornerFrameLayout2 = (RoundKornerFrameLayout) floatingView;
                    float f8 = floatRef5.element;
                    roundKornerFrameLayout2.setCornerRadius(f8 + ((floatRef6.element - f8) * f4));
                    if (f4 == 1.0f) {
                        viewPropertyAnimatorAnimate.setUpdateListener(null);
                        animateFinish.invoke();
                        C1821540xOP.LJIIJ(0.2383808f, floatingView);
                        C1821540xOP.LJIIIZ(0.24f, floatingView);
                    }
                }
            });
        }
        if (floatingView instanceof MovedFrameLayout) {
            ((C1821610xOW) floatingView).LJIIIZ(true);
        }
    }

    public static void LJ(final View floatingView, final ViewOnClickListenerC1274804s3 viewOnClickListenerC1274804s3, boolean z, Float f, final Function0 function0) {
        final float fFloatValue;
        final float fFloatValue2;
        Intrinsics.checkNotNullParameter(floatingView, "floatingView");
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.24f;
        }
        if (f != null) {
            fFloatValue2 = f.floatValue();
        } else {
            fFloatValue2 = 0.2383808f;
        }
        float f2 = -(((floatingView.getHeight() / 2.0f) - C1811390x82.LIZ()) - ((floatingView.getHeight() * fFloatValue2) / 2.0f));
        float f3 = -(((floatingView.getWidth() / 2.0f) - ((floatingView.getWidth() * fFloatValue) / 2.0f)) - C1822360xPj.LJII(Float.valueOf(8.0f)));
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animToSmallWindow, floatingView.height = ");
        sb.append(floatingView.getHeight());
        sb.append(" floatingView.width = ");
        sb.append(floatingView.getWidth());
        sb.append(" realScaleX = ");
        sb.append(fFloatValue);
        sb.append(" realScaleY = ");
        sb.append(fFloatValue2);
        sb.append(" transY = ");
        sb.append(f2);
        sb.append(" tranX = ");
        sb.append(f3);
        sb.append(" , floatingView = ");
        sb.append(floatingView);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallPreviewZoomHelper", StringBuilderCache.release(sb), 1);
        final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatingView, R.id.bcf);
        if (z) {
            Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
            floatingView.animate().cancel();
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = floatingView.animate();
            final float scaleY = floatingView.getScaleY();
            viewPropertyAnimatorAnimate.scaleY(fFloatValue2);
            viewPropertyAnimatorAnimate.scaleX(fFloatValue);
            viewPropertyAnimatorAnimate.setInterpolator(interpolatorCreate);
            viewPropertyAnimatorAnimate.setDuration(LIZIZ);
            viewPropertyAnimatorAnimate.translationX(C1822360xPj.LJII(Float.valueOf(8.0f)));
            viewPropertyAnimatorAnimate.translationY(f2);
            viewPropertyAnimatorAnimate.translationX(f3);
            viewPropertyAnimatorAnimate.start();
            final float f4 = fFloatValue2;
            viewPropertyAnimatorAnimate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xOj
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    float scaleY2 = floatingView.getScaleY();
                    float f5 = scaleY;
                    float f6 = (scaleY2 - f5) / (fFloatValue2 - f5);
                    LinearLayout linearLayout2 = linearLayout;
                    if (linearLayout2 != null) {
                        C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                        float scaleX = 1 / floatingView.getScaleX();
                        c1821540xOP.getClass();
                        C1821540xOP.LJIIJ(scaleX, linearLayout2);
                    }
                    LinearLayout linearLayout3 = linearLayout;
                    if (linearLayout3 != null) {
                        C1821540xOP c1821540xOP2 = C1821540xOP.LIZ;
                        float scaleX2 = 1 / floatingView.getScaleX();
                        c1821540xOP2.getClass();
                        C1821540xOP.LJIIIZ(scaleX2, linearLayout3);
                    }
                    if (f6 == 1.0f) {
                        viewPropertyAnimatorAnimate.setUpdateListener(null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(floatingView, viewOnClickListenerC1274804s3);
                        C1821540xOP c1821540xOP3 = C1821540xOP.LIZ;
                        View view = floatingView;
                        float f7 = f4;
                        c1821540xOP3.getClass();
                        C1821540xOP.LJIIJ(f7, view);
                        C1821540xOP.LJIIIZ(fFloatValue, floatingView);
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                }
            });
        } else {
            LJIIJ(fFloatValue2, floatingView);
            LJIIIZ(fFloatValue, floatingView);
            floatingView.setTranslationX(f3);
            floatingView.setTranslationY(f2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(floatingView, viewOnClickListenerC1274804s3);
            if (function0 != null) {
                function0.invoke();
            }
        }
        if (floatingView instanceof MovedFrameLayout) {
            ((C1821610xOW) floatingView).LJIIIZ(true);
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [T, android.view.View] */
    public static void LIZJ(final View floatingView, int i, int i2, boolean z, float f, boolean z2, final Function0 function0) {
        int width;
        int height;
        int i3;
        int width2;
        int height2;
        int i4 = i;
        int i5 = i2;
        float f2 = f;
        Intrinsics.checkNotNullParameter(floatingView, "floatingView");
        if (z2) {
            f2 = -f2;
        }
        float f3 = f2 / 4.0f;
        View viewFindViewWithTag = floatingView.findViewWithTag("video_view");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatingView, R.id.qpa);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatingView, R.id.bcf);
        if (z) {
            Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
            floatingView.animate().cancel();
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = floatingView.getScaleY();
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            floatRef2.element = floatingView.getScaleX();
            final Ref.FloatRef floatRef3 = new Ref.FloatRef();
            floatRef3.element = 0.5f;
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = floatingView.animate();
            viewPropertyAnimatorAnimate.scaleY(floatRef3.element);
            viewPropertyAnimatorAnimate.scaleX(1.0f);
            viewPropertyAnimatorAnimate.translationY(f3);
            viewPropertyAnimatorAnimate.translationX(0.0f);
            viewPropertyAnimatorAnimate.setInterpolator(interpolatorCreate);
            viewPropertyAnimatorAnimate.setDuration(LIZIZ);
            viewPropertyAnimatorAnimate.start();
            if (floatingView instanceof MovedFrameLayout) {
                ViewGroup viewGroup = (ViewGroup) floatingView;
                if (viewGroup.getChildCount() > 0) {
                    final Ref.IntRef intRef = new Ref.IntRef();
                    if (viewFindViewWithTag != null) {
                        width2 = viewFindViewWithTag.getWidth();
                        i3 = 0;
                    } else {
                        i3 = 0;
                        View childAt = viewGroup.getChildAt(0);
                        if (childAt != null) {
                            width2 = childAt.getWidth();
                        } else {
                            width2 = 0;
                        }
                    }
                    intRef.element = width2;
                    final Ref.IntRef intRef2 = new Ref.IntRef();
                    if (viewFindViewWithTag != null) {
                        height2 = viewFindViewWithTag.getHeight();
                    } else {
                        View childAt2 = viewGroup.getChildAt(i3);
                        if (childAt2 != null) {
                            height2 = childAt2.getHeight();
                        } else {
                            height2 = 0;
                        }
                    }
                    intRef2.element = height2;
                    if (intRef.element <= 0 || height2 <= 0) {
                        if (i4 > 0 && i5 > 0) {
                            intRef.element = i4;
                            intRef2.element = i5;
                        } else {
                            XrToast xrToast = XrToast.a;
                            ToastType toastType = ToastType.TYPE_TEST;
                            xrToast.getClass();
                            XrToast.LIZJ(null, "子view未布局，需要传入宽高", toastType, null);
                            return;
                        }
                    }
                    final Ref.IntRef intRef3 = new Ref.IntRef();
                    intRef3.element = viewGroup.getWidth();
                    final Ref.IntRef intRef4 = new Ref.IntRef();
                    intRef4.element = (int) (((viewGroup.getWidth() * intRef2.element) * 1.0f) / intRef.element);
                    viewPropertyAnimatorAnimate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xOU
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            int width3;
                            int height3;
                            Intrinsics.checkNotNullParameter(it, "it");
                            float scaleY = floatingView.getScaleY();
                            float f4 = floatRef.element;
                            float f5 = (scaleY - f4) / (floatRef3.element - f4);
                            int childCount = ((ViewGroup) floatingView).getChildCount();
                            if (childCount >= 0) {
                                int i6 = 0;
                                while (true) {
                                    View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    if (view != null) {
                                        width3 = view.getWidth();
                                    } else {
                                        width3 = 0;
                                    }
                                    View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    if (view2 != null) {
                                        height3 = view2.getHeight();
                                    } else {
                                        height3 = 0;
                                    }
                                    if (width3 <= 0 || height3 <= 0) {
                                        height3 = intRef2.element;
                                        width3 = intRef.element;
                                    }
                                    View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    if (view3 != null) {
                                        C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                                        float f6 = floatRef.element;
                                        c1821540xOP.getClass();
                                        C1821540xOP.LJIIJ(f6 + ((((intRef4.element * 2.0f) / height3) - f6) * f5), view3);
                                    }
                                    View view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    if (view4 != null) {
                                        C1821540xOP c1821540xOP2 = C1821540xOP.LIZ;
                                        float f7 = floatRef2.element;
                                        c1821540xOP2.getClass();
                                        C1821540xOP.LJIIIZ(f7 + ((((intRef3.element * 1.0f) / width3) - f7) * f5), view4);
                                    }
                                    View view5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                    if (view5 != null) {
                                        C1821540xOP c1821540xOP3 = C1821540xOP.LIZ;
                                        float scaleX = 1 / floatingView.getScaleX();
                                        c1821540xOP3.getClass();
                                        C1821540xOP.LJIIJ(scaleX, view5);
                                    }
                                    View view6 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                    if (view6 != null) {
                                        C1821540xOP c1821540xOP4 = C1821540xOP.LIZ;
                                        float scaleX2 = 1 / floatingView.getScaleX();
                                        c1821540xOP4.getClass();
                                        C1821540xOP.LJIIIZ(scaleX2, view6);
                                    }
                                    if (i6 == childCount) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (f5 == 1.0f) {
                                Function0<Unit> function02 = function0;
                                if (function02 != null) {
                                    function02.invoke();
                                }
                                floatingView.setScaleX(1.0f);
                                ((MovedFrameLayout) floatingView).setScaleY(0.5f);
                                viewPropertyAnimatorAnimate.setUpdateListener(null);
                            }
                        }
                    });
                    ((C1821610xOW) floatingView).LJIIIZ(false);
                    return;
                }
                return;
            }
            return;
        }
        floatingView.setTranslationY(f3);
        floatingView.setTranslationX(0.0f);
        LJIIJ(0.5f, floatingView);
        LJIIIZ(1.0f, floatingView);
        if (!(floatingView instanceof MovedFrameLayout)) {
            return;
        }
        ((RoundKornerFrameLayout) floatingView).setCornerRadius(0.0f);
        ViewGroup viewGroup2 = (ViewGroup) floatingView;
        if (viewGroup2.getChildCount() <= 0) {
            return;
        }
        if (viewFindViewWithTag != null) {
            width = viewFindViewWithTag.getWidth();
            height = viewFindViewWithTag.getHeight();
        } else {
            width = viewGroup2.getChildAt(0).getWidth();
            height = viewGroup2.getChildAt(0).getHeight();
        }
        if (width > 0 && height > 0) {
            i5 = height;
            i4 = width;
        } else if (i4 <= 0 || i5 <= 0) {
            XrToast xrToast2 = XrToast.a;
            ToastType toastType2 = ToastType.TYPE_TEST;
            xrToast2.getClass();
            XrToast.LIZJ(null, "子view未布局，需要传入宽高", toastType2, null);
            return;
        }
        final Ref.IntRef intRef5 = new Ref.IntRef();
        intRef5.element = viewGroup2.getWidth();
        final Ref.IntRef intRef6 = new Ref.IntRef();
        intRef6.element = (int) (((viewGroup2.getWidth() * i5) * 1.0f) / i4);
        int childCount = viewGroup2.getChildCount();
        if (childCount >= 0) {
            int i6 = 0;
            while (true) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? childAt3 = viewGroup2.getChildAt(i6);
                objectRef.element = childAt3;
                if (childAt3 instanceof FrameLayout) {
                    TimonTransmit.android_view_View_post(childAt3, new Runnable() { // from class: X.0xP2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1821540xOP c1821540xOP = C1821540xOP.LIZ;
                            View view = objectRef.element;
                            c1821540xOP.getClass();
                            C1821540xOP.LJIIIZ((intRef5.element * 1.0f) / view.getWidth(), view);
                            C1821540xOP.LJIIJ((intRef6.element * 2.0f) / r3.getHeight(), objectRef.element);
                        }
                    });
                }
                if (i6 == childCount) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        ((C1821610xOW) floatingView).LJIIIZ(false);
    }
}
