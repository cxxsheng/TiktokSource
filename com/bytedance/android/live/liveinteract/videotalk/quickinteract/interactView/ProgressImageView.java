package com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView;

import X.C0AT0;
import X.C0XNL;
import X.C1621630sBy;
import Y.AUListenerS200S0100000_15;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.ProgressImageView;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class ProgressImageView extends View {
    public float a;
    public ValueAnimator b;
    public float c;
    public final Bitmap d;
    public final float e;
    public final Matrix f;
    public final Paint g;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.clipRect(0, 0, (int) (getWidth() * this.a), getHeight());
        canvas.drawBitmap(this.d, this.f, this.g);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.qui.int20.ProgressImageView", "com_bytedance_android_live_liveinteract_videotalk_quickinteract_interactView_ProgressImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(final String str) {
        long jAbs = (long) (Math.abs(this.a - this.c) / this.e);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startAnimation curProgress : ");
        sb.append(this.a);
        sb.append("  targetProgress : ");
        sb.append(this.c);
        sb.append("  d :");
        sb.append(jAbs);
        C0AT0.LIZ("ProgressImageView", StringBuilderCache.release(sb));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.a, this.c);
        valueAnimatorOfFloat.setDuration(jAbs);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS200S0100000_15(this, 6));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Pyu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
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

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onAnimationEnd curProgress : ");
                sb2.append(this.a.a);
                sb2.append("  targetProgress : ");
                sb2.append(this.a.c);
                C0AT0.LIZ("ProgressImageView", StringBuilderCache.release(sb2));
                ProgressImageView progressImageView = this.a;
                if (progressImageView.a == 1.0f && progressImageView.c == 1.0f && IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
                    this.a.setVisibility(8);
                } else {
                    this.a.setVisibility(0);
                }
                ProgressImageView progressImageView2 = this.a;
                if (progressImageView2.a != progressImageView2.c) {
                    progressImageView2.LIZ(str);
                }
            }
        });
        this.b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Bitmap bitmapLIZLLL = C1621630sBy.LIZLLL(R.drawable.__res_0x7f085c8a);
        Intrinsics.checkNotNullExpressionValue(bitmapLIZLLL, "getBitmap(...)");
        this.d = bitmapLIZLLL;
        this.e = 0.001f;
        this.f = new Matrix();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.g = paint;
        Matrix matrix = new Matrix();
        matrix.postScale(C1621630sBy.LIZJ(50.0f) / bitmapLIZLLL.getWidth(), C1621630sBy.LIZJ(14.0f) / bitmapLIZLLL.getHeight());
        this.f = matrix;
    }

    public final void LIZIZ(String str, float f, boolean z) {
        boolean z2;
        ValueAnimator valueAnimator;
        if (f <= 0.0f || f > 1.0f) {
            if (f > 1.0f) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
        }
        this.c = f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateProgress curProgress : ");
        sb.append(this.a);
        sb.append("  targetProgress : ");
        sb.append(this.c);
        sb.append(" updateWithAnim=");
        sb.append(z);
        C0AT0.LIZ("ProgressImageView", StringBuilderCache.release(sb));
        if (this.c == this.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || ((valueAnimator = this.b) != null && valueAnimator.isRunning())) {
            float f2 = this.c;
            float f3 = this.a;
            if (f2 == f3 && f3 == 1.0f && getVisibility() == 0 && str != null) {
                setVisibility(8);
                return;
            }
            return;
        }
        if (z) {
            LIZ(str);
            return;
        }
        float f4 = this.c;
        this.a = f4;
        if (f4 == 1.0f && IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
        invalidate();
    }
}
