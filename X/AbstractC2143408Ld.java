package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2143408Ld extends FrameLayout {
    public InterfaceC2349661GrZ a;
    public InterfaceC2143508Le b;

    public final InterfaceC2143508Le getLifecycle() {
        return this.b;
    }

    public final InterfaceC2349661GrZ getPlayer() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC2349661GrZ interfaceC2349661GrZ = this.a;
        if (interfaceC2349661GrZ != null) {
            interfaceC2349661GrZ.LIZIZ();
        }
        InterfaceC2143508Le interfaceC2143508Le = this.b;
        if (interfaceC2143508Le != null) {
            interfaceC2143508Le.onAttachedToWindow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC2349661GrZ interfaceC2349661GrZ = this.a;
        if (interfaceC2349661GrZ != null) {
            interfaceC2349661GrZ.detach();
        }
        InterfaceC2143508Le interfaceC2143508Le = this.b;
        if (interfaceC2143508Le != null) {
            interfaceC2143508Le.onDetachedFromWindow();
        }
    }

    public final void setLifecycle(InterfaceC2143508Le interfaceC2143508Le) {
        this.b = interfaceC2143508Le;
    }

    public final void setPlayer(InterfaceC2349661GrZ interfaceC2349661GrZ) {
        this.a = interfaceC2349661GrZ;
    }

    public AbstractC2143408Ld(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context, null, 0);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.com.LynxAudioView", "com_bytedance_ies_xelement_common_LynxAudioView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
