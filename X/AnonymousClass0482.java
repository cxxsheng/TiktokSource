package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0482, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0482 extends View {
    public final Paint a;
    public final RectF b;
    public final float c;
    public final Path d;
    public float e;
    public boolean f;

    public final void setPostInvalidate(boolean z) {
        this.f = z;
    }

    public final void setProgress(float f) {
        this.e = f;
        if (this.f) {
            postInvalidate();
        } else {
            invalidate();
        }
    }

    public AnonymousClass0482(Context context) {
        super(context);
        Paint paint = new Paint();
        this.a = paint;
        this.b = new RectF();
        this.c = UIUtils.dip2Px(getContext(), 3.0f);
        this.d = new Path();
        this.f = true;
        paint.setAntiAlias(true);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, event, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro35.ImagesProgressView", "com_ss_android_ugc_aweme_progressbar_ImagesProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(0.0f, UIUtils.dip2Px(getContext(), 30.0f));
        this.a.setAlpha(86);
        LIZ(canvas, getMeasuredWidth());
        if (this.e != 0.0f) {
            this.a.setAlpha(255);
            float measuredWidth = getMeasuredWidth() * this.e;
            float f = this.c;
            if (measuredWidth < f) {
                LIZ(canvas, f);
            } else {
                LIZ(canvas, measuredWidth);
            }
        }
        canvas.restore();
    }

    public final void LIZ(Canvas canvas, float f) {
        RectF rectF = this.b;
        float f2 = this.c;
        rectF.set(f2 / 2.0f, 0.0f, f - (f2 / 2.0f), f2);
        this.d.addRect(this.b, Path.Direction.CW);
        RectF rectF2 = this.b;
        float f3 = this.c;
        rectF2.set(f - f3, 0.0f, f, f3);
        this.d.arcTo(this.b, -90.0f, 180.0f, true);
        Path path = this.d;
        float f4 = this.c;
        path.lineTo(f4 / 2.0f, f4);
        RectF rectF3 = this.b;
        float f5 = this.c;
        rectF3.set(0.0f, 0.0f, f5, f5);
        this.d.arcTo(this.b, 90.0f, 180.0f, true);
        canvas.drawPath(this.d, this.a);
        this.d.reset();
    }
}
