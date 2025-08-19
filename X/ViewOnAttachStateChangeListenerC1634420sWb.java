package X;

import android.view.View;
import io.reactivex.android.MainThreadDisposable;

/* renamed from: X.0sWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class ViewOnAttachStateChangeListenerC1634420sWb extends MainThreadDisposable implements View.OnAttachStateChangeListener {
    public final View b;
    public final InterfaceC1629260sOH c;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // io.reactivex.android.MainThreadDisposable
    public final void onDispose() {
        this.b.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        if (!isDisposed()) {
            this.c.onComplete();
        }
    }

    public ViewOnAttachStateChangeListenerC1634420sWb(View view, InterfaceC1629260sOH interfaceC1629260sOH) {
        this.b = view;
        this.c = interfaceC1629260sOH;
    }
}
