package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* renamed from: X.1Azv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201961Azv implements LifecycleOwner {
    public LifecycleRegistry a;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        if (this.a == null) {
            this.a = new LifecycleRegistry(this);
        }
        return this.a;
    }

    public final void LIZ(Lifecycle.Event event) {
        if (this.a == null) {
            this.a = new LifecycleRegistry(this);
        }
        this.a.handleLifecycleEvent(event);
    }
}
