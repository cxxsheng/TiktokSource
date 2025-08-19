package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

/* renamed from: X.1AJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2181711AJy extends LiveData<T>.d implements LifecycleEventObserver {
    public final LifecycleOwner d;
    public final /* synthetic */ LiveData e;

    @Override // androidx.lifecycle.LiveData.d
    public final void LIZIZ() {
        this.d.getLifecycle().removeObserver(this);
    }

    @Override // androidx.lifecycle.LiveData.d
    public final boolean LIZLLL() {
        return this.d.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
    }

    @Override // androidx.lifecycle.LiveData.d
    public final boolean LIZJ(LifecycleOwner lifecycleOwner) {
        if (this.d == lifecycleOwner) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Lifecycle.State currentState = this.d.getLifecycle().getCurrentState();
        if (currentState == Lifecycle.State.DESTROYED) {
            this.e.removeObserver(this.a);
            return;
        }
        Lifecycle.State state = null;
        while (state != currentState) {
            LIZ(LIZLLL());
            state = currentState;
            currentState = this.d.getLifecycle().getCurrentState();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2181711AJy(LiveData liveData, LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
        super(observer);
        this.e = liveData;
        this.d = lifecycleOwner;
    }
}
