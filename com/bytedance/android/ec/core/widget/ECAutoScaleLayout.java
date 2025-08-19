package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECAutoScaleLayout extends FrameLayout {
    public int a;
    public Function1<? super Integer, Integer> b;

    public final Function1<Integer, Integer> getCalAllowedWidth() {
        return this.b;
    }

    public final int getScaleType() {
        return this.a;
    }

    public final void setCalAllowedWidth(Function1<? super Integer, Integer> function1) {
        this.b = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAutoScaleLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1;
    }

    public final void setScaleType(int i) {
        if (i != this.a) {
            this.a = i;
            requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECAutoScaleLayout", "com_bytedance_android_ec_core_widget_ECAutoScaleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAutoScaleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE), i2);
        int size = View.MeasureSpec.getSize(i);
        Function1<? super Integer, Integer> function1 = this.b;
        if (function1 != null) {
            size = function1.invoke(Integer.valueOf(size)).intValue();
        }
        if (getMeasuredWidth() > size) {
            setMeasuredDimension(size, getMeasuredHeight());
        }
        if (getChildCount() > 0 && getMeasuredWidth() > 0) {
            View childAt = getChildAt(0);
            float measuredWidth = getMeasuredWidth() / childAt.getMeasuredWidth();
            if (measuredWidth < 1.0f) {
                childAt.setScaleX(measuredWidth);
                childAt.setScaleY(measuredWidth);
                int i3 = this.a;
                if (i3 != 1) {
                    if (i3 != 2) {
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                        childAt.setPivotY(childAt.getMeasuredHeight() / 2.0f);
                        return;
                    } else {
                        childAt.setPivotX(childAt.getMeasuredWidth());
                        childAt.setPivotY(childAt.getMeasuredHeight() / 2.0f);
                        return;
                    }
                }
                childAt.setPivotX(0.0f);
                childAt.setPivotY(childAt.getMeasuredHeight() / 2.0f);
                return;
            }
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAutoScaleLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1;
    }
}
