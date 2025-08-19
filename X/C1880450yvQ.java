package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880450yvQ<T> implements InterfaceC1880400yvL<T>, LifecycleEventObserver {
    public final LifecycleOwner a;
    public final InterfaceC1880400yvL<T> b;

    @Override // X.InterfaceC1880400yvL
    public final void LIZ(AbstractC1880370yvI observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
    }

    @Override // X.InterfaceC1880400yvL
    public final void LIZLLL(AbstractC1880370yvI observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
    }

    @Override // X.InterfaceC1880400yvL
    public final void LIZIZ(C0QQ5<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        if (this.a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            this.b.LIZIZ(observable);
        }
    }

    @Override // X.InterfaceC1880400yvL
    public final void LIZJ(C0QQ5<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        if (this.a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            this.b.LIZJ(observable);
        }
    }

    @Override // X.InterfaceC1880400yvL
    public final void LJ(C0QQ5<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        if (this.a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            this.b.LJ(observable);
        }
    }

    @Override // X.InterfaceC1880400yvL
    public final void LJFF(C0QQ5<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        if (this.a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            this.b.LJFF(observable);
        }
    }

    public C1880450yvQ(LifecycleOwner owner, InterfaceC1880400yvL<T> delegate) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = owner;
        this.b = delegate;
        owner.getLifecycle().addObserver(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.a.getLifecycle().removeObserver(this);
        }
    }
}
