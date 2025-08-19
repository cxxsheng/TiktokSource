package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355630DqA implements InterfaceC355970Dqi {
    public final SlcRenderContext LIZ;

    @Override // X.InterfaceC355970Dqi
    public final void LIZIZ(boolean z) {
        SlcRenderContext slcRenderContext = this.LIZ;
        if (slcRenderContext != null) {
            slcRenderContext.clearFocus(z);
        }
    }

    public final void LIZLLL(String str) {
        SlcRenderContext slcRenderContext = this.LIZ;
        if (slcRenderContext != null) {
            slcRenderContext.setLogId(str);
        }
    }

    @Override // X.InterfaceC355970Dqi
    public final void LIZ(SlcKeyboardMonitor.IKeyboardBehaviorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SlcRenderContext slcRenderContext = this.LIZ;
        if (slcRenderContext != null) {
            slcRenderContext.unRegisterKeyboardListener(listener);
        }
    }

    @Override // X.InterfaceC355970Dqi
    public final void LIZJ(C355510Dpy listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SlcRenderContext slcRenderContext = this.LIZ;
        if (slcRenderContext != null) {
            slcRenderContext.registerKeyboardListener(listener);
        }
    }

    @Override // X.InterfaceC355970Dqi
    public final void dispatchTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        SlcRenderContext slcRenderContext = this.LIZ;
        if (slcRenderContext != null) {
            slcRenderContext.dispatchTouchEvent(e);
        }
    }

    public C355630DqA(InterfaceC355980Dqj platformContainerDelegate, SlcRenderContext slcRenderContext) {
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        this.LIZ = slcRenderContext;
    }

    @Override // X.InterfaceC355970Dqi
    public final View findViewBySliceKey(View view, String str) {
        SlcRenderContext slcRenderContext;
        if (view == null || (slcRenderContext = this.LIZ) == null) {
            return null;
        }
        return slcRenderContext.findViewBySliceKey(view, str);
    }
}
