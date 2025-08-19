package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08M4, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08M4 extends View {
    public final float a;
    public final float b;
    public final Path c;
    public final Lazy d;
    public final Lazy e;
    public final int f;
    public final int g;
    public final Lazy h;
    public final RectF i;
    public final float j;
    public final Lazy k;

    public final void LIZ() {
        getAnimator().start();
    }

    private final ValueAnimator getAnimator() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-animator>(...)");
        return (ValueAnimator) value;
    }

    private final Paint getArrowPaint() {
        return (Paint) this.h.getValue();
    }

    private final Paint getSolidPaint() {
        return (Paint) this.e.getValue();
    }

    private final Paint getStrokePaint() {
        return (Paint) this.d.getValue();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getAnimator().cancel();
    }

    public final void setCurrentAlpha(float f) {
        setAlpha(f + 1.0f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.com6.sli9.BDASplashSlideUpView", "com_ss_android_ad_splash_core_ui_compliance_slide_BDASplashSlideUpView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float strokeWidth = getStrokePaint().getStrokeWidth();
        RectF rectF = this.i;
        rectF.set(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
        float f = this.a;
        canvas.drawRoundRect(rectF, f, f, getSolidPaint());
        float f2 = this.a;
        canvas.drawRoundRect(rectF, f2, f2, getStrokePaint());
        Paint arrowPaint = getArrowPaint();
        arrowPaint.setColor(this.f);
        canvas.drawPath(this.c, arrowPaint);
        canvas.save();
        canvas.translate(0.0f, this.b);
        arrowPaint.setColor(this.g);
        canvas.drawPath(this.c, arrowPaint);
        canvas.restore();
    }

    public C08M4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context, null, 0);
        this.a = 60.0f;
        this.b = C0X7D.LIZIZ(6.5f, this);
        Path path = new Path();
        path.moveTo(C0X7D.LIZIZ(17.5f, this), C0X7D.LIZIZ(15.0f, this));
        path.lineTo(C0X7D.LIZIZ(24.0f, this), C0X7D.LIZIZ(11.0f, this));
        path.lineTo(C0X7D.LIZIZ(29.5f, this), C0X7D.LIZIZ(15.0f, this));
        this.c = path;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 113));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.f = -1;
        this.g = -2013265921;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 112));
        this.i = new RectF();
        this.j = C0X7D.LIZIZ(10.0f, this);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 111));
    }
}
