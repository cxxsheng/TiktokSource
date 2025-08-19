package Y;

import X.C12Z6;
import X.C19865912hK;
import X.C2257881DIx;
import X.InterfaceC1626610sK0;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class AOSubscribeS28S0100100_39 implements ObservableOnSubscribe {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<T> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS28S0100100_39 aOSubscribeS28S0100100_39, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C2257881DIx c2257881DIx = C19865912hK.LIZIZ;
        long j = aOSubscribeS28S0100100_39.j1;
        final C12Z6 c12z6 = (C12Z6) aOSubscribeS28S0100100_39.l0;
        c2257881DIx.LIZLLL(j, c12z6, new InterfaceC1626610sK0() { // from class: X.12NC
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
            @Override // X.InterfaceC1626610sK0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.AbstractC1607270roo<X.C19867812hd, ? extends java.lang.Exception> r16) {
                /*
                    Method dump skipped, instructions count: 245
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C12NC.LIZ(X.0roo):void");
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS28S0100100_39 aOSubscribeS28S0100100_39, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C19865912hK.LIZIZ.LIZLLL(aOSubscribeS28S0100100_39.j1, (C12Z6) aOSubscribeS28S0100100_39.l0, new InterfaceC1626610sK0() { // from class: X.0sFD
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1626610sK0
            public final void LIZ(AbstractC1607270roo<C19867812hd, ? extends Exception> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ObservableEmitter<C19867812hd> observableEmitter = emitter;
                if (result instanceof C1607250rom) {
                    V v = ((C1607250rom) result).LIZIZ;
                    if (!observableEmitter.isDisposed()) {
                        observableEmitter.onNext(v);
                        observableEmitter.onComplete();
                        return;
                    }
                    return;
                }
                if (result instanceof C1607260ron) {
                    E e = ((C1607260ron) result).LIZIZ;
                    if (observableEmitter.isDisposed()) {
                        return;
                    }
                    observableEmitter.onError(e);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        });
    }

    public AOSubscribeS28S0100100_39(long j, C12Z6 c12z6, int i) {
        this.$t = i;
        this.j1 = j;
        this.l0 = c12z6;
    }
}
