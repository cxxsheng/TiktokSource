package X;

import Y.AUListenerS1S0501000_6;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0DRT, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DRT {
    public static void LIZJ(C0DRT c0drt, View sourceView, View destinationView, Function0 function0, int i) {
        Boolean bool;
        if ((i & 16) != 0) {
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        if ((i & 32) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        Intrinsics.checkNotNullParameter(destinationView, "destinationView");
        LIZIZ(sourceView, destinationView, 500L, null, bool, null, null, null, null, function0);
    }

    public static void LIZIZ(View sourceView, View destinationView, long j, Integer num, Boolean bool, View view, Float f, Float f2, AnimatorSet animatorSet, Function0 function0) {
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        Intrinsics.checkNotNullParameter(destinationView, "destinationView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(sourceView, new int[2]);
        float width = r1[0] + (sourceView.getWidth() / 2);
        float height = r1[1] + (sourceView.getHeight() / 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(destinationView, new int[2]);
        float width2 = r1[0] + (destinationView.getWidth() / 2);
        float height2 = r1[1] + (destinationView.getHeight() / 2);
        if (f != null && f2 != null) {
            float fFloatValue = f2.floatValue();
            width2 -= f.floatValue();
            height2 -= fFloatValue;
        }
        Context context = sourceView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Context context2 = destinationView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        LIZLLL(context, context2, width, height, width2, height2, j, view, f, f2, num, animatorSet, bool, function0);
    }

    public static void LIZ(Context context, float[] sourceLocation, float[] destinationLocation, long j, View view, Float f, Float f2, Integer num, AnimatorSet animatorSet, Boolean bool, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceLocation, "sourceLocation");
        Intrinsics.checkNotNullParameter(destinationLocation, "destinationLocation");
        if (sourceLocation.length == 2 && destinationLocation.length == 2) {
            float fFloatValue = destinationLocation[0];
            float f3 = destinationLocation[1];
            if (f != null && f2 != null) {
                float fFloatValue2 = f2.floatValue();
                fFloatValue -= f.floatValue();
                f3 -= fFloatValue2;
            }
            LIZLLL(context, context, sourceLocation[0], sourceLocation[1], fFloatValue, f3, j, view, f, f2, num, animatorSet, bool, function0);
            return;
        }
        ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("AddCartMotion"), "length of location array is not correct!", null, 2, null);
    }

    public static void LIZLLL(Context context, Context context2, float f, float f2, float f3, float f4, long j, View view, Float f5, Float f6, Integer num, AnimatorSet animatorSet, Boolean bool, final Function0 function0) {
        final WindowManager windowManager;
        float fFloatValue;
        int statusBarHeight;
        int iIntValue;
        TypeEvaluator<PointF> typeEvaluator;
        char c;
        char c2;
        final View viewInflate = view;
        Object systemService = context2.getSystemService("window");
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        } else {
            windowManager = null;
        }
        int iDp2Px = DimensUtilKt.dp2Px(context, 5.0f);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        float fFloatValue2 = 10.0f;
        if (f5 != null) {
            fFloatValue = f5.floatValue();
        } else {
            fFloatValue = 10.0f;
        }
        layoutParams.width = DimensUtilKt.dp2Px(context, fFloatValue);
        if (f6 != null) {
            fFloatValue2 = f6.floatValue();
        }
        layoutParams.height = DimensUtilKt.dp2Px(context, fFloatValue2);
        layoutParams.x = ((int) f) - iDp2Px;
        if (num == null) {
            statusBarHeight = ((int) f2) - StatusBarUtils.getStatusBarHeight(context);
        } else {
            statusBarHeight = (int) f2;
        }
        layoutParams.y = statusBarHeight - iDp2Px;
        layoutParams.flags = 664;
        layoutParams.format = -3;
        layoutParams.gravity = 8388659;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 99;
        }
        layoutParams.type = iIntValue;
        if (viewInflate == null) {
            viewInflate = PluginResourcesKt.inflate(context2, R.layout.__res_0x7f0d34f4, null, false);
        }
        if (windowManager != null) {
            WindowViewHook.onWindowViewAdded(new Object[]{viewInflate, layoutParams});
            windowManager.addView(viewInflate, layoutParams);
        }
        if (f4 < f2) {
            final PointF pointF = new PointF((f + f3) / 2.0f, (float) (f4 - ((f2 - f4) * 0.3d)));
            typeEvaluator = new TypeEvaluator<PointF>(pointF) { // from class: X.0DTb
                public final PointF LIZ;

                {
                    Intrinsics.checkNotNullParameter(pointF, "controlPoint");
                    this.LIZ = pointF;
                }

                @Override // android.animation.TypeEvaluator
                public final PointF evaluate(float f7, PointF pointF2, PointF pointF3) {
                    PointF startValue = pointF2;
                    PointF endValue = pointF3;
                    Intrinsics.checkNotNullParameter(startValue, "startValue");
                    Intrinsics.checkNotNullParameter(endValue, "endValue");
                    PointF pointF4 = new PointF();
                    float f8 = 1 - f7;
                    float f9 = f8 * f8;
                    float f10 = startValue.x * f9;
                    float f11 = 2 * f7 * f8;
                    PointF pointF5 = this.LIZ;
                    float f12 = f7 * f7;
                    pointF4.x = f10 + (pointF5.x * f11) + (endValue.x * f12);
                    pointF4.y = (f9 * startValue.y) + (f11 * pointF5.y) + (f12 * endValue.y);
                    return pointF4;
                }
            };
        } else {
            typeEvaluator = new TypeEvaluator<PointF>() { // from class: X.0DTe
                @Override // android.animation.TypeEvaluator
                public final PointF evaluate(float f7, PointF pointF2, PointF pointF3) {
                    PointF startValue = pointF2;
                    PointF endValue = pointF3;
                    Intrinsics.checkNotNullParameter(startValue, "startValue");
                    Intrinsics.checkNotNullParameter(endValue, "endValue");
                    PointF pointF4 = new PointF();
                    float f8 = startValue.x;
                    float f9 = 1.0f - f7;
                    pointF4.x = f8 + ((endValue.x - f8) * (1.0f - (f9 * f9)));
                    float f10 = startValue.y;
                    pointF4.y = f10 + ((endValue.y - f10) * f7 * f7);
                    return pointF4;
                }
            };
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(typeEvaluator, new PointF(f, f2), new PointF(f3, f4));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS1S0501000_6(windowManager, viewInflate, layoutParams, iDp2Px, bool, context, 0));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewInflate, "scaleX", 1.0f, 0.3f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewInflate, "scaleY", 1.0f, 0.3f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(600L);
        animatorSet2.setInterpolator(new DecelerateInterpolator());
        animatorSet2.setStartDelay(j);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0DRQ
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
                View view2 = viewInflate;
                if (windowManager2 == null) {
                    unit = null;
                } else {
                    try {
                        WindowViewHook.onWindowViewRemoved(new Object[]{view2});
                        windowManager2.removeView(view2);
                        unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.motion.AddCartMotion$doMotionInner$1", "onAnimationCancel", "java/lang/Throwable", ProfileManager.VERSION);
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
                viewInflate.setVisibility(8);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                WindowManager windowManager2 = windowManager;
                View view2 = viewInflate;
                if (windowManager2 == null) {
                    unit = null;
                } else {
                    try {
                        WindowViewHook.onWindowViewRemoved(new Object[]{view2});
                        windowManager2.removeView(view2);
                        unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.motion.AddCartMotion$doMotionInner$1", "onAnimationEnd", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                Result.m1866constructorimpl(unit);
            }
        });
        if (animatorSet != null) {
            c = 1;
            c2 = 0;
            animatorSet2.playTogether(animatorSet);
        } else {
            c = 1;
            c2 = 0;
        }
        Animator[] animatorArr = new Animator[3];
        animatorArr[c2] = valueAnimatorOfObject;
        animatorArr[c] = objectAnimatorOfFloat;
        animatorArr[2] = objectAnimatorOfFloat2;
        animatorSet2.playTogether(animatorArr);
        animatorSet2.start();
    }
}
