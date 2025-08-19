package com.bytedance.android.livesdk.gift.platform.core.ui;

import X.C0XNL;
import X.C1621630sBy;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class SpecialCombView extends View {
    public int bgColor;
    public RectF bordRectF;
    public LinearGradient bordShader;
    public ValueAnimator borderAnimator;
    public float borderWidth;
    public Bitmap combBitmap;
    public Rect combBmRect;
    public RectF combDrawRectF;
    public Paint mPaint;
    public float progress;
    public float radius;
    public TextPaint textPaint;
    public int time;
    public String timeStr;
    public int totalTimeCount;
    public float viewHeight;
    public LinearGradient viewShader;
    public float viewWidth;

    public boolean com_bytedance_android_livesdk_gift_platform_core_ui_SpecialCombView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_livesdk_gift_platform_core_ui_SpecialCombView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public float getProgress() {
        return this.progress;
    }

    private float measureHeight() {
        return getResources().getDimension(R.dimen.__res_0x7f070d80);
    }

    private float measureWidth() {
        return getResources().getDimension(R.dimen.__res_0x7f070d81);
    }

    public void endScaleAnim() {
        ValueAnimator valueAnimator = this.borderAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.borderAnimator.end();
        }
    }

    public void release() {
        ValueAnimator valueAnimator = this.borderAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.borderAnimator.removeAllUpdateListeners();
            this.borderAnimator.removeAllListeners();
            this.borderAnimator = null;
        }
    }

    private void init() throws Resources.NotFoundException {
        this.viewWidth = measureWidth();
        this.viewHeight = measureHeight();
        float dimension = getResources().getDimension(R.dimen.__res_0x7f070d7e);
        this.borderWidth = dimension;
        this.radius = (this.viewWidth - (dimension * 2.0f)) / 2.0f;
        float f = dimension / 2.0f;
        float f2 = this.viewWidth;
        this.bordRectF = new RectF(f, f, f2 - f, f2 - f);
        this.combBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f08692e);
        this.combBmRect = new Rect(0, 0, this.combBitmap.getWidth(), this.combBitmap.getHeight());
        float fLIZJ = C1621630sBy.LIZJ(11.0f);
        this.combDrawRectF = new RectF(fLIZJ, fLIZJ, this.viewWidth - fLIZJ, this.viewHeight - fLIZJ);
        this.mPaint = new Paint();
        TextPaint textPaint = new TextPaint();
        this.textPaint = textPaint;
        textPaint.setAntiAlias(true);
        this.textPaint.setTextAlign(Paint.Align.CENTER);
        this.textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0622a0));
        this.textPaint.setTextSize(getResources().getDimension(R.dimen.__res_0x7f070d7f));
        this.bordShader = new LinearGradient(0.0f, 0.0f, this.viewWidth, this.viewHeight, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06229a), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062298), Shader.TileMode.CLAMP);
        this.viewShader = new LinearGradient(this.viewWidth, 0.0f, 0.0f, this.viewHeight, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06229e), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06229c), Shader.TileMode.CLAMP);
        this.bgColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062297);
    }

    public void setCountDownTime(int i) {
        this.totalTimeCount = i;
    }

    public SpecialCombView(Context context) throws Resources.NotFoundException {
        super(context);
        this.timeStr = "1s";
        init();
    }

    public void setProgress(float f) {
        this.progress = f;
        this.time = ((int) ((f / 360.0f) * this.totalTimeCount)) + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(this.time));
        sb.append("s");
        this.timeStr = StringBuilderCache.release(sb);
        invalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        this.mPaint.reset();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setColor(this.bgColor);
        float f = this.viewWidth;
        canvas.drawCircle(f / 2.0f, this.viewHeight / 2.0f, f / 2.0f, this.mPaint);
        this.mPaint.reset();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setShader(this.bordShader);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setStrokeWidth(this.borderWidth);
        canvas.drawArc(this.bordRectF, -90.0f, -this.progress, false, this.mPaint);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setShader(this.viewShader);
        canvas.drawCircle(this.viewWidth / 2.0f, this.viewHeight / 2.0f, this.radius, this.mPaint);
        canvas.drawBitmap(this.combBitmap, this.combBmRect, this.combDrawRectF, this.mPaint);
    }

    public void startScaleAnim(long j, Animator.AnimatorListener animatorListener) {
        animateBorderView(j, animatorListener);
    }

    public SpecialCombView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.timeStr = "1s";
        init();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension((int) measureWidth(), (int) measureHeight());
    }

    public void setCircleBackgroundColor(int i, int i2) {
        this.viewShader = new LinearGradient(this.viewWidth, 0.0f, 0.0f, this.viewHeight, i, i2, Shader.TileMode.CLAMP);
    }

    public void setProgressColor(int i, int i2) {
        this.bordShader = new LinearGradient(0.0f, 0.0f, this.viewWidth, this.viewHeight, i, i2, Shader.TileMode.CLAMP);
    }

    public static boolean com_bytedance_android_livesdk_gift_platform_core_ui_SpecialCombView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SpecialCombView specialCombView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(specialCombView.com_bytedance_android_livesdk_gift_platform_core_ui_SpecialCombView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, specialCombView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.ui.SpecialCombView", "com_bytedance_android_livesdk_gift_platform_core_ui_SpecialCombView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void animateBorderView(long j, Animator.AnimatorListener animatorListener) {
        if (this.borderAnimator == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.borderAnimator = valueAnimatorOfFloat;
            if (animatorListener != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, animatorListener);
            }
            this.borderAnimator.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 45));
            this.borderAnimator.setDuration(j);
        }
        if (this.borderAnimator.isRunning()) {
            this.borderAnimator.cancel();
            setScaleX(1.0f);
            setScaleY(1.0f);
        }
        this.borderAnimator.start();
    }

    public SpecialCombView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.timeStr = "1s";
        init();
    }
}
