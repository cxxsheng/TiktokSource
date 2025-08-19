package com.bytedance.android.ec.hybrid.ui;

import X.C0XNL;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.tools.UIToolsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ApertureView extends View {
    public static final int g = UIToolsKt.LIZ(2);
    public float a;
    public final Lazy b;
    public SweepGradient c;
    public final Paint d;
    public final Paint e;
    public final Lazy f;

    private final ObjectAnimator getAnimator() {
        return (ObjectAnimator) this.b.getValue();
    }

    private final RectF getRectF() {
        return (RectF) this.f.getValue();
    }

    public final void LIZ() {
        if (this.c == null) {
            SweepGradient sweepGradient = new SweepGradient(getWidth() / 2.0f, getHeight() / 2.0f, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFAA00"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFB5BB"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3344"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3344"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFAA00")}, new float[]{0.0f, 0.17f, 0.19f, 0.58f, 0.6f, 0.84f, 1.0f});
            this.c = sweepGradient;
            this.d.setShader(sweepGradient);
        }
    }

    private final void setCurrentSpeedExternal(float f) {
        setCurrentSpeed(f);
    }

    private final void setCurrentSpeed(float f) {
        this.a = f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.ui.ApertureView", "com_bytedance_android_ec_hybrid_ui_ApertureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApertureView(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 20));
        setLayerType(1, null);
        final float fDip2Px = UIUtils.dip2Px(getContext(), 13.0f);
        setOutlineProvider(new ViewOutlineProvider() { // from class: X.08L2
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), fDip2Px);
            }
        });
        setClipToOutline(true);
        getAnimator().start();
        this.d = new Paint(1);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.e = paint;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 21));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iSave = canvas.save();
        try {
            canvas.rotate(this.a, canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f);
            LIZ();
            canvas.drawCircle(canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f, (float) Math.sqrt((r5 * r5) + (r4 * r4)), this.d);
            canvas.restoreToCount(iSave);
            canvas.drawRoundRect(getRectF(), UIToolsKt.LIZ(12), UIToolsKt.LIZ(12), this.e);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.resolveSize(getWidth(), i), View.resolveSize(getHeight(), i2));
    }
}
