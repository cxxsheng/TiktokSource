package X;

import Y.AUListenerS200S0100000_15;
import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PmF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658960PmF extends C658970PmG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(MusicPanel panel, View endView, View container, Context context, final Function0 endAction) {
        final ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(endView, "endView");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startAnim:");
        sb.append(panel.getRectForVisible());
        ALogger.i("cartAnimView", StringBuilderCache.release(sb));
        Rect rectForVisible = panel.getRectForVisible();
        if (rectForVisible.left > 0) {
            Rect rect = new Rect(rectForVisible);
            final HSImageView hSImageView = new HSImageView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, new ViewGroup.LayoutParams(endView.getHeight(), endView.getHeight()));
            if ((container instanceof ViewGroup) && (viewGroup = (ViewGroup) container) != null) {
                viewGroup.addView(hSImageView);
                C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(context);
                c1615680s2NLJIIJJI.LJIIJ();
                c1615680s2NLJIIJJI.LJII(panel.getMusic().getCoverUrl());
                c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.FIT_XY);
                c1615680s2NLJIIJJI.LJFF(hSImageView);
                Rect rect2 = new Rect();
                endView.getGlobalVisibleRect(rect2);
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(container, iArr);
                int i = rect.left;
                int i2 = iArr[0];
                rect.left = i - i2;
                rect.right -= i2;
                int i3 = rect.top;
                int i4 = iArr[1];
                rect.top = i3 - i4;
                rect.bottom -= i4;
                rect2.left -= i2;
                rect2.right -= i2;
                rect2.top -= i4;
                rect2.bottom -= i4;
                Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.044F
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
                        onAnimationEnd(animation);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, hSImageView);
                        endAction.invoke();
                    }
                };
                PointF pointF = new PointF(rect.left, rect.top);
                PointF pointF2 = new PointF(((rect2.left + rect2.right) / 2) - (r11 / 2), (float) (((r2 + r3) / 1.8d) - ((rect2.bottom - rect2.top) / 1.8d)));
                float f = 2;
                final PointF pointF3 = new PointF(pointF.x, (pointF2.y + pointF.y) / f);
                final PointF pointF4 = new PointF((pointF.x + pointF2.x) / f, pointF2.y);
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<PointF>(pointF3, pointF4) { // from class: X.0PmH
                    public final PointF LIZ;
                    public final PointF LIZIZ;

                    {
                        Intrinsics.checkNotNullParameter(pointF3, "controlPointF1");
                        Intrinsics.checkNotNullParameter(pointF4, "controlPointF2");
                        this.LIZ = pointF3;
                        this.LIZIZ = pointF4;
                    }

                    @Override // android.animation.TypeEvaluator
                    public final PointF evaluate(float f2, PointF pointF5, PointF pointF6) {
                        PointF startValue = pointF5;
                        PointF endValue = pointF6;
                        Intrinsics.checkNotNullParameter(startValue, "startValue");
                        Intrinsics.checkNotNullParameter(endValue, "endValue");
                        PointF pointF7 = new PointF();
                        float f3 = 1 - f2;
                        float f4 = f3 * f3;
                        float f5 = f4 * f3;
                        float f6 = f2 * f2;
                        float f7 = f6 * f2;
                        float f8 = startValue.x * f5;
                        float f9 = 3;
                        float f10 = f4 * f9 * f2;
                        PointF pointF8 = this.LIZ;
                        float f11 = f8 + (pointF8.x * f10);
                        float f12 = f9 * f3 * f6;
                        PointF pointF9 = this.LIZIZ;
                        pointF7.x = f11 + (pointF9.x * f12) + (endValue.x * f7);
                        pointF7.y = (f5 * startValue.y) + (f10 * pointF8.y) + (f12 * pointF9.y) + (f7 * endValue.y);
                        return pointF7;
                    }
                }, pointF, pointF2);
                valueAnimatorOfObject.addUpdateListener(new AUListenerS200S0100000_15(hSImageView, 19));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, animatorListener);
                valueAnimatorOfObject.setDuration(375L);
                valueAnimatorOfObject.start();
                Intrinsics.checkNotNull(valueAnimatorOfObject);
            }
            panel.setRectForVisible(new Rect(-1, -1, -1, -1));
            return;
        }
        endAction.invoke();
    }
}
