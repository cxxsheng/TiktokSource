package X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.smartrefresh.layout.constant.RefreshState;
import com.lynx.tasm.behavior.LynxContext;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ESx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285961ESx extends FrameLayout implements C1ET4 {
    @Override // X.C1ET2
    public final void LIZ(float f, int i, int i2, boolean z, int i3) {
    }

    @Override // X.C1ET4
    public final boolean LIZIZ(boolean z) {
        return true;
    }

    @Override // X.C1ET2
    public final boolean LJ() {
        return false;
    }

    @Override // X.C1ET2
    public final void LJIIIIZZ(float f, int i, int i2) {
    }

    @Override // X.C1ET2
    public final int LJIIIZ(C1EZB refreshLayout, boolean z) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        return 0;
    }

    @Override // X.C1ET2
    public final void LJIILIIL(InterfaceC2285931ESu refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
    }

    @Override // X.C1ET3
    public final void LJIILJJIL(InterfaceC2285931ESu refreshLayout, RefreshState oldState, RefreshState newState) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // X.C1ET2
    public final void LJIILLIIL(C1EZC kernel, int i, int i2) {
        Intrinsics.checkNotNullParameter(kernel, "kernel");
    }

    @Override // X.C1ET2
    public final void LJIIZILJ(InterfaceC2285931ESu refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
    }

    @Override // X.C1ET2
    public View getView() {
        return this;
    }

    @Override // X.C1ET2
    public void setPrimaryColors(int... colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
    }

    @Override // X.C1ET2
    public C1ET0 getSpinnerStyle() {
        C1ET0 Translate = C1ET0.LIZJ;
        Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
        return Translate;
    }

    public C2285961ESx(LynxContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context, null, 0);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.RefreshFooterView", "com_bytedance_ies_xelement_RefreshFooterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
