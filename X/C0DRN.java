package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS60S0400000_6;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0DRN, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DRN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View sourceView, View destinationView, String coverImg, int i, final Function0 function0) {
        Object systemService;
        char c;
        TypeEvaluator<PointF> typeEvaluator;
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        Intrinsics.checkNotNullParameter(destinationView, "destinationView");
        Intrinsics.checkNotNullParameter(coverImg, "coverImg");
        Context context = destinationView.getContext();
        final WindowManager windowManager = null;
        if (context != null) {
            systemService = context.getSystemService("window");
        } else {
            systemService = null;
        }
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(sourceView, iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(destinationView, iArr2);
        float f3 = iArr2[0];
        float f4 = iArr2[1];
        Context context2 = sourceView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        DimensUtilKt.dp2Px(context2, 5.0f);
        Intrinsics.checkNotNullExpressionValue(sourceView.getContext(), "getContext(...)");
        int width = sourceView.getWidth();
        int height = sourceView.getHeight();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        layoutParams.x = (int) f;
        layoutParams.y = (int) f2;
        layoutParams.flags = 664;
        layoutParams.format = -3;
        layoutParams.gravity = 8388659;
        layoutParams.type = 99;
        Context context3 = sourceView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        final ECDraweeView eCDraweeView = new ECDraweeView(context3, null, 0);
        ImageHelper.LJ(eCDraweeView, coverImg, new C1886380z4z("ec_goods_feed", "ec_goods_feed_banner"), Integer.valueOf(sourceView.getWidth()), Integer.valueOf(sourceView.getWidth()), 96);
        eCDraweeView.setCornerRadius(i / 2);
        if (windowManager != null) {
            c = 1;
            WindowViewHook.onWindowViewAdded(new Object[]{eCDraweeView, layoutParams});
            windowManager.addView(eCDraweeView, layoutParams);
        } else {
            c = 1;
        }
        Float[] fArr = new Float[2];
        fArr[0] = Float.valueOf(0.22f);
        fArr[c] = Float.valueOf(0.28f);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<PointF>() { // from class: X.0DRP
            @Override // android.animation.TypeEvaluator
            public final PointF evaluate(float f5, PointF pointF, PointF pointF2) {
                PointF pointF3 = pointF;
                PointF pointF4 = pointF2;
                if (pointF3 != null && pointF4 != null) {
                    float f6 = pointF3.x;
                    float f7 = f6 + ((pointF4.x - f6) * f5);
                    float f8 = pointF3.y;
                    return new PointF(f7, f8 + ((pointF4.y - f8) * f5));
                }
                return new PointF(0.0f, 0.0f);
            }
        }, new PointF(1.0f, 1.0f), new PointF(fArr[0].floatValue(), 1.0f));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS189S0100000_1((Object) eCDraweeView, 61));
        valueAnimatorOfObject.setDuration(200L);
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new TypeEvaluator<PointF>() { // from class: X.0DRP
            @Override // android.animation.TypeEvaluator
            public final PointF evaluate(float f5, PointF pointF, PointF pointF2) {
                PointF pointF3 = pointF;
                PointF pointF4 = pointF2;
                if (pointF3 != null && pointF4 != null) {
                    float f6 = pointF3.x;
                    float f7 = f6 + ((pointF4.x - f6) * f5);
                    float f8 = pointF3.y;
                    return new PointF(f7, f8 + ((pointF4.y - f8) * f5));
                }
                return new PointF(0.0f, 0.0f);
            }
        }, new PointF(fArr[0].floatValue(), 1.0f), new PointF(fArr[1].floatValue(), 1.0f));
        valueAnimatorOfObject2.addUpdateListener(new AUListenerS189S0100000_1((Object) eCDraweeView, 60));
        valueAnimatorOfObject2.setDuration(50L);
        float width2 = f3 - (sourceView.getWidth() / 2.0f);
        float height2 = f4 - (sourceView.getHeight() / 2.0f);
        if (height2 < f2) {
            final PointF pointF = new PointF(f, height2);
            typeEvaluator = new TypeEvaluator<PointF>(pointF) { // from class: X.0DTc
                public final PointF LIZ;

                {
                    Intrinsics.checkNotNullParameter(pointF, "controlPoint");
                    this.LIZ = pointF;
                }

                @Override // android.animation.TypeEvaluator
                public final PointF evaluate(float f5, PointF pointF2, PointF pointF3) {
                    PointF startValue = pointF2;
                    PointF endValue = pointF3;
                    Intrinsics.checkNotNullParameter(startValue, "startValue");
                    Intrinsics.checkNotNullParameter(endValue, "endValue");
                    PointF pointF4 = new PointF();
                    float f6 = 1 - f5;
                    float f7 = f6 * f6;
                    float f8 = startValue.x * f7;
                    float f9 = 2 * f5 * f6;
                    PointF pointF5 = this.LIZ;
                    float f10 = f5 * f5;
                    pointF4.x = f8 + (pointF5.x * f9) + (endValue.x * f10);
                    pointF4.y = (f7 * startValue.y) + (f9 * pointF5.y) + (f10 * endValue.y);
                    return pointF4;
                }
            };
        } else {
            typeEvaluator = new TypeEvaluator<PointF>() { // from class: X.0DTf
                @Override // android.animation.TypeEvaluator
                public final PointF evaluate(float f5, PointF pointF2, PointF pointF3) {
                    PointF startValue = pointF2;
                    PointF endValue = pointF3;
                    Intrinsics.checkNotNullParameter(startValue, "startValue");
                    Intrinsics.checkNotNullParameter(endValue, "endValue");
                    PointF pointF4 = new PointF();
                    float f6 = startValue.x;
                    float f7 = 1.0f - f5;
                    pointF4.x = f6 + ((endValue.x - f6) * (1.0f - (f7 * f7)));
                    float f8 = startValue.y;
                    pointF4.y = f8 + ((endValue.y - f8) * f5 * f5);
                    return pointF4;
                }
            };
        }
        ValueAnimator valueAnimatorOfObject3 = ValueAnimator.ofObject(typeEvaluator, new PointF(f, f2), new PointF(width2, height2));
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("inflow_anim");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destinationX: ");
        sb.append(width2);
        sb.append(",  destinationY: ");
        sb.append(height2);
        sb.append("controlPointX: ");
        sb.append(f);
        sb.append(", controlPointY: ");
        sb.append(height2);
        sb.append(" sourceX,y: (");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        sb.append(')');
        eCLoggerTag.i(StringBuilderCache.release(sb));
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("inflow_anim");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("motionLayoutX: ");
        sb2.append(eCDraweeView.getX());
        sb2.append(",  motionLayoutY: ");
        sb2.append(eCDraweeView.getY());
        eCLoggerTag2.i(StringBuilderCache.release(sb2));
        valueAnimatorOfObject3.addUpdateListener(new AUListenerS60S0400000_6(valueAnimatorOfObject3, windowManager, eCDraweeView, layoutParams, 2));
        valueAnimatorOfObject3.setDuration(400L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setStartDelay(50L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0DRO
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
                Unit unit;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                WindowManager windowManager2 = windowManager;
                ECDraweeView eCDraweeView2 = eCDraweeView;
                if (windowManager2 == null) {
                    unit = null;
                } else {
                    try {
                        WindowViewHook.onWindowViewRemoved(new Object[]{eCDraweeView2});
                        windowManager2.removeView(eCDraweeView2);
                        unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ut.NewAddCartMotionHelper$newAddCartMotion$2", "onAnimationCancel", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                Result.m1866constructorimpl(unit);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Unit unit;
                Intrinsics.checkNotNullParameter(animation, "animation");
                eCDraweeView.setVisibility(8);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                WindowManager windowManager2 = windowManager;
                ECDraweeView eCDraweeView2 = eCDraweeView;
                if (windowManager2 == null) {
                    unit = null;
                } else {
                    try {
                        WindowViewHook.onWindowViewRemoved(new Object[]{eCDraweeView2});
                        windowManager2.removeView(eCDraweeView2);
                        unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ut.NewAddCartMotionHelper$newAddCartMotion$2", "onAnimationEnd", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                Result.m1866constructorimpl(unit);
            }
        });
        animatorSet.playSequentially(valueAnimatorOfObject, valueAnimatorOfObject2, valueAnimatorOfObject3);
        animatorSet.start();
    }
}
