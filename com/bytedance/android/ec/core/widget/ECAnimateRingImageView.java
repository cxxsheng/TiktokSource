package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class ECAnimateRingImageView extends SimpleDraweeView {
    public Long a;
    public Pair<Integer, Integer> b;
    public final Paint c;
    public final Path d;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECAnimateRingImageView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECAnimateRingImageView", "com_bytedance_android_ec_core_widget_ECAnimateRingImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.b != null) {
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            int width2 = (int) (getWidth() / 1.2f);
            Pair<Integer, Integer> pair = this.b;
            Intrinsics.checkNotNull(pair);
            int iIntValue = pair.getFirst().intValue();
            if (this.a == null) {
                this.a = Long.valueOf(SystemClock.elapsedRealtime());
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Intrinsics.checkNotNull(this.a);
            float fLongValue = (((int) (jElapsedRealtime - r3.longValue())) % 1200) / 1200;
            float f = width2;
            int iArgb = Color.argb((int) (255 * fLongValue), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
            this.c.setStyle(Paint.Style.STROKE);
            this.c.setStrokeWidth(DimensUtilKt.getDp(Double.valueOf(0.5d)));
            this.c.setColor(iArgb);
            canvas.drawCircle(width, height, ((((getWidth() - width2) * fLongValue) + f) - 2) / 2.0f, this.c);
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.04EQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.invalidate();
                }
            }, 200L);
            Pair<Integer, Integer> pair2 = this.b;
            Intrinsics.checkNotNull(pair2);
            int iIntValue2 = pair2.getSecond().intValue();
            int dp = (width2 - (iIntValue2 * 2)) - DimensUtilKt.getDp(2);
            this.c.setStyle(Paint.Style.STROKE);
            this.c.setStrokeWidth(iIntValue2);
            this.c.setColor(iIntValue);
            canvas.drawCircle(width, height, f / 2.0f, this.c);
            Rect clipBounds = canvas.getClipBounds();
            Intrinsics.checkNotNullExpressionValue(clipBounds, "getClipBounds(...)");
            int i = width2 - dp;
            clipBounds.inset(i, i);
            Path path = this.d;
            path.reset();
            path.addCircle(width, height, dp / 2.0f, Path.Direction.CW);
            canvas.clipPath(path);
        } else {
            Path path2 = this.d;
            path2.reset();
            path2.addCircle(getWidth() / 2.0f, getHeight() / 2.0f, RangesKt___RangesKt.coerceAtMost(getWidth(), getHeight()) / 2.0f, Path.Direction.CW);
            canvas.clipPath(path2);
        }
        super.draw(canvas);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECAnimateRingImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setupRing(int i, int i2) {
        if (i2 > 0) {
            this.b = new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
            invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAnimateRingImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.c = paint;
        this.d = new Path();
    }
}
