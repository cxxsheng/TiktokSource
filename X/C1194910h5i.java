package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* renamed from: X.0h5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194910h5i implements InterfaceC1196780h8j<Object>, ByteXGenericLifecycleObserver {
    public final /* synthetic */ InterfaceC1196780h8j<Object> a;
    public final /* synthetic */ C1196770h8i<Object> b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC1196780h8j
    public final Observer<Object> QP0() {
        return this.a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.b.LIZ.remove(this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1196780h8j<Object> interfaceC1196780h8j = this.a;
        if (interfaceC1196780h8j != null) {
            interfaceC1196780h8j.onChanged(obj);
        }
    }

    public C1194910h5i(LifecycleOwner lifecycleOwner, C1194870h5e c1194870h5e, C1196770h8i c1196770h8i) {
        this.a = c1194870h5e;
        this.b = c1196770h8i;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
