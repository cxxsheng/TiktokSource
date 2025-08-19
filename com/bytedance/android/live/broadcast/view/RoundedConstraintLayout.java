package com.bytedance.android.live.broadcast.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RoundedConstraintLayout extends ConstraintLayout {
    public static final /* synthetic */ int g = 0;
    public final Paint a;
    public final Path b;
    public final Path c;
    public float d;
    public float e;
    public int f;

    public final void D1() {
        this.b.reset();
        this.c.reset();
        if (this.d >= 0.0f) {
            Path path = this.b;
            float width = getWidth();
            float height = getHeight();
            float f = this.d;
            path.addRoundRect(0.0f, 0.0f, width, height, f, f, Path.Direction.CW);
        }
        float f2 = this.e;
        if (f2 >= 0.0f) {
            float f3 = 2;
            float width2 = getWidth() - (this.e / f3);
            float height2 = getHeight();
            float f4 = this.e;
            float f5 = this.d;
            this.c.addRoundRect(f2 / f3, f2 / f3, width2, height2 - (f4 / f3), f5 - (f4 / f3), f5 - (f4 / f3), Path.Direction.CW);
        }
        invalidate();
    }

    public final void setBorderColor(int i) {
        this.f = i;
        invalidate();
    }

    public final void setBorderWidth(float f) {
        this.e = f;
        D1();
        invalidate();
    }

    public final void setCornerRadius(float f) {
        this.d = f;
        D1();
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        canvas.clipPath(this.b);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (this.e >= 0.0f) {
            this.a.setStyle(Paint.Style.STROKE);
            this.a.setStrokeWidth(this.e);
            this.a.setColor(this.f);
            canvas.drawPath(this.c, this.a);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.RoundedConstraintLayout", "com_bytedance_android_live_broadcast_view_RoundedConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new Path();
        this.f = ViewCompat.MEASURED_STATE_MASK;
        setLayerType(2, null);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        D1();
    }
}
