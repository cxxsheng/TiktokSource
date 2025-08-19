package X;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0B0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C285500B0v extends RelativeLayout implements InterfaceC1652750t0A {
    public static InterfaceC285470B0s c;
    public boolean a;
    public boolean b;

    @Override // X.InterfaceC1652750t0A
    public final void LIZJ() {
        this.a = false;
        this.b = true;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        if (this.b) {
            return this.a;
        }
        return super.hasOverlappingRendering();
    }

    public static void setHookDrawChild(InterfaceC285470B0s interfaceC285470B0s) {
        c = interfaceC285470B0s;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateLayoutParams(attributeSet);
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
                CatcherTrace.reportThrowable(e, "c.b.highperformanceview.hpview.HPRelativeLayout", "com_bytedance_highperformanceview_hpview_HPRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C285500B0v(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        InterfaceC285470B0s interfaceC285470B0s = c;
        if (interfaceC285470B0s != null && interfaceC285470B0s.LIZ(this, view, j)) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public C285500B0v(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
