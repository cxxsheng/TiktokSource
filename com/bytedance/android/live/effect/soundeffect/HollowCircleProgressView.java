package com.bytedance.android.live.effect.soundeffect;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HollowCircleProgressView extends View {
    public Paint a;
    public Paint b;
    public int c;
    public int d;
    public final int e;
    public int f;
    public int g;
    public int h;
    public float i;
    public float j;
    public float k;
    public final RectF l;

    public final int getHeight$liveeffect_release() {
        return this.d;
    }

    public final int getWidth$liveeffect_release() {
        return this.c;
    }

    public final void setHeight$liveeffect_release(int i) {
        this.d = i;
    }

    public final void setMaxProgress(int i) {
        this.g = i;
    }

    public final void setStartAngle(int i) {
        this.h = i;
    }

    public final void setWidth$liveeffect_release(int i) {
        this.c = i;
    }

    public final void setProgress(int i) {
        this.f = i;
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

    public final void setCircleWidth(float f) {
        Paint paint = this.b;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint = null;
        }
        paint.setStrokeWidth(f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.sou3.HollowCircleProgressView", "com_bytedance_android_live_effect_soundeffect_HollowCircleProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.c, this.d, null);
        float f = this.i;
        Paint paint = this.a;
        Paint paint2 = null;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint = null;
        }
        canvas.drawCircle(f, f, f, paint);
        float f2 = this.j;
        if (f2 > 0.0f) {
            RectF rectF = this.l;
            float f3 = this.c / 2;
            float f4 = f3 + f2;
            rectF.set(f3 - f2, (this.d / 2) - f2, f4, f4);
        } else {
            RectF rectF2 = this.l;
            float f5 = this.i;
            rectF2.set(f5, f5, this.c - f5, this.d - f5);
        }
        RectF rectF3 = this.l;
        float f6 = this.h - 90;
        float f7 = ((this.f * 1.0f) / this.g) * 360;
        Paint paint3 = this.b;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
        } else {
            paint2 = paint3;
        }
        canvas.drawArc(rectF3, f6, f7, false, paint2);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        this.c = View.MeasureSpec.getSize(i);
        this.d = View.MeasureSpec.getSize(i2);
        float f = this.c / 2.0f;
        this.i = f;
        if (this.j == -1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.j = (3 * f) / 7;
        }
        if (this.k == -1.0f) {
            float f2 = (f * 2) / 7;
            this.k = f2;
            setCircleWidth(f2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HollowCircleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = 100;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e5c, R.attr.__res_0x7f040e61, R.attr.__res_0x7f040e62, R.attr.__res_0x7f040e63, R.attr.__res_0x7f040e64});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.j = typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
            this.k = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
            this.e = typedArrayObtainStyledAttributes.getColor(0, 0);
            this.f = typedArrayObtainStyledAttributes.getInteger(4, 0);
            this.g = typedArrayObtainStyledAttributes.getInteger(3, 100);
            typedArrayObtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(this.e);
        Paint paint2 = this.a;
        Paint paint3 = null;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint2 = null;
        }
        paint2.setAntiAlias(true);
        Paint paint4 = this.a;
        if (paint4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint4 = null;
        }
        paint4.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint();
        this.b = paint5;
        paint5.setColor(ViewCompat.MEASURED_STATE_MASK);
        Paint paint6 = this.b;
        if (paint6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint6 = null;
        }
        paint6.setStyle(Paint.Style.STROKE);
        Paint paint7 = this.b;
        if (paint7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint7 = null;
        }
        paint7.setStrokeWidth(this.k);
        Paint paint8 = this.b;
        if (paint8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint8 = null;
        }
        paint8.setStrokeCap(Paint.Cap.ROUND);
        Paint paint9 = this.b;
        if (paint9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
        } else {
            paint3 = paint9;
        }
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.l = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
