package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;

/* renamed from: X.1GLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335031GLq implements C0B0X {
    public final LifecycleRegistry a = new LifecycleRegistry(this);

    @Override // X.C0B0X
    public final Lifecycle bW() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return bW();
    }
}
