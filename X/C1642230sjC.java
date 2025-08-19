package X;

import Y.AConsumerS119S0100000_32;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642230sjC<S> {
    public final Observable<S> LIZ;
    public final Function2<S, InterfaceC1642120sj1, Unit> LIZIZ;

    public final Disposable LIZ(C1642390sjS service) {
        Intrinsics.checkNotNullParameter(service, "service");
        Disposable disposableSubscribe = this.LIZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32((C1642230sjC) this, (C1642230sjC<Object>) service, (InterfaceC1642120sj1) 97), 187));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1642230sjC(Observable<S> state, Function2<? super S, ? super InterfaceC1642120sj1, Unit> emitter) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        this.LIZ = state;
        this.LIZIZ = emitter;
    }
}
