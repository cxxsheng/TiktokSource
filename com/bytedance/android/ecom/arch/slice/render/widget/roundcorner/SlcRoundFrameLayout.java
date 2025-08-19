package com.bytedance.android.ecom.arch.slice.render.widget.roundcorner;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class SlcRoundFrameLayout extends FrameLayout {
    public float a;
    public Function0<Unit> b;

    public final Function0<Unit> getComputeScrollCallBack() {
        return this.b;
    }

    public final float getWhRadio() {
        return this.a;
    }

    @Override // android.view.View
    public final void computeScroll() {
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setComputeScrollCallBack(Function0<Unit> function0) {
        this.b = function0;
    }

    public final void setWhRadio(float f) {
        this.a = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(final Canvas canvas) {
        SlcViewExtensionsKt.LIZIZ(this, canvas, new Function0<Unit>() { // from class: com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout.dispatchDraw.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                SlcRoundFrameLayout.super.dispatchDraw(canvas);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.roundcorner.SlcRoundFrameLayout", "com_bytedance_android_ecom_arch_slice_render_widget_roundcorner_SlcRoundFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a > 0 && getMeasuredHeight() > 0 && this.a != (getMeasuredWidth() * 1.0f) / getMeasuredHeight()) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (getMeasuredWidth() / this.a), 1073741824));
        }
    }

    public SlcRoundFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
