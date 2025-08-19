package com.bytedance.android.livesdk.chatroom.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveCircleProgressView extends View {
    public Paint a;
    public Paint b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public final int getHeight$livecommonui_release() {
        return this.d;
    }

    public final int getWidth$livecommonui_release() {
        return this.c;
    }

    public final void setHeight$livecommonui_release(int i) {
        this.d = i;
    }

    public final void setMaxProgress(int i) {
        this.f = i;
    }

    public final void setStartAngle(int i) {
        this.g = i;
    }

    public final void setWidth$livecommonui_release(int i) {
        this.c = i;
    }

    public final void setProgress(int i) {
        this.e = i;
        invalidate();
    }

    public final void setBgCircleColor(int i) {
        Paint paint = this.a;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint = null;
        }
        paint.setColor(i);
    }

    public final void setCircleWidth(int i) {
        Paint paint = this.b;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint = null;
        }
        paint.setStrokeWidth(i);
    }

    public final void setProgressColor(int i) {
        Paint paint = this.b;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint = null;
        }
        paint.setColor(i);
    }

    public final void setBgCircleWidth(int i) {
        this.h = i / 2;
        Paint paint = this.a;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint = null;
        }
        paint.setStrokeWidth(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.LiveCircleProgressView", "com_bytedance_android_livesdk_chatroom_widget_LiveCircleProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i = this.c;
        float f = i / 2.0f;
        float f2 = this.d / 2.0f;
        float f3 = (i / 2.0f) - this.h;
        Paint paint = this.a;
        Paint paint2 = null;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint = null;
        }
        canvas.drawCircle(f, f2, f3, paint);
        int i2 = this.h;
        RectF rectF = new RectF(i2, i2, this.c - i2, this.d - i2);
        float f4 = this.g - 90;
        float f5 = ((this.e * 1.0f) / this.f) * 360;
        Paint paint3 = this.b;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
        } else {
            paint2 = paint3;
        }
        canvas.drawArc(rectF, f4, f5, false, paint2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = View.MeasureSpec.getSize(i);
        this.d = View.MeasureSpec.getSize(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCircleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 100;
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.a;
        Paint paint3 = null;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint2 = null;
        }
        paint2.setStyle(Paint.Style.STROKE);
        Paint paint4 = this.a;
        if (paint4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
        } else {
            paint3 = paint4;
        }
        Paint paint5 = new Paint(paint3);
        this.b = paint5;
        paint5.setStrokeCap(Paint.Cap.ROUND);
    }
}
