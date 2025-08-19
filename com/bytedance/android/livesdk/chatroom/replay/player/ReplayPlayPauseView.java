package com.bytedance.android.livesdk.chatroom.replay.player;

import X.C0XNL;
import X.C1621630sBy;
import Y.AUListenerS191S0100000_3;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes8.dex */
public final class ReplayPlayPauseView extends View {
    public float A;
    public final PaintFlagsDrawFilter a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public Animator e;
    public Animator f;
    public boolean g;
    public Bitmap h;
    public final Matrix i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6314m;
    public float n;
    public final PointF o;
    public final float p;
    public final float q;
    public final float r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public final Path f6315t;
    public float u;
    public final PointF v;
    public final float w;
    public final float x;
    public final float y;
    public final float z;

    public final boolean getEnableBitmapBg() {
        return this.g;
    }

    public final float getHeightOffset() {
        return this.k;
    }

    public final float getMPauseWidth() {
        return this.n;
    }

    public final float getMPlayWidth() {
        return this.u;
    }

    public final float getMSizeRatio() {
        return this.j;
    }

    public final boolean getPlayStatus() {
        return this.f6314m;
    }

    public final float getProgress() {
        return this.A;
    }

    public final float getWidthOffset() {
        return this.l;
    }

    public final void LIZ() {
        this.f.removeAllListeners();
        this.e.removeAllListeners();
        this.e.cancel();
        this.f.cancel();
    }

    public final void LIZIZ() {
        this.f6314m = false;
        LIZ();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 50.0f);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(this, 21));
        this.f = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void LIZJ() {
        this.f6314m = true;
        LIZ();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(50.0f, 100.0f);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.setStartDelay(70L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(this, 22));
        this.e = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void setEnableBitmapBg(boolean z) {
        this.g = z;
    }

    public final void setHeightOffset(float f) {
        this.k = f;
    }

    public final void setMPauseWidth(float f) {
        this.n = f;
    }

    public final void setMPlayWidth(float f) {
        this.u = f;
    }

    public final void setMSizeRatio(float f) {
        this.j = f;
    }

    public final void setPlayStatus(boolean z) {
        this.f6314m = z;
    }

    public final void setWidthOffset(float f) {
        this.l = f;
    }

    public final void setBgBitmap(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            this.h = bitmap;
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b A[PHI: r1
      0x000b: PHI (r1v1 float) = (r1v0 float), (r1v2 float) binds: [B:3:0x0003, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setProgress(float r3) {
        /*
            r2 = this;
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb
            r1 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lc
        Lb:
            r3 = r1
        Lc:
            r2.A = r3
            r2.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.player.ReplayPlayPauseView.setProgress(float):void");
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pl.rep59", "com_bytedance_android_livesdk_chatroom_replay_player_ReplayPlayPauseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        float f;
        int width;
        int height;
        float f2;
        float f3;
        float fLIZIZ;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.g) {
            setLayerType(2, null);
            canvas.drawARGB(0, 0, 0, 0);
        }
        canvas.setDrawFilter(this.a);
        canvas.save();
        canvas.translate(this.l, this.k);
        float f4 = this.j;
        canvas.scale(f4, f4);
        float f5 = this.A;
        if (f5 > 25.0f && f5 < 75.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (f5 <= 25.0f) {
                f3 = f5 / 25.0f;
            } else {
                f3 = 1 - ((f5 - 75) / 25.0f);
            }
            float f6 = f3 * 90.0f;
            double d = f6 * 0.017453292519943295d;
            float fCos = (float) Math.cos(d);
            float fSin = (float) Math.sin(d);
            float f7 = this.p;
            float f8 = (-1.0f) / (90 / f7);
            if (f6 <= 90.0f) {
                fLIZIZ = UtilityKotlinExtentionsKt.LIZIZ((f8 * f6) + f7);
            } else {
                fLIZIZ = UtilityKotlinExtentionsKt.LIZIZ((f8 * Math.abs(f6 - 180.0f)) + this.p);
            }
            PointF pointF = this.o;
            float f9 = pointF.x + (this.s * f3);
            float f10 = pointF.y;
            float f11 = fLIZIZ * fCos;
            float f12 = f9 - f11;
            float f13 = fLIZIZ * fSin;
            float f14 = f10 - f13;
            float f15 = f9 + f11;
            float f16 = f10 + f13;
            float f17 = this.q;
            float f18 = f17 * fSin;
            float f19 = f17 * fCos;
            float f20 = this.r;
            float f21 = fSin * f20;
            float f22 = f20 * fCos;
            this.c.setStrokeWidth(this.n);
            canvas.drawLine(f12 + f18, f14 - f19, f12 - f18, f14 + f19, this.c);
            canvas.drawLine(f15 + f21, f16 - f22, f15 - f21, f16 + f22, this.c);
        }
        float f23 = this.A;
        if (f23 > 25.0f && f23 < 75.0f) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            if (f23 < 50.0f) {
                f2 = (f23 - 25.0f) / 25.0f;
            } else {
                f2 = 1 - ((f23 - 50.0f) / 25.0f);
            }
            this.b.setStrokeWidth(this.u);
            PointF pointF2 = this.v;
            float f24 = pointF2.x;
            float f25 = f24 - this.w;
            float f26 = pointF2.y;
            float f27 = (this.x * f2) / 2.0f;
            float f28 = f26 - f27;
            float f29 = f27 + f26;
            float f30 = 2;
            float f31 = this.y;
            float f32 = ((f24 + f25) / f30) + f31;
            float f33 = ((f26 + f28) / f30) - f31;
            float f34 = ((f26 + f29) / f30) + f31;
            float f35 = f25 - this.z;
            this.f6315t.reset();
            Path path = this.f6315t;
            PointF pointF3 = this.v;
            path.moveTo(pointF3.x, pointF3.y);
            this.f6315t.quadTo(f32, f33, f25, f28);
            this.f6315t.quadTo(f35, f26, f25, f29);
            Path path2 = this.f6315t;
            PointF pointF4 = this.v;
            path2.quadTo(f32, f34, pointF4.x, pointF4.y);
            this.f6315t.close();
            canvas.drawPath(this.f6315t, this.b);
        }
        canvas.restore();
        if (this.g) {
            float f36 = this.A;
            if (f36 <= 50.0f) {
                f = (f36 / 50.0f) * 90.0f;
            } else {
                f = (1 - ((f36 - 50) / 50.0f)) * 90.0f;
            }
            Bitmap bitmap = this.h;
            if (bitmap != null) {
                width = bitmap.getWidth();
            } else {
                width = 0;
            }
            Bitmap bitmap2 = this.h;
            if (bitmap2 != null) {
                height = bitmap2.getHeight();
            } else {
                height = 0;
            }
            float f37 = width;
            float f38 = height;
            this.i.setRotate(f, f37 / 2.0f, f38 / 2.0f);
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost((canvas.getWidth() * 1.0f) / f37, (canvas.getHeight() * 1.0f) / f38);
            this.i.postScale(fCoerceAtMost, fCoerceAtMost);
            Bitmap bitmap3 = this.h;
            if (bitmap3 != null) {
                canvas.drawBitmap(bitmap3, this.i, this.d);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.j = Math.min(View.resolveSize(getSuggestedMinimumHeight(), i2), View.resolveSize(getSuggestedMinimumWidth(), i)) / ((int) UtilityKotlinExtentionsKt.LIZIZ(40.0f));
        this.k = (r4 - r2) / 2.0f;
        this.l = (r3 - r2) / 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayPlayPauseView(Context context, AttributeSet attributeSet) {
        Bitmap bitmapLIZLLL;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new PaintFlagsDrawFilter(0, 3);
        this.b = new Paint();
        this.c = new Paint();
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.d = paint;
        this.e = new ValueAnimator();
        this.f = new ValueAnimator();
        try {
            bitmapLIZLLL = C1621630sBy.LIZLLL(R.drawable.__res_0x7f08700a);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pl.rep59", "<i", "java/lang/Exception", ProfileManager.VERSION);
            bitmapLIZLLL = null;
        }
        this.h = bitmapLIZLLL;
        this.i = new Matrix();
        this.j = 1.0f;
        this.f6314m = true;
        this.n = UtilityKotlinExtentionsKt.LIZIZ(3.25f);
        this.o = new PointF(UtilityKotlinExtentionsKt.LIZIZ(20.0f), UtilityKotlinExtentionsKt.LIZIZ(20.0f));
        this.p = 5.8f;
        this.q = UtilityKotlinExtentionsKt.LIZIZ(7.25f);
        this.r = UtilityKotlinExtentionsKt.LIZIZ(7.25f);
        this.s = UtilityKotlinExtentionsKt.LIZIZ(1.5f);
        this.f6315t = new Path();
        this.u = UtilityKotlinExtentionsKt.LIZIZ(2.5f);
        this.v = new PointF(UtilityKotlinExtentionsKt.LIZIZ(28.75f), UtilityKotlinExtentionsKt.LIZIZ(20.0f));
        this.w = UtilityKotlinExtentionsKt.LIZIZ(14.5f);
        this.x = UtilityKotlinExtentionsKt.LIZIZ(15.2f);
        this.y = UtilityKotlinExtentionsKt.LIZIZ(0.5f);
        this.z = UtilityKotlinExtentionsKt.LIZIZ(0.45f);
        this.c.setAntiAlias(true);
        this.c.setDither(true);
        this.c.setFilterBitmap(true);
        this.c.setStyle(Paint.Style.FILL);
        this.c.setColor(-1);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.b.setAntiAlias(true);
        this.b.setDither(true);
        this.b.setStyle(Paint.Style.FILL_AND_STROKE);
        this.b.setColor(-1);
        this.b.setStrokeCap(Paint.Cap.ROUND);
        this.b.setStrokeJoin(Paint.Join.ROUND);
    }
}
