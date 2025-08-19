package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AEI, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AEI implements LifecycleEventObserver {
    public final /* synthetic */ LifecycleOwner a;
    public final /* synthetic */ C1AFJ<Object> b;
    public final /* synthetic */ C1AFQ<Object> c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getTargetState() == Lifecycle.State.DESTROYED) {
            this.a.getLifecycle().removeObserver(this);
            this.b.LJII(this.c);
        }
    }

    public C1AEI(LifecycleOwner lifecycleOwner, C1AFJ<Object> c1afj, C1AFQ<Object> c1afq) {
        this.a = lifecycleOwner;
        this.b = c1afj;
        this.c = c1afq;
    }
}
