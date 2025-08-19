package com.bytedance.android.live.recharge.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TreasureBoxCircleProgressView extends View {
    public Paint a;
    public int b;
    public int c;
    public float d;
    public float e;
    public RectF f;
    public float g;
    public Path h;
    public int i;
    public int j;
    public boolean k;

    public final float getProgress() {
        return this.g / 360;
    }

    public final void setCircleOutsideGone(boolean z) {
        this.k = z;
    }

    public final void setProgress(float f) {
        float f2 = f * 360;
        this.g = f2;
        if (f2 >= 360.0f) {
            this.g = 360.0f;
        }
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.w.TreasureBoxCircleProgressView", "com_bytedance_android_live_recharge_widget_TreasureBoxCircleProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = this.a;
        if (paint != null) {
            paint.setStyle(Paint.Style.STROKE);
        }
        Paint paint2 = this.a;
        if (paint2 != null) {
            paint2.setColor(this.b);
        }
        Paint paint3 = this.a;
        if (paint3 != null) {
            paint3.setStrokeWidth(this.d);
        }
        if (this.k && this.a != null) {
            float f = this.e;
            Paint paint4 = this.a;
            Intrinsics.checkNotNull(paint4);
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, f, paint4);
        }
        Paint paint5 = this.a;
        if (paint5 != null) {
            paint5.setColor(this.c);
        }
        RectF rectF = this.f;
        if (rectF != null && this.a != null) {
            Intrinsics.checkNotNull(rectF);
            float f2 = this.g;
            Paint paint6 = this.a;
            Intrinsics.checkNotNull(paint6);
            canvas.drawArc(rectF, -90.0f, f2, false, paint6);
        }
    }

    public TreasureBoxCircleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0621d7);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06233a);
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.a;
        if (paint2 != null) {
            paint2.setDither(true);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.e == 0.0f || this.h == null) {
            float width = getWidth();
            float f = 0.061f * width * 0.8f;
            this.d = f;
            this.e = (width - f) / 2.0f;
            float f2 = 0;
            float f3 = this.d;
            float f4 = 2;
            this.f = new RectF((f3 / f4) + f2, f2 + (f3 / f4), width - (f3 / f4), width - (f3 / f4));
            getHeight();
            this.i = (getWidth() - ((int) ((getWidth() - this.d) * 0.45d))) / 2;
            this.j = getHeight() / 2;
            getWidth();
            getWidth();
            getHeight();
            Path path = new Path();
            this.h = path;
            path.moveTo(this.i, this.j);
        }
    }
}
