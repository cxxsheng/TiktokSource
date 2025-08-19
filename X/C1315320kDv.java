package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0kDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315320kDv<T> {
    public final ArrayList<InterfaceC1315350kDy<T>> LIZ = new ArrayList<>();

    public final void LIZIZ(Fragment fragment) {
        fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0kDw
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void onDestroy() {
                C1315320kDv c1315320kDv = this.a;
                c1315320kDv.LIZ.clear();
                C1315290kDs c1315290kDsLIZ = C1315290kDs.LIZ();
                synchronized (c1315290kDsLIZ) {
                    c1315290kDsLIZ.LIZ.values().remove(c1315320kDv);
                }
            }
        });
    }

    public final void LIZJ(T t2) {
        Iterator<InterfaceC1315350kDy<T>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onSuccess(t2);
        }
        this.LIZ.clear();
        C1315290kDs c1315290kDsLIZ = C1315290kDs.LIZ();
        synchronized (c1315290kDsLIZ) {
            c1315290kDsLIZ.LIZ.values().remove(this);
        }
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, final InterfaceC1315350kDy interfaceC1315350kDy) {
        if (!this.LIZ.contains(interfaceC1315350kDy)) {
            this.LIZ.add(interfaceC1315350kDy);
        }
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0kDx
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void onDestroy() {
                C1315320kDv c1315320kDv = this.b;
                c1315320kDv.LIZ.remove(interfaceC1315350kDy);
            }
        });
    }
}
