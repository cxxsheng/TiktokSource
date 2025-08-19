package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1637006Mj extends AbstractC1430105c0 implements C06LY {
    public final Lifecycle a;
    public final Set<InterfaceC1637106Mk> b;

    @Override // X.AbstractC1430105c0
    public final Lifecycle.State LIZLLL() {
        return this.a.getCurrentState();
    }

    @Override // X.C06LY
    public final boolean LIZ(C06LU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.b.add(listener);
    }

    @Override // X.C06LY
    public final boolean LIZIZ(C06LU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.b.remove(listener);
    }

    public C1637006Mj(Lifecycle originLifecycle) {
        Intrinsics.checkNotNullParameter(originLifecycle, "originLifecycle");
        this.a = originLifecycle;
        this.b = new LinkedHashSet();
    }

    @Override // androidx.lifecycle.Lifecycle
    public final void addObserver(LifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<InterfaceC1637106Mk> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(observer);
        }
        this.a.addObserver(observer);
        Iterator<InterfaceC1637106Mk> it2 = this.b.iterator();
        while (it2.hasNext()) {
            it2.next().LIZJ(observer);
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    public final void removeObserver(LifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<InterfaceC1637106Mk> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZ(observer);
        }
        this.a.removeObserver(observer);
        Iterator<InterfaceC1637106Mk> it2 = this.b.iterator();
        while (it2.hasNext()) {
            it2.next().LIZIZ(observer);
        }
    }
}
