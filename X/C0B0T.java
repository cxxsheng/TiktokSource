package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B0T, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0T implements C0B0X, LifecycleEventObserver {
    public final LifecycleOwner a;
    public final LifecycleRegistry b;

    @Override // X.C0B0X
    public final Lifecycle bW() {
        return this.b;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return bW();
    }

    public final void LIZ(Lifecycle.State state) {
        this.b.setCurrentState(state);
    }

    public C0B0T(LifecycleOwner parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = parent;
        this.b = new LifecycleRegistry(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (C277610Anc.LIZ[event.ordinal()]) {
            case 1:
                LIZ(Lifecycle.State.CREATED);
                break;
            case 2:
                LIZ(Lifecycle.State.STARTED);
                break;
            case 3:
                LIZ(Lifecycle.State.RESUMED);
                break;
            case 4:
                LIZ(Lifecycle.State.STARTED);
                break;
            case 5:
                LIZ(Lifecycle.State.CREATED);
                break;
            case 6:
                LIZ(Lifecycle.State.DESTROYED);
                this.a.getLifecycle().removeObserver(this);
                break;
        }
    }
}
