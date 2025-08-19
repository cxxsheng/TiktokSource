package X;

import X.C1AK2;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

/* renamed from: X.1AK3, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AK3 extends C1AK2<T>.b implements LifecycleEventObserver {
    public final LifecycleOwner e;
    public final /* synthetic */ C1AK2 f;

    @Override // X.C1AK2.b
    public final void LIZIZ() {
        this.e.getLifecycle().removeObserver(this);
    }

    @Override // X.C1AK2.b
    public final boolean LIZLLL() {
        return this.e.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
    }

    @Override // X.C1AK2.b
    public final boolean LIZJ(LifecycleOwner lifecycleOwner) {
        if (this.e == lifecycleOwner) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Lifecycle.State currentState = this.e.getLifecycle().getCurrentState();
        if (currentState == Lifecycle.State.DESTROYED) {
            C1AK2 c1ak2 = this.f;
            Object obj = this.a;
            c1ak2.getClass();
            C1AK2.LIZ("removeObserver");
            C1AK2.b bVar = (C1AK2.b) c1ak2.LIZIZ.LIZLLL(obj);
            if (bVar != null) {
                bVar.LIZIZ();
                bVar.LIZ(false);
                return;
            }
            return;
        }
        Lifecycle.State state = null;
        while (state != currentState) {
            LIZ(LIZLLL());
            state = currentState;
            currentState = this.e.getLifecycle().getCurrentState();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1AK3(C1AK2 c1ak2, Fragment fragment, Observer observer) {
        super(observer);
        this.f = c1ak2;
        this.e = fragment;
    }
}
