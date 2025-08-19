package X;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AuQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C281830AuQ extends FrameLayout {
    public InterfaceC281840AuR a;
    public InterfaceC281820AuP b;

    public final InterfaceC281850AuS getOnTouchEventListener() {
        return null;
    }

    public final void setOnTouchEventListener(InterfaceC281850AuS interfaceC281850AuS) {
    }

    public final InterfaceC281840AuR getOnDispatchTouchEventListener() {
        return this.a;
    }

    public final InterfaceC281820AuP getOnInterceptTouchEventListener() {
        return this.b;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        if (Build.VERSION.SDK_INT <= 23) {
            return false;
        }
        return super.hasOverlappingRendering();
    }

    public final void setOnDispatchTouchEventListener(InterfaceC281840AuR interfaceC281840AuR) {
        this.a = interfaceC281840AuR;
    }

    public final void setOnInterceptTouchEventListener(InterfaceC281820AuP interfaceC281820AuP) {
        this.b = interfaceC281820AuP;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        InterfaceC281840AuR interfaceC281840AuR = this.a;
        if (interfaceC281840AuR != null) {
            interfaceC281840AuR.onDispatchTouchEvent(ev);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(event));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.ba.InterceptableFrameLayout", "com_ss_android_ugc_aweme_minilunaplayer_views_base_InterceptableFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC281820AuP interfaceC281820AuP = this.b;
        if (interfaceC281820AuP != null) {
            zOnInterceptTouchEvent = interfaceC281820AuP.onInterceptTouchEvent(ev);
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.ba.InterceptableFrameLayout", "com_ss_android_ugc_aweme_minilunaplayer_views_base_InterceptableFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C281830AuQ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C281830AuQ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
