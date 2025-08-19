package com.bytedance.android.ec.hybrid.ui;

import X.C0XNL;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ECMallBolderView extends AndroidView {
    public final Paint a;
    public final RectF b;
    public final int[] c;
    public final float[] d;
    public final float e;
    public float f;
    public LinearGradient g;
    public Integer h;
    public float[] i;
    public final Path j;
    public float k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5318m;

    private final ValueAnimator getAnimator() {
        return (ValueAnimator) this.f5318m.getValue();
    }

    public final void LIZIZ() {
        if (getAnimator().isRunning()) {
            getAnimator().cancel();
        }
        getAnimator().start();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.ui.ECMallBolderView", "com_bytedance_android_ec_hybrid_ui_ECMallBolderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (getWidth() > 0 && getHeight() > 0 && this.g != null) {
            float strokeWidth = this.a.getStrokeWidth() / 2;
            this.b.set(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
            Integer num = this.h;
            if (num != null) {
                this.a.setColor(num.intValue());
            } else {
                LinearGradient linearGradient = this.g;
                if (linearGradient != null) {
                    this.a.setShader(linearGradient);
                }
            }
            this.a.setAlpha((int) (this.f * 255));
            this.j.reset();
            this.j.addRoundRect(this.b, this.i, Path.Direction.CW);
            canvas.drawPath(this.j, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallBolderView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        this.a = paint;
        this.b = new RectF();
        this.c = new int[]{Color.argb(224, 126, 255, 227), Color.argb(224, 204, 255, 124), Color.argb(224, 255, 169, 56), Color.argb(224, 255, 63, 132), Color.argb(224, 255, 51, 68)};
        this.d = new float[]{-0.2178f, 0.0552f, 0.3591f, 0.6473f, 0.8796f};
        this.e = 164.31f;
        this.i = new float[8];
        this.j = new Path();
        this.k = UnitExtKt.LIZIZ(2);
        this.l = 267L;
        this.f5318m = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 4));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.h == null && i > 0 && i2 > 0) {
            float strokeWidth = this.a.getStrokeWidth() / 2;
            RectF rectF = new RectF(strokeWidth, strokeWidth, i - strokeWidth, i2 - strokeWidth);
            float fCenterX = rectF.centerX();
            float fCenterY = rectF.centerY();
            double dHypot = Math.hypot(rectF.width(), rectF.height()) / 2;
            double radians = Math.toRadians(this.e);
            double d = fCenterX;
            double d2 = radians + 1.5707963267948966d;
            double d3 = fCenterY;
            double d4 = radians - 1.5707963267948966d;
            this.g = new LinearGradient((float) ((Math.cos(d2) * dHypot) + d), (float) ((Math.sin(d2) * dHypot) + d3), (float) (d + (Math.cos(d4) * dHypot)), (float) (d3 + (dHypot * Math.sin(d4))), this.c, this.d, Shader.TileMode.CLAMP);
        }
    }
}
