package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.048l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10912048l extends View {
    public final Paint a;
    public final RectF b;
    public final float c;
    public float d;
    public float e;
    public final float f;

    public final void setProgress(float f) {
        this.d = f;
        invalidate();
    }

    public final void setSweepAngle(float f) {
        this.e = RangesKt___RangesKt.coerceAtLeast((f / 100) * 360.0f, 1.0f);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        canvas.drawArc(this.b, this.d + this.f, this.e, false, this.a);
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.CircleProgressView", "com_minigame_merge_miniapp_view_CircleProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10912048l(Context context, C10913048m config) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Paint paint = new Paint();
        this.a = paint;
        this.b = new RectF();
        this.e = 1.0f;
        float f = config.LIZ;
        this.c = f;
        int i = config.LIZIZ;
        float f2 = config.LIZJ;
        this.d = f2;
        this.f = f2;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(f);
        paint.setColor(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.b;
        float f = this.c;
        float f2 = 2;
        float f3 = i;
        rectF.set(f / f2, f / f2, f3 - (f / f2), f3 - (f / f2));
    }
}
