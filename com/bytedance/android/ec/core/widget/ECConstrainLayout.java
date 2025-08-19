package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECConstrainLayout extends ConstraintLayout {
    public Function2<? super ViewGroup, ? super MotionEvent, Boolean> a;
    public Function0<Unit> b;
    public boolean c;

    public final Function2<ViewGroup, MotionEvent, Boolean> getInterceptTouchEventListener() {
        return this.a;
    }

    public final Function0<Unit> getViewOnClickListener() {
        return this.b;
    }

    public final void setInterceptTouchEventListener(Function2<? super ViewGroup, ? super MotionEvent, Boolean> function2) {
        this.a = function2;
    }

    public final void setViewOnClickListener(Function0<Unit> function0) {
        this.b = function0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean z = true;
        if (ev.getAction() != 3) {
            if (ev.getAction() == 1 && this.c) {
                Function0<Unit> function0 = this.b;
                if (function0 != null) {
                    function0.invoke();
                }
                z = false;
            }
        } else {
            z = false;
        }
        this.c = z;
        return super.dispatchTouchEvent(ev);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECConstrainLayout", "com_bytedance_android_ec_core_widget_ECConstrainLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        Function2<? super ViewGroup, ? super MotionEvent, Boolean> function2 = this.a;
        if (function2 != null) {
            zOnInterceptTouchEvent = function2.invoke(this, motionEvent).booleanValue();
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECConstrainLayout", "com_bytedance_android_ec_core_widget_ECConstrainLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ECConstrainLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
