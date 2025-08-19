package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* renamed from: X.0yY4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865970yY4 implements LifecycleOwner {
    public final LifecycleRegistry a = new LifecycleRegistry(this);

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.a;
    }

    public C1865970yY4() {
        this.a.setCurrentState(Lifecycle.State.CREATED);
    }
}
