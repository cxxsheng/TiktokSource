package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* renamed from: X.1AK4, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AK4 extends C1AK1<T>.d implements LifecycleEventObserver {
    public final LifecycleOwner e;
    public final /* synthetic */ C1AK1 f;

    @Override // X.C1AK1.d
    public final void LIZIZ() {
        this.e.getLifecycle().removeObserver(this);
    }

    @Override // X.C1AK1.d
    public final boolean LIZLLL() {
        return this.e.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
    }

    @Override // X.C1AK1.d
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
            this.f.LJ(this.a);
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
    public C1AK4(C1AK1 c1ak1, LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
        super(observer);
        this.f = c1ak1;
        this.e = lifecycleOwner;
    }
}
