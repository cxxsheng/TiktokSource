package X;

import Y.AUListenerS219S0100000_35;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0we4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792810we4 extends View {
    public static final float l = DimensUtilKt.getDpFloat(2);

    /* renamed from: m, reason: collision with root package name */
    public static final float f3754m = DimensUtilKt.getDpFloat(12);
    public static final float n = DimensUtilKt.getDpFloat(8);
    public static final float o = DimensUtilKt.getDpFloat(16);
    public final Paint a;
    public float b;
    public float c;
    public float d;
    public final RectF e;
    public ValueAnimator f;
    public float g;
    public boolean h;
    public boolean i;
    public InterfaceC1792830we6 j;
    public boolean k;

    public final float getDragProgress() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1792810we4(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Paint(1);
        this.e = new RectF();
    }

    public final void LIZ(final boolean z) {
        float f;
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 1.0f - f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS219S0100000_35(this, 7));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0we5
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                InterfaceC1792830we6 interfaceC1792830we6;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z && (interfaceC1792830we6 = this.j) != null) {
                    interfaceC1792830we6.LIZIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                InterfaceC1792830we6 interfaceC1792830we6;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z && (interfaceC1792830we6 = this.j) != null) {
                    interfaceC1792830we6.LIZ();
                }
            }
        });
        valueAnimatorOfFloat.start();
        this.f = valueAnimatorOfFloat;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.vi.VideoProgressBar", "com_bytedance_android_shopping_deepfeed_weights_video_VideoProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f2 = this.b;
        float f3 = f3754m;
        float f4 = l;
        float f5 = (f2 * (f3 - f4)) + f4;
        float f6 = f5 / 2.0f;
        float width = getWidth();
        float f7 = 0.0f;
        if (this.b > 0.0f) {
            f = this.d;
        } else {
            f = this.c;
        }
        float f8 = width * f;
        if (this.k) {
            this.e.set(0.0f, (getHeight() - f5) / 2.0f, getWidth(), (getHeight() + f5) / 2.0f);
        } else {
            this.e.set(0.0f, getHeight() - f5, getWidth(), getHeight());
        }
        this.a.setColor(1476395007);
        canvas.drawRoundRect(this.e, f6, f6, this.a);
        this.a.setColor(-1056964609);
        RectF rectF = this.e;
        rectF.right = f8;
        canvas.drawRoundRect(rectF, f6, f6, this.a);
        if (this.b > 0.0f) {
            this.a.setColor(-1);
            RectF rectF2 = this.e;
            float f9 = n;
            float f10 = this.b;
            float f11 = o;
            rectF2.set(((-f9) / 2.0f) * f10, ((-f11) / 2.0f) * f10, (f9 / 2.0f) * f10, (f11 / 2.0f) * f10);
            float f12 = 2;
            float fWidth = f8 - (f6 - (this.e.width() / f12));
            if (fWidth >= 0.0f) {
                f7 = fWidth;
            }
            if (this.k) {
                this.e.offset(f7, getHeight() / 2.0f);
            } else {
                this.e.offset(f7, getHeight() - f6);
            }
            float fWidth2 = this.e.width() / f12;
            canvas.drawRoundRect(this.e, fWidth2, fWidth2, this.a);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), (int) f3754m);
    }
}
