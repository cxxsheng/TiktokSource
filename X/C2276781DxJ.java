package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* renamed from: X.1DxJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2276781DxJ implements LifecycleOwner {
    public final LifecycleRegistry a = new LifecycleRegistry(this);

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.a;
    }

    public C2276781DxJ() {
        this.a.setCurrentState(Lifecycle.State.CREATED);
    }
}
