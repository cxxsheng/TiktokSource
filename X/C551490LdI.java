package X;

import X.InterfaceC551500LdJ;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C551490LdI<T extends InterfaceC551500LdJ> implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final LifecycleOwnerType a;
    public final Function0<List<T>> b;

    public final List<T> LIZIZ() {
        return this.b.invoke();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC551500LdJ) it.next()).LJIIL(this.a);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC551500LdJ) it.next()).LJIIIIZZ(this.a);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC551500LdJ) it.next()).LIZJ(this.a);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC551500LdJ) it.next()).LJIIIZ(this.a);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC551500LdJ) it.next()).LJI(this.a);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC551500LdJ) it.next()).LJ(this.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C551490LdI(LifecycleOwner lifecycleOwner, LifecycleOwnerType lifecycleOwnerType, Function0<? extends List<? extends T>> block) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(lifecycleOwnerType, "lifecycleOwnerType");
        Intrinsics.checkNotNullParameter(block, "block");
        this.a = lifecycleOwnerType;
        this.b = block;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
