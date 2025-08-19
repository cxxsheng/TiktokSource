package X;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;

/* renamed from: X.0wKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1780750wKc implements InterfaceC1780760wKd {
    public final GestureDetector LIZ;

    @Override // X.InterfaceC1780760wKd
    public final boolean LIZ() {
        return this.LIZ.isLongpressEnabled();
    }

    @Override // X.InterfaceC1780760wKd
    public final void LIZIZ(boolean z) {
        this.LIZ.setIsLongpressEnabled(z);
    }

    @Override // X.InterfaceC1780760wKd
    public final void LIZJ(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.LIZ.setOnDoubleTapListener(onDoubleTapListener);
    }

    public C1780750wKc(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.LIZ = new GestureDetector(context, onGestureListener, handler);
    }
}
