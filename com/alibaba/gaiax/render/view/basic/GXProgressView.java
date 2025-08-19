package com.alibaba.gaiax.render.view.basic;

import X.C0XNL;
import android.animation.Animator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.alibaba.gaiax.render.view.GXIViewBindData;
import com.alibaba.gaiax.template.GXColor;
import com.alibaba.gaiax.template.GXProgressConfig;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GXProgressView extends View implements GXIViewBindData {
    public static final Companion Companion = new Companion();
    public Animator animator;
    public final Path bgPath;
    public GXProgressConfig config;
    public float currentProgressWidth;
    public final Paint mPaint;
    public float percent;
    public final Path progressPath;

    public static final class Companion {
    }

    public boolean com_alibaba_gaiax_render_view_basic_GXProgressView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_alibaba_gaiax_render_view_basic_GXProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final GXProgressConfig getConfig() {
        return this.config;
    }

    private final float getPercent() {
        float f = this.percent;
        if (f < 0) {
            return 0.0f;
        }
        return RangesKt___RangesKt.coerceAtMost(f, 1.0f);
    }

    private final void initView() {
        this.mPaint.setStrokeJoin(Paint.Join.ROUND);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStrokeWidth(1.0f);
    }

    private final void updateProgressPath() {
        final float measuredWidth = (getMeasuredWidth() - 2.0f) * getPercent();
        GXProgressConfig gXProgressConfig = this.config;
        if (gXProgressConfig != null && !gXProgressConfig.getAnimated()) {
            this.progressPath.reset();
            this.progressPath.moveTo(1.0f, 1.0f);
            float f = measuredWidth + 1.0f;
            this.progressPath.lineTo(f, 1.0f);
            this.progressPath.lineTo(f, getMeasuredHeight() - 1.0f);
            this.progressPath.lineTo(1.0f, getMeasuredHeight() - 1.0f);
            this.progressPath.close();
        } else {
            Animator animator = this.animator;
            if (animator != null) {
                animator.cancel();
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setValues(PropertyValuesHolder.ofFloat("PROGRESS_WIDTH_VALUE_HOLDER", this.currentProgressWidth, measuredWidth));
            valueAnimator.setDuration(300L);
            valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.gaiax.render.view.basic.GXProgressView$updateProgressPath$$inlined$apply$lambda$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    Object animatedValue = valueAnimator2.getAnimatedValue("PROGRESS_WIDTH_VALUE_HOLDER");
                    if (animatedValue != null) {
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        this.this$0.progressPath.reset();
                        this.this$0.progressPath.moveTo(1.0f, 1.0f);
                        float f2 = fFloatValue + 1.0f;
                        this.this$0.progressPath.lineTo(f2, 1.0f);
                        this.this$0.progressPath.lineTo(f2, r0.getMeasuredHeight() - 1.0f);
                        this.this$0.progressPath.lineTo(1.0f, r0.getMeasuredHeight() - 1.0f);
                        this.this$0.progressPath.close();
                        this.this$0.invalidate();
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
                }
            });
            valueAnimator.start();
            this.animator = valueAnimator;
        }
        this.currentProgressWidth = measuredWidth;
    }

    public final void setConfig(GXProgressConfig gXProgressConfig) {
        this.config = gXProgressConfig;
    }

    @Override // com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.percent = (float) jSONObject.optDouble("value");
            updateProgressPath();
            invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXProgressView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mPaint = new Paint();
        this.bgPath = new Path();
        this.progressPath = new Path();
        initView();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int iValue;
        int iValue2;
        GXColor strokeColor;
        GXColor trailColor;
        super.onDraw(canvas);
        Paint paint = this.mPaint;
        GXProgressConfig gXProgressConfig = this.config;
        if (gXProgressConfig != null && (trailColor = gXProgressConfig.getTrailColor()) != null) {
            iValue = trailColor.value(getContext());
        } else {
            iValue = -7829368;
        }
        paint.setColor(iValue);
        if (canvas != null) {
            canvas.drawPath(this.bgPath, this.mPaint);
        }
        if (getPercent() > 0) {
            Paint paint2 = this.mPaint;
            GXProgressConfig gXProgressConfig2 = this.config;
            if (gXProgressConfig2 != null && (strokeColor = gXProgressConfig2.getStrokeColor()) != null) {
                iValue2 = strokeColor.value(getContext());
            } else {
                iValue2 = -16776961;
            }
            paint2.setColor(iValue2);
            if (canvas != null) {
                canvas.drawPath(this.progressPath, this.mPaint);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mPaint = new Paint();
        this.bgPath = new Path();
        this.progressPath = new Path();
        initView();
    }

    public static boolean com_alibaba_gaiax_render_view_basic_GXProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GXProgressView gXProgressView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gXProgressView.com_alibaba_gaiax_render_view_basic_GXProgressView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, gXProgressView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i2;
        this.mPaint.setPathEffect(new CornerPathEffect((f - 2.0f) / 2));
        this.bgPath.reset();
        this.bgPath.moveTo(1.0f, 1.0f);
        float f2 = i - 1.0f;
        this.bgPath.lineTo(f2, 1.0f);
        float f3 = f - 1.0f;
        this.bgPath.lineTo(f2, f3);
        this.bgPath.lineTo(1.0f, f3);
        this.bgPath.close();
        updateProgressPath();
    }
}
