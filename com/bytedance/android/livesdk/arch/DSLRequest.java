package com.bytedance.android.livesdk.arch;

import Y.AConsumerS117S0100000_30;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class DSLRequest<T> {
    public final Observable<T> LIZ;
    public Function0<Unit> LIZIZ;
    public Function1<? super T, Unit> LIZJ;
    public Function1<? super Throwable, Unit> LIZLLL;

    public final Disposable LIZ() {
        Function0<Unit> function0 = this.LIZIZ;
        if (function0 != null) {
            function0.invoke();
        }
        Disposable disposableSubscribe = this.LIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30((DSLRequest) this, 1042), 451), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30((DSLRequest) this, 1043), 451));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public DSLRequest(Observable<T> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = request;
    }
}
