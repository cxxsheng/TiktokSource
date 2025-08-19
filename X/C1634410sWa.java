package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.subjects.BehaviorSubject;

/* renamed from: X.0sWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634410sWa extends MainThreadDisposable implements LifecycleObserver {
    public final Lifecycle b;
    public final Observer<? super Lifecycle.Event> c;
    public final BehaviorSubject<Lifecycle.Event> d;

    @Override // io.reactivex.android.MainThreadDisposable
    public final void onDispose() {
        this.b.removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    public void onStateChange(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (!isDisposed()) {
            if (event != Lifecycle.Event.ON_CREATE || this.d.getValue() != event) {
                this.d.onNext(event);
            }
            this.c.onNext(event);
        }
    }

    public C1634410sWa(Lifecycle lifecycle, Observer<? super Lifecycle.Event> observer, BehaviorSubject<Lifecycle.Event> behaviorSubject) {
        this.b = lifecycle;
        this.c = observer;
        this.d = behaviorSubject;
    }
}
