package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203591B6c implements LifecycleOwner {
    public final LifecycleOwner a;
    public final LifecycleRegistry b;
    public final C2203601B6d c;
    public boolean d;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public final void LIZ() {
        Lifecycle.State currentState;
        LifecycleRegistry lifecycleRegistry = this.b;
        if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED && !this.d) {
            currentState = Lifecycle.State.STARTED;
        } else {
            currentState = this.a.getLifecycle().getCurrentState();
        }
        lifecycleRegistry.setCurrentState(currentState);
        if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            this.a.getLifecycle().removeObserver(this.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1B6d, androidx.lifecycle.LifecycleObserver] */
    public C2203591B6c(LifecycleOwner delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = delegate;
        this.b = new LifecycleRegistry(this);
        ?? r1 = new LifecycleEventObserver() { // from class: X.1B6d
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
                Intrinsics.checkNotNullParameter(event, "<unused var>");
                this.a.LIZ();
            }
        };
        this.c = r1;
        delegate.getLifecycle().addObserver(r1);
        LIZ();
        this.d = true;
    }
}
