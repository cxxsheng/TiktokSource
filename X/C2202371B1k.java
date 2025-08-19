package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B1k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202371B1k implements InterfaceC2202401B1n {
    public final CopyOnWriteArrayList<InterfaceC2202451B1s> a = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC2202401B1n
    public final void PC(final C2202391B1m listener, Fragment fragment) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.contains(listener)) {
            return;
        }
        Lifecycle lifecycle = fragment.getLifecycle();
        if (lifecycle != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.1B1l
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        this.a.a.remove(listener);
                    }
                }
            });
        }
        this.a.add(listener);
    }
}
