package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleRegistry;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0zQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1899920zQp extends Lifecycle {
    public final LifecycleRegistry a;
    public final List<LifecycleObserver> b = new ArrayList();

    @Override // androidx.lifecycle.Lifecycle
    public final Lifecycle.State getCurrentState() {
        return this.a.getCurrentState();
    }

    public final void handleLifecycleEvent(Lifecycle.Event event) {
        this.a.handleLifecycleEvent(event);
    }

    public C1899920zQp(LifecycleRegistry lifecycleRegistry) {
        this.a = lifecycleRegistry;
    }

    @Override // androidx.lifecycle.Lifecycle
    public final void addObserver(LifecycleObserver lifecycleObserver) {
        if (lifecycleObserver == null) {
            return;
        }
        ((ArrayList) this.b).add(lifecycleObserver);
        this.a.addObserver(lifecycleObserver);
    }

    @Override // androidx.lifecycle.Lifecycle
    public final void removeObserver(LifecycleObserver lifecycleObserver) {
        if (lifecycleObserver == null) {
            return;
        }
        ((ArrayList) this.b).remove(lifecycleObserver);
        this.a.removeObserver(lifecycleObserver);
    }
}
