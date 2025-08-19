package X;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21180417nr {
    public static final <T> Observable<T> LIZ(final InterfaceC21157917kE<T> interfaceC21157917kE, final boolean z) {
        Intrinsics.checkNotNullParameter(interfaceC21157917kE, "<this>");
        Observable<T> observableCreate = Observable.create(new ObservableOnSubscribe<T>(interfaceC21157917kE, z) { // from class: X.17ns
            public final InterfaceC21157917kE<T> LIZ;
            public final boolean LIZIZ;

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<T> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final Disposable disposableLIZ = this.LIZ.LIZ(new InterfaceC21158017kF() { // from class: X.17oo
                    @Override // X.InterfaceC21158017kF
                    public final void LIZ(Object newValue) {
                        ObservableEmitter observableEmitter = emitter;
                        Intrinsics.checkNotNullParameter(newValue, "newValue");
                        observableEmitter.onNext(newValue);
                    }
                });
                emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.17p8
                    @Override // X.InterfaceC1630620sQT
                    public final void cancel() {
                        disposableLIZ.dispose();
                    }
                });
                if (this.LIZIZ) {
                    emitter.onNext(this.LIZ.getValue());
                }
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC21157917kE, "property");
                this.LIZ = interfaceC21157917kE;
                this.LIZIZ = z;
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(source)");
        return observableCreate;
    }
}
