package X;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bVf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980360bVf {
    public Disposable LIZ;

    public final void LIZ() {
        Disposable disposable = this.LIZ;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.LIZ;
            if (disposable2 == null) {
                Intrinsics.throwNpe();
            }
            disposable2.dispose();
        }
    }

    public final void LIZIZ(long j, final Function1<? super Long, Unit> function1) {
        Observable.timer(j, TimeUnit.MILLISECONDS).subscribe(new Observer<Long>() { // from class: X.0bVg
            @Override // io.reactivex.Observer
            public final void onComplete() {
                this.a.LIZ();
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                this.a.LIZ();
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                this.a.LIZ = disposable;
            }

            @Override // io.reactivex.Observer
            public final void onNext(Long l) {
                function1.invoke(Long.valueOf(l.longValue()));
            }
        });
    }
}
