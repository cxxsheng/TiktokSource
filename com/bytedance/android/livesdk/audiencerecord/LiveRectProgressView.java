package com.bytedance.android.livesdk.audiencerecord;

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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LiveRectProgressView extends View {
    public int a;
    public int b;
    public int c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Paint j;
    public final Paint k;
    public final Path l;

    /* renamed from: m, reason: collision with root package name */
    public final Path f6234m;
    public float n;
    public float o;
    public RectF p;
    public final Path q;
    public final float[] r;

    public final int getHeight$livesdk_release() {
        return this.b;
    }

    public final int getWidth$livesdk_release() {
        return this.a;
    }

    public final void setHeight$livesdk_release(int i) {
        this.b = i;
    }

    public final void setMaxProgress(float f) {
        this.d = f;
    }

    public final void setWidth$livesdk_release(int i) {
        this.a = i;
    }

    public final void setProgress(float f) {
        this.e = f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.aud18.LiveRectProgressView", "com_bytedance_android_livesdk_audiencerecord_LiveRectProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float fLJIIIZ;
        float f2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.q.reset();
        RectF rectF = this.p;
        if (rectF != null) {
            this.q.addRoundRect(rectF, this.r, Path.Direction.CW);
        }
        canvas.clipPath(this.q);
        super.onDraw(canvas);
        float f3 = 2;
        this.c = (int) (((this.a + this.b) - UtilityKotlinExtentionsKt.LJIIIZ(4)) * f3);
        this.l.reset();
        float f4 = 1;
        this.l.moveTo(UtilityKotlinExtentionsKt.LJIIIZ(f4), UtilityKotlinExtentionsKt.LJIIIZ(f4));
        this.l.lineTo(this.a - UtilityKotlinExtentionsKt.LJIIIZ(f4), UtilityKotlinExtentionsKt.LJIIIZ(f4));
        this.l.lineTo(this.a - UtilityKotlinExtentionsKt.LJIIIZ(f4), this.b - UtilityKotlinExtentionsKt.LJIIIZ(f4));
        this.l.lineTo(UtilityKotlinExtentionsKt.LJIIIZ(f4), this.b - UtilityKotlinExtentionsKt.LJIIIZ(f4));
        this.l.lineTo(UtilityKotlinExtentionsKt.LJIIIZ(f4), UtilityKotlinExtentionsKt.LJIIIZ(f4));
        this.l.close();
        canvas.drawPath(this.l, this.k);
        float f5 = this.d;
        if (f5 == 0.0f) {
            return;
        }
        this.h = (this.c * this.e) / f5;
        this.f = 0.0f;
        this.g = 0.0f;
        this.n = UtilityKotlinExtentionsKt.LJIIIZ(f4);
        this.o = UtilityKotlinExtentionsKt.LJIIIZ(f4);
        this.f6234m.reset();
        this.f6234m.moveTo(UtilityKotlinExtentionsKt.LJIIIZ(f4), UtilityKotlinExtentionsKt.LJIIIZ(f4));
        int i = 1;
        do {
            float f6 = this.f;
            int i2 = i % 2;
            if (i2 == 1) {
                f = this.a;
            } else {
                f = this.b;
            }
            float fLJIIIZ2 = f6 + (f - UtilityKotlinExtentionsKt.LJIIIZ(f3));
            this.g = fLJIIIZ2;
            float f7 = this.h;
            if (f7 > fLJIIIZ2) {
                if (i2 == 1) {
                    f2 = this.a;
                } else {
                    f2 = this.b;
                }
                fLJIIIZ = f2 - UtilityKotlinExtentionsKt.LJIIIZ(f3);
            } else {
                fLJIIIZ = f7 - this.f;
            }
            this.i = fLJIIIZ;
            if (fLJIIIZ <= 0.0f) {
                break;
            }
            if (i2 == 1) {
                if (this.n == UtilityKotlinExtentionsKt.LJIIIZ(f4)) {
                    this.n += this.i;
                } else {
                    this.n -= this.i;
                }
            } else if (this.o == UtilityKotlinExtentionsKt.LJIIIZ(f4)) {
                this.o += this.i;
            } else {
                this.o -= this.i;
            }
            this.f6234m.lineTo(this.n, this.o);
            this.f = this.g;
            i++;
        } while (i < 5);
        canvas.drawPath(this.f6234m, this.j);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a = View.MeasureSpec.getSize(i);
        this.b = View.MeasureSpec.getSize(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveRectProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 100.0f;
        this.e = 100.0f;
        Paint paint = new Paint();
        this.j = paint;
        Paint paint2 = new Paint();
        this.k = paint2;
        this.l = new Path();
        this.f6234m = new Path();
        this.q = new Path();
        this.r = new float[]{UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f)};
        float f = 2;
        paint.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
        paint2.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(f));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.p = new RectF(0.0f, 0.0f, i, i2);
    }
}
