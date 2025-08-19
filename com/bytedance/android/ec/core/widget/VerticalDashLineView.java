package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VerticalDashLineView extends View {
    public final Paint a;
    public final Path b;
    public int c;
    public float d;
    public float e;
    public DashPathEffect f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerticalDashLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setDashLineColor(int i) {
        this.c = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.VerticalDashLineView", "com_bytedance_android_ec_core_widget_VerticalDashLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.a.setColor(this.c);
        this.a.setStrokeWidth(this.d);
        this.a.setPathEffect(this.f);
        float width = getWidth() / 2;
        this.b.reset();
        this.b.moveTo(width, getHeight() + this.e);
        this.b.lineTo(width, 0.0f);
        canvas.drawPath(this.b, this.a);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VerticalDashLineView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        this.c = -119723;
        this.d = 1.0f;
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void LIZ(float f, float f2, float f3) {
        this.d = 2.0f;
        this.e = f3;
        if (f != 0.0f && f2 != 0.0f) {
            this.f = new DashPathEffect(new float[]{f, f2}, 0.0f);
        } else {
            this.f = null;
        }
        getLayoutParams().width = (int) (getPaddingLeft() + getPaddingRight() + 2.0f);
        requestLayout();
    }
}
