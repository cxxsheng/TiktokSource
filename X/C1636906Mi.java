package X;

import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Mi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1636906Mi extends LifecycleRegistry implements C06LY {
    public final LifecycleOwner a;
    public final Set<InterfaceC1637106Mk> b;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1636906Mi(LifecycleOwner provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
        this.b = new LinkedHashSet();
    }

    @Override // androidx.lifecycle.LifecycleRegistry, androidx.lifecycle.Lifecycle
    public final void addObserver(LifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<InterfaceC1637106Mk> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(observer);
        }
        super.addObserver(observer);
        Iterator<InterfaceC1637106Mk> it2 = this.b.iterator();
        while (it2.hasNext()) {
            it2.next().LIZJ(observer);
        }
    }

    @Override // androidx.lifecycle.LifecycleRegistry, androidx.lifecycle.Lifecycle
    public final void removeObserver(LifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<InterfaceC1637106Mk> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZ(observer);
        }
        super.removeObserver(observer);
        Iterator<InterfaceC1637106Mk> it2 = this.b.iterator();
        while (it2.hasNext()) {
            it2.next().LIZIZ(observer);
        }
    }
}
