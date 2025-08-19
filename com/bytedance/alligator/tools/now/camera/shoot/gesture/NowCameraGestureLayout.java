package com.bytedance.alligator.tools.now.camera.shoot.gesture;

import X.C0XNL;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.FrameLayout;
import androidx.core.view.GestureDetectorCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class NowCameraGestureLayout extends FrameLayout {
    public boolean a;
    public Function1<? super MotionEvent, Boolean> b;
    public Function0<Boolean> c;
    public Function2<? super Float, ? super Float, Boolean> d;
    public Function4<? super MotionEvent, ? super MotionEvent, ? super Float, ? super Float, Boolean> e;
    public Function1<? super MotionEvent, Boolean> f;
    public final Lazy g;
    public final Lazy h;

    public final Function0<Boolean> getOnDoubleTap() {
        return this.c;
    }

    public final Function4<MotionEvent, MotionEvent, Float, Float, Boolean> getOnFling() {
        return this.e;
    }

    public final Function2<Float, Float, Boolean> getOnScale() {
        return this.d;
    }

    public final Function1<MotionEvent, Boolean> getOnSingleTap() {
        return this.b;
    }

    public final Function1<MotionEvent, Boolean> getOnTouchEvent() {
        return this.f;
    }

    private final GestureDetectorCompat getGestureDetector() {
        return (GestureDetectorCompat) this.g.getValue();
    }

    private final ScaleGestureDetector getScaleDetector() {
        return (ScaleGestureDetector) this.h.getValue();
    }

    public final void setOnDoubleTap(Function0<Boolean> function0) {
        this.c = function0;
    }

    public final void setOnFling(Function4<? super MotionEvent, ? super MotionEvent, ? super Float, ? super Float, Boolean> function4) {
        this.e = function4;
    }

    public final void setOnScale(Function2<? super Float, ? super Float, Boolean> function2) {
        this.d = function2;
    }

    public final void setOnSingleTap(Function1<? super MotionEvent, Boolean> function1) {
        this.b = function1;
    }

    public final void setOnTouchEvent(Function1<? super MotionEvent, Boolean> function1) {
        this.f = function1;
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
                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.sho34.ges.now2", "com_bytedance_alligator_tools_now_camera_shoot_gesture_NowCameraGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            super.dispatchTouchEvent(ev);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.sho34.ges.now2", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
        }
        getScaleDetector().onTouchEvent(ev);
        if ((ev.getAction() & 255) == 0) {
            this.a = false;
        }
        if (ev.getPointerCount() > 1) {
            this.a = true;
        }
        if (!this.a) {
            getGestureDetector().onTouchEvent(ev);
        } else {
            long jUptimeMillis = SystemClock.uptimeMillis();
            getGestureDetector().onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
        }
        Function1<? super MotionEvent, Boolean> function1 = this.f;
        if (function1 != null) {
            function1.invoke(ev);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(context, this, 0));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(context, this, 1));
    }
}
