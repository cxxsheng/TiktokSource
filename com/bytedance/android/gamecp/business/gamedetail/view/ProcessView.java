package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C0XNL;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ProcessView extends View {
    public boolean a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final float e;
    public final float f;

    private final ObjectAnimator getLoadingAnimator() {
        return (ObjectAnimator) this.c.getValue();
    }

    private final RectF getOval() {
        return (RectF) this.d.getValue();
    }

    private final Paint getPaint() {
        return (Paint) this.b.getValue();
    }

    public final void LIZIZ() {
        this.a = false;
        getLoadingAnimator().cancel();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a) {
            LIZ();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getLoadingAnimator().cancel();
    }

    public final void LIZ() {
        this.a = true;
        if (getLoadingAnimator().isRunning()) {
            return;
        }
        getLoadingAnimator().start();
    }

    public final void setColor(int i) {
        getPaint().setColor(i);
    }

    public final void setStrokeWidth(float f) {
        getPaint().setStrokeWidth(f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawArc(getOval(), this.e, this.f, false, getPaint());
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            LIZIZ();
        } else {
            if (!this.a) {
                return;
            }
            LIZ();
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.ProcessView", "com_bytedance_android_gamecp_business_gamedetail_view_ProcessView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(14));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 30));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(13));
        this.e = 45.0f;
        this.f = 292.5f;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float f;
        super.onSizeChanged(i, i2, i3, i4);
        int iMin = Math.min(i, i2);
        float strokeWidth = getPaint().getStrokeWidth() / 2;
        float f2 = 0.0f;
        if (i > i2) {
            f2 = (i / 2.0f) - (i2 / 2.0f);
            f = 0.0f;
        } else {
            f = (i2 / 2.0f) - (i / 2.0f);
        }
        float f3 = iMin;
        getOval().set(f2 + strokeWidth, f + strokeWidth, (f2 + f3) - strokeWidth, (f + f3) - strokeWidth);
    }
}
