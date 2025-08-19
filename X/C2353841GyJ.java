package X;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353841GyJ implements InterfaceC2353891GyO {
    public final C2353871GyM a = new C2353871GyM();
    public final /* synthetic */ ViewOnTouchListenerC2353821GyH b;

    @Override // X.InterfaceC2353891GyO
    public final boolean LIZIZ() {
        ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH = this.b;
        C2353831GyI c2353831GyI = viewOnTouchListenerC2353821GyH.d;
        viewOnTouchListenerC2353821GyH.a = c2353831GyI;
        if (c2353831GyI != null) {
            c2353831GyI.LIZLLL();
            return false;
        }
        return false;
    }

    public C2353841GyJ(ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH) {
        this.b = viewOnTouchListenerC2353821GyH;
    }

    @Override // X.InterfaceC2353891GyO
    public final boolean LIZ(MotionEvent event) {
        float f;
        Intrinsics.checkNotNullParameter(event, "event");
        C2353881GyN c2353881GyN = this.b.e;
        if (c2353881GyN.LIZ != event.getPointerId(0)) {
            ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH = this.b;
            C2353831GyI c2353831GyI = viewOnTouchListenerC2353821GyH.d;
            viewOnTouchListenerC2353821GyH.a = c2353831GyI;
            if (c2353831GyI != null) {
                c2353831GyI.LIZLLL();
            }
            return true;
        }
        ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH2 = this.b;
        ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH3 = viewOnTouchListenerC2353821GyH2.f;
        if (!viewOnTouchListenerC2353821GyH2.LJIJJLI(viewOnTouchListenerC2353821GyH3, this.a, event)) {
            return true;
        }
        C2353871GyM c2353871GyM = this.a;
        float f2 = c2353871GyM.LIZIZ;
        boolean z = c2353871GyM.LIZJ;
        boolean z2 = c2353881GyN.LIZJ;
        if (z == z2) {
            f = 2.0f;
        } else {
            f = 1.0f;
        }
        float f3 = c2353871GyM.LIZ + (f2 / f);
        if (!z2 ? !z || f3 < c2353881GyN.LIZIZ : z || f3 > c2353881GyN.LIZIZ) {
            if (viewOnTouchListenerC2353821GyH3.getParent() != null) {
                viewOnTouchListenerC2353821GyH3.getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (event.getEventTime() - event.getHistoricalEventTime(0) > 0) {
                this.b.getClass();
            }
            this.b.getClass();
            viewOnTouchListenerC2353821GyH3.setTranslationX(f3);
            return true;
        }
        ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH4 = this.b;
        float f4 = c2353881GyN.LIZIZ;
        viewOnTouchListenerC2353821GyH4.getClass();
        viewOnTouchListenerC2353821GyH3.setTranslationX(f4);
        event.offsetLocation(0.0f, f4 - event.getX(0));
        ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH5 = this.b;
        viewOnTouchListenerC2353821GyH5.a = viewOnTouchListenerC2353821GyH5.b;
        return true;
    }
}
