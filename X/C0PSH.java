package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;

/* renamed from: X.0PSH, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PSH implements InterfaceC1429805bx {
    public final LifecycleRegistry a = new LifecycleRegistry(this);

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    public C0PSH() {
        this.a.setCurrentState(Lifecycle.State.CREATED);
    }
}
