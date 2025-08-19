package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.subjects.BehaviorSubject;

/* renamed from: X.0sWY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634390sWY extends Observable<Lifecycle.Event> {
    public final Lifecycle a;
    public final BehaviorSubject<Lifecycle.Event> b = BehaviorSubject.create();

    public C1634390sWY(Lifecycle lifecycle) {
        this.a = lifecycle;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Lifecycle.Event> observer) {
        C1634410sWa c1634410sWa = new C1634410sWa(this.a, observer, this.b);
        observer.onSubscribe(c1634410sWa);
        try {
            if (!C1634480sWh.LIZ.getAsBoolean()) {
                observer.onError(new IllegalStateException("Lifecycles can only be bound to on the main thread!"));
                return;
            }
            this.a.addObserver(c1634410sWa);
            if (c1634410sWa.isDisposed()) {
                this.a.removeObserver(c1634410sWa);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.rx.aut8.a.aut21", "ochmaith", "java/lang/Exception", ProfileManager.VERSION);
            throw ExceptionHelper.wrapOrThrow(e);
        }
    }
}
