package com.bytedance.android.ec.store.view;

import X.C0XNL;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.android.ec.hybrid.tools.UIToolsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class ECShopFlowLightMarqueeView extends View {
    public final int[] a;
    public final float[] b;
    public int c;
    public int d;
    public float e;
    public float f;
    public long g;
    public long h;
    public long i;
    public int j;
    public float k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5329m;
    public final Lazy n;
    public SweepGradient o;
    public final Paint p;
    public final Paint q;
    public final Lazy r;

    public final float getBorder() {
        return this.e;
    }

    public final long getFadeInDuration() {
        return this.g;
    }

    public final long getFadeOutDuration() {
        return this.h;
    }

    public final float getRadius() {
        return this.f;
    }

    public final int getRotationCount() {
        return this.j;
    }

    public final long getRotationDuration() {
        return this.i;
    }

    private final RectF getRectF() {
        return (RectF) this.r.getValue();
    }

    public final ObjectAnimator getFadeInAnimator() {
        return (ObjectAnimator) this.f5329m.getValue();
    }

    public final ObjectAnimator getFadeOutAnimator() {
        return (ObjectAnimator) this.n.getValue();
    }

    public final ObjectAnimator getRotationAnimator() {
        return (ObjectAnimator) this.l.getValue();
    }

    public final void LIZ() {
        if (this.o == null || this.d != getHeight() || this.c != getWidth()) {
            this.c = getWidth();
            this.d = getHeight();
            SweepGradient sweepGradient = new SweepGradient(getWidth() / 2.0f, getHeight() / 2.0f, this.a, this.b);
            this.o = sweepGradient;
            this.p.setShader(sweepGradient);
        }
    }

    private final void setCurrentCircleDegreeExternal(float f) {
        setCurrentCircleDegree(f);
    }

    public final void setBorder(float f) {
        this.e = f;
    }

    private final void setCurrentCircleDegree(float f) {
        this.k = f;
        invalidate();
    }

    public final void setFadeInDuration(long j) {
        this.g = j;
        getFadeInAnimator().setDuration(j);
    }

    public final void setFadeOutDuration(long j) {
        this.h = j;
        getFadeOutAnimator().setDuration(j);
    }

    public final void setRadius(float f) {
        this.f = f;
        Lazy lazy = TransitionAnimationHelper.LIZ;
        TransitionAnimationHelper.LJIIIIZZ(f, this, false);
    }

    public final void setRotationDuration(long j) {
        this.i = j;
        getRotationAnimator().setDuration(j);
    }

    public final void setRotationCount(int i) {
        this.j = i;
        getRotationAnimator().setRepeatCount(RangesKt___RangesKt.coerceAtLeast(i - 1, 0));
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECShopFlowLightMarqueeView", "com_bytedance_android_ec_store_view_ECShopFlowLightMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopFlowLightMarqueeView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFAA00"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFB5BB"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3344"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3344"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFAA00")};
        this.b = new float[]{0.0f, 0.17f, 0.19f, 0.58f, 0.6f, 0.84f, 1.0f};
        this.e = 2.0f;
        this.f = 12.0f;
        this.g = 250L;
        this.h = 250L;
        this.i = 2000L;
        this.j = 1;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 69));
        this.f5329m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 66));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 67));
        this.p = new Paint(1);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setStyle(Paint.Style.FILL);
        this.q = paint;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 68));
        setLayerType(1, null);
        Lazy lazy = TransitionAnimationHelper.LIZ;
        TransitionAnimationHelper.LJIIIIZZ(this.f, this, false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iSave = canvas.save();
        try {
            float width = canvas.getWidth() / 2.0f;
            float height = canvas.getHeight() / 2.0f;
            canvas.rotate(this.k, width, height);
            LIZ();
            canvas.drawCircle(width, height, (float) Math.sqrt((width * width) + (height * height)), this.p);
            canvas.restoreToCount(iSave);
            RectF rectF = getRectF();
            rectF.left = UIToolsKt.LIZ(Float.valueOf(this.e));
            rectF.top = UIToolsKt.LIZ(Float.valueOf(this.e));
            rectF.right = getWidth() - UIToolsKt.LIZ(Float.valueOf(this.e));
            rectF.bottom = getHeight() - UIToolsKt.LIZ(Float.valueOf(this.e));
            canvas.drawRoundRect(getRectF(), UIToolsKt.LIZ(Float.valueOf(this.f)) - UIToolsKt.LIZ(Float.valueOf(this.e)), UIToolsKt.LIZ(Float.valueOf(this.f)) - UIToolsKt.LIZ(Float.valueOf(this.e)), this.q);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }
}
