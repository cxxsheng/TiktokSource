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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes7.dex */
public final class AspectRatioFrameLayout extends FrameLayout {
    public static final /* synthetic */ KProperty<Object>[] b;
    public final ObservableProperty a;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AspectRatioFrameLayout.class, "ratio", "getRatio()F", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        b = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final float getRatio() {
        return ((Number) this.a.getValue(this, b[0])).floatValue();
    }

    public final void setRatio(float f) {
        this.a.setValue(this, b[0], Float.valueOf(f));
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.AspectRatioFrameLayout", "com_bytedance_android_ec_core_widget_AspectRatioFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AspectRatioFrameLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final Float fValueOf = Float.valueOf(1.0f);
        this.a = new ObservableProperty<Float>(fValueOf) { // from class: X.0NKp
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Float f, Float f2) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (f2.floatValue() != f.floatValue()) {
                    this.invalidate();
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        final Float fValueOf = Float.valueOf(1.0f);
        this.a = new ObservableProperty<Float>(fValueOf) { // from class: X.0NKq
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Float f, Float f2) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (f2.floatValue() != f.floatValue()) {
                    this.invalidate();
                }
            }
        };
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) * getRatio()), View.MeasureSpec.getMode(i)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        final Float fValueOf = Float.valueOf(1.0f);
        this.a = new ObservableProperty<Float>(fValueOf) { // from class: X.0NKr
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Float f, Float f2) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (f2.floatValue() != f.floatValue()) {
                    this.invalidate();
                }
            }
        };
    }
}
