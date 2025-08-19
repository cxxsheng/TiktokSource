package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.04FF, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04FF extends View {
    public final Paint a;
    public float b;
    public final RectF c;
    public final Path d;
    public final int e;

    public final float getProgress() {
        return this.b;
    }

    public final void setProgress(float f) {
        this.b = RangesKt___RangesKt.coerceIn(f, 0.0f, 100.0f);
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04FF(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        this.c = new RectF();
        this.d = new Path();
        this.e = C1621630sBy.LIZJ(45.0f);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(C1621630sBy.LIZJ(2.0f));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.RoundCornerProgressBar", "com_bytedance_android_livesdk_ktvimpl_realtimechorus_RoundCornerProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = 2;
        this.c.set(this.a.getStrokeWidth() / f, this.a.getStrokeWidth() / f, getWidth() - (this.a.getStrokeWidth() / f), getHeight() - (this.a.getStrokeWidth() / f));
        Path path = this.d;
        RectF rectF = this.c;
        int i = this.e;
        path.addRoundRect(rectF, i, i, Path.Direction.CW);
        float length = new PathMeasure(this.d, false).getLength();
        this.a.setPathEffect(new DashPathEffect(new float[]{(this.b * length) / 100, length}, 0.0f));
        canvas.drawPath(this.d, this.a);
    }
}
