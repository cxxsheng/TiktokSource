package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* renamed from: X.0tKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1665490tKi extends AbstractC1330370kcC implements LifecycleOwner {
    public final LifecycleRegistry h = new LifecycleRegistry(this);

    @Override // X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.h;
    }

    @Override // X.AbstractC1330370kcC
    public void onCreate() {
        super.onCreate();
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @Override // X.AbstractC1330370kcC
    public void onDestroy() {
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        super.onDestroy();
    }

    @Override // X.AbstractC1330370kcC
    public void onPause() {
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        super.onPause();
    }

    @Override // X.AbstractC1330370kcC
    public void onResume() {
        super.onResume();
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @Override // X.AbstractC1330370kcC
    public final void onStart() {
        super.onStart();
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @Override // X.AbstractC1330370kcC
    public final void onStop() {
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        super.onStop();
    }
}
