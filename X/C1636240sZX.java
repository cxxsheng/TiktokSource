package X;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.concurrent.Callable;

/* renamed from: X.0sZX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final /* synthetic */ class C1636240sZX implements ObservableOnSubscribe {
    public final /* synthetic */ Callable LIZ;

    public /* synthetic */ C1636240sZX(Callable callable) {
        this.LIZ = callable;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter) {
        try {
            observableEmitter.onNext(this.LIZ.call());
            observableEmitter.onComplete();
        } catch (Throwable th) {
            observableEmitter.tryOnError(th);
        }
    }
}
