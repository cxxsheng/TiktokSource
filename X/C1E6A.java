package X;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.1E6A, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E6A implements LifecycleEventObserver, InterfaceC773780UGv {
    public final Lifecycle a;
    public final OnBackPressedCallback b;
    public InterfaceC773780UGv c;
    public final /* synthetic */ OnBackPressedDispatcher d;

    @Override // X.InterfaceC773780UGv
    public final void cancel() {
        this.a.removeObserver(this);
        this.b.removeCancellable(this);
        InterfaceC773780UGv interfaceC773780UGv = this.c;
        if (interfaceC773780UGv != null) {
            interfaceC773780UGv.cancel();
            this.c = null;
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            this.c = this.d.addCancellableCallback(this.b);
            return;
        }
        if (event == Lifecycle.Event.ON_STOP) {
            InterfaceC773780UGv interfaceC773780UGv = this.c;
            if (interfaceC773780UGv == null) {
                return;
            }
            interfaceC773780UGv.cancel();
            return;
        }
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        cancel();
    }

    public C1E6A(OnBackPressedDispatcher onBackPressedDispatcher, Lifecycle lifecycle, OnBackPressedCallback onBackPressedCallback) {
        this.d = onBackPressedDispatcher;
        this.a = lifecycle;
        this.b = onBackPressedCallback;
        lifecycle.addObserver(this);
    }
}
