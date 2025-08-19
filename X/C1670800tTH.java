package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tTH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670800tTH implements InterfaceC1670710tT8 {
    public boolean a;
    public final C1670730tTA b = new C1670730tTA(this);
    public View c;

    @Override // X.InterfaceC1670710tT8
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1670710tT8
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1670710tT8
    public final void LJ() {
    }

    @Override // X.InterfaceC1670710tT8
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC1670710tT8
    public final boolean LJIILIIL(MotionEvent motionEvent, MotionEvent e2, float f) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        return false;
    }

    @Override // X.InterfaceC1670710tT8
    public final boolean LIZ() {
        IMLog.LIZIZ("pinchRSM", "onPinchEnd called");
        if (!this.a) {
            return true;
        }
        this.a = false;
        LIZLLL(false);
        return true;
    }

    @Override // X.InterfaceC1670710tT8
    public final void LJIIJJI(float f) {
        IMLog.LIZIZ("pinchRSM", "onPinchBegin called");
        if (this.a) {
            return;
        }
        this.a = true;
        LIZLLL(true);
    }

    public final void LIZLLL(boolean z) {
        ViewParent parent;
        ViewParent parent2;
        ViewParent parent3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDisallowInterceptTouchEvent = ");
        sb.append(z);
        IMLog.LIZIZ("pinchRSM", StringBuilderCache.release(sb));
        View view = this.c;
        if (view != null && (parent = view.getParent()) != null && (parent2 = parent.getParent()) != null && (parent3 = parent2.getParent()) != null) {
            parent3.requestDisallowInterceptTouchEvent(z);
        }
    }
}
