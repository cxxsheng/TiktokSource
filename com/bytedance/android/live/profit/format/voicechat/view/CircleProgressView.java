package com.bytedance.android.live.profit.format.voicechat.view;

import X.C0XNL;
import X.C1101604Cl;
import android.content.Context;
import android.content.res.TypedArray;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class CircleProgressView extends View {
    public float a;
    public final float b;
    public Path.Direction c;
    public final Paint d;
    public final RectF e;
    public float f;
    public float g;

    public final void setProgressDirection(Path.Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        if (this.c != direction) {
            this.c = direction;
            invalidate();
        }
    }

    public final void setProgress(float f) {
        if (f != this.a) {
            this.a = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.d.setStrokeWidth(this.b / getScaleX());
        int i = C1101604Cl.LIZ[this.c.ordinal()];
        if (i != 1) {
            if (i == 2) {
                f = -360;
                f2 = this.a;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            f = 360;
            f2 = this.a;
        }
        canvas.drawArc(this.e, -90.0f, f * f2, false, this.d);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.v.CircleProgressView", "com_bytedance_android_live_profit_format_voicechat_view_CircleProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleProgressView(Context context, AttributeSet attributeSet) {
        Path.Direction direction;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = Path.Direction.CW;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
        paint.setShadowLayer(10.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF"));
        this.d = paint;
        this.e = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040496, R.attr.__res_0x7f040a3e, R.attr.__res_0x7f040a3f, R.attr.__res_0x7f040a45}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        this.b = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(1, -1));
        if (typedArrayObtainStyledAttributes.getInt(2, 0) == 0) {
            direction = Path.Direction.CW;
        } else {
            direction = Path.Direction.CCW;
        }
        this.c = direction;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f = getWidth() / 2.0f;
        this.g = getHeight() / 2.0f;
        float fMin = (Math.min(getWidth(), getHeight()) / 2.0f) - (this.b / 2);
        RectF rectF = this.e;
        float f = this.f;
        float f2 = this.g;
        rectF.set(f - fMin, f2 - fMin, f + fMin, f2 + fMin);
    }
}
