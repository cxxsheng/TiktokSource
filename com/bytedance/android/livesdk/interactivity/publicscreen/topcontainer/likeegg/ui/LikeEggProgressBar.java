package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.ui;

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
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LikeEggProgressBar extends View {
    public final Paint a;
    public final Paint b;
    public final Lazy c;
    public int d;
    public final float e;
    public final RectF f;
    public final Path g;
    public final RectF h;

    private final Paint getMBackgroundPaint() {
        return (Paint) this.c.getValue();
    }

    public final void setProgress(int i) {
        this.d = i;
        invalidate();
    }

    public final void setProgressBackgroundColor(int i) {
        getMBackgroundPaint().setColor(i);
        invalidate();
    }

    public final void setProgressColor(int i) {
        this.b.setColor(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.lik2.ui.LikeEggProgressBar", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_ui_LikeEggProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = 2;
        float f2 = this.e / f;
        this.f.set(f2, f2, getMeasuredWidth() - f2, getMeasuredHeight() - f2);
        canvas.drawRoundRect(this.f, (getMeasuredHeight() / f) - f2, (getMeasuredHeight() / f) - f2, this.a);
        float f3 = this.e;
        float measuredWidth = getMeasuredWidth() - this.e;
        float measuredHeight = getMeasuredHeight() - this.e;
        float f4 = this.e;
        float measuredHeight2 = (getMeasuredHeight() / f) - f4;
        float f5 = ((this.d / 10000) * (measuredWidth - f3)) + f4;
        float f6 = f5 - (f * measuredHeight2);
        this.f.set(f3, f3, measuredWidth, measuredHeight);
        canvas.drawRoundRect(this.f, measuredHeight2, measuredHeight2, getMBackgroundPaint());
        if (this.d > 0) {
            float f7 = f3 - 1;
            this.h.set(f6, f7, f5, measuredHeight);
            Path path = this.g;
            path.reset();
            path.moveTo(Math.min(f6, f3), f7);
            path.lineTo(f5, f7);
            path.arcTo(this.h, 270.0f, 180.0f);
            path.lineTo(Math.min(f6, f3), measuredHeight);
            path.close();
            canvas.save();
            canvas.clipPath(this.g);
            canvas.drawRoundRect(this.f, measuredHeight2, measuredHeight2, this.b);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LikeEggProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayerType(1, null);
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4DFFE5F1"));
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        float f = 1;
        paint.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(f));
        this.a = paint;
        Paint paint2 = new Paint();
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FF3055"));
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        this.b = paint2;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(20));
        this.e = UtilityKotlinExtentionsKt.LJIIIZ(f);
        this.f = new RectF();
        this.g = new Path();
        this.h = new RectF();
    }
}
