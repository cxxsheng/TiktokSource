package com.bytedance.android.live.soloktv.view;

import X.C0XNL;
import X.C656520PiJ;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MusicStartButton extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public float d;
    public final float e;
    public final float f;
    public RectF g;
    public final C656520PiJ h;
    public final ImageView i;

    public final Paint getBgPaint() {
        return this.a;
    }

    public final ImageView getBtnStateImage() {
        return this.i;
    }

    public final C656520PiJ getCountDownTextView() {
        return this.h;
    }

    public final Paint getCurrentProgressPaint() {
        return this.c;
    }

    public final float getProgress() {
        return this.d;
    }

    public final Paint getTotalProgressPaint() {
        return this.b;
    }

    public final void setProgress(float f) {
        this.d = f;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = canvas.getWidth() / 2.0f;
        float height = canvas.getHeight() / 2.0f;
        canvas.drawCircle(width, height, (width - this.e) - this.f, this.a);
        canvas.drawCircle(width, height, width - this.f, this.b);
        RectF rectF = this.g;
        if (rectF != null) {
            canvas.drawArc(rectF, -90.0f, this.d, false, this.c);
        }
        super.draw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.MusicStartButton", "com_bytedance_android_live_soloktv_view_MusicStartButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicStartButton(Context context, AttributeSet attributeSet) {
        FrameLayout.LayoutParams layoutParams;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFEAF9"));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setAntiAlias(true);
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF58C2"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3066"), Shader.TileMode.MIRROR));
        this.a = paint;
        Paint paint2 = new Paint();
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#53ffffff"));
        paint2.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(2.8f));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.b = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        paint3.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(2.5f));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        this.c = paint3;
        this.e = UtilityKotlinExtentionsKt.LJIIIZ(3.8f);
        this.f = UtilityKotlinExtentionsKt.LJIIIZ(2);
        C656520PiJ c656520PiJ = new C656520PiJ(context, null, 0);
        this.h = c656520PiJ;
        ImageView imageView = new ImageView(context, attributeSet);
        this.i = imageView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040304});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, imageView);
        if (z) {
            layoutParams = new FrameLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(34), UtilityKotlinExtentionsKt.LJIIJ(34));
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.gravity = 17;
        addView(imageView, layoutParams);
        if (z) {
            KtvUtilsKt.LIZ(UtilityKotlinExtentionsKt.LJIIJ(34), imageView);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, c656520PiJ);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        addView(c656520PiJ, layoutParams2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float f = this.f;
        this.g = new RectF(f + 0.0f, 0.0f + f, i - f, i2 - f);
    }
}
