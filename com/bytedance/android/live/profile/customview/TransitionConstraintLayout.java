package com.bytedance.android.live.profile.customview;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TransitionConstraintLayout extends ConstraintLayout {
    public int a;
    public RectF b;
    public PointF c;
    public float d;
    public Paint e;
    public Bitmap f;
    public PorterDuffXfermode g;

    public final RectF getDstRectF() {
        return this.b;
    }

    public final float getOffset() {
        return this.d;
    }

    public final Paint getPaint() {
        return this.e;
    }

    public final Bitmap getSrcBitmap() {
        return this.f;
    }

    public final PointF getStartPoint() {
        return this.c;
    }

    public final int getTransitionType() {
        return this.a;
    }

    public final void setSrcBitmap(Bitmap bitmap) {
        ALogger.i("TransitionConstraintLayout", "set srcBitmap");
        this.f = bitmap;
        invalidate();
    }

    public final void setDstRectF(RectF value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set dstRectF: ");
        sb.append(value);
        ALogger.i("TransitionConstraintLayout", StringBuilderCache.release(sb));
        this.b = value;
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.cus12.TransitionConstraintLayout", "com_bytedance_android_live_profile_customview_TransitionConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setOffset(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set offset: ");
        sb.append(f);
        ALogger.i("TransitionConstraintLayout", StringBuilderCache.release(sb));
        this.d = f;
        PointF pointF = this.c;
        float f2 = pointF.x;
        float f3 = pointF.y;
        setDstRectF(new RectF(f2 - f, f3 - f, f2 + f, f3 + f));
        invalidate();
    }

    public final void setPaint(Paint value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set paint, some info: ");
        sb.append(value.getStyle());
        ALogger.i("TransitionConstraintLayout", StringBuilderCache.release(sb));
        this.e = value;
        invalidate();
    }

    public final void setStartPoint(PointF value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set startPoint: ");
        sb.append(value);
        ALogger.i("TransitionConstraintLayout", StringBuilderCache.release(sb));
        this.c = value;
        setOffset(this.d);
        invalidate();
    }

    public final void setTransitionType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set transitionType: ");
        sb.append(i);
        ALogger.i("TransitionConstraintLayout", StringBuilderCache.release(sb));
        if (i != 0) {
            setWillNotDraw(false);
        }
        this.a = i;
        invalidate();
    }

    public final void setXfermode(PorterDuff.Mode newMode) {
        Intrinsics.checkNotNullParameter(newMode, "newMode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set xfermode: ");
        sb.append(newMode);
        ALogger.i("TransitionConstraintLayout", StringBuilderCache.release(sb));
        this.g = new PorterDuffXfermode(newMode);
        invalidate();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        if (this.a == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("draw type: ");
        sb.append(this.a);
        ALogger.i("TransitionConstraintLayout", StringBuilderCache.release(sb));
        int i = this.a;
        if (i != 1) {
            if (i == 2 && (bitmap = this.f) != null) {
                RectF rectF = new RectF(0.0f, 0.0f, this.b.left, getHeight());
                RectF rectF2 = this.b;
                RectF rectF3 = new RectF(rectF2.left, 0.0f, rectF2.right, rectF2.top);
                RectF rectF4 = new RectF(this.b.right, 0.0f, getWidth(), getHeight());
                RectF rectF5 = this.b;
                RectF rectF6 = new RectF(rectF5.left, rectF5.bottom, rectF5.right, getHeight());
                this.e.setXfermode(this.g);
                this.e.setColor(0);
                canvas.drawRect(rectF, this.e);
                canvas.drawRect(rectF3, this.e);
                canvas.drawRect(rectF4, this.e);
                canvas.drawRect(rectF6, this.e);
                this.e.setColor(-1);
                canvas.drawBitmap(bitmap, (Rect) null, this.b, this.e);
                this.e.setXfermode(null);
                return;
            }
            return;
        }
        Bitmap bitmap2 = this.f;
        if (bitmap2 == null) {
            return;
        }
        this.e.setXfermode(this.g);
        canvas.drawBitmap(bitmap2, (Rect) null, this.b, this.e);
        this.e.setXfermode(null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransitionConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new RectF();
        this.c = new PointF(0.0f, 0.0f);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.e = paint;
        this.g = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }
}
