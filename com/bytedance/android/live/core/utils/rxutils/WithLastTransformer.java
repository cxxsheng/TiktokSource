package com.bytedance.android.live.core.utils.rxutils;

import X.C1101610efE;
import X.C612302Kg;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class WithLastTransformer<T> implements ObservableTransformer<T, C1101610efE<T>> {
    public T a;

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource<C1101610efE<T>> apply(Observable<T> upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        ObservableSource<C1101610efE<T>> map = upstream.map(new C612302Kg(new ALambdaS914S0100000_30((WithLastTransformer) this, 789)));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
