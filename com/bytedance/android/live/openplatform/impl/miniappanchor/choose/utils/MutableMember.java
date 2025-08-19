package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.utils;

import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.core.utils.functional.Optional;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MutableMember<T> {
    public T LIZ;
    public final PublishSubject LIZIZ;
    public final Observable<T> LIZJ;

    public MutableMember() {
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
        final AFLambdaS355S0000000_3 aFLambdaS355S0000000_3 = AFLambdaS355S0000000_3.get$arr$(44);
        Observable<T> observable = (Observable<T>) publishSubjectCreate.filter(new Predicate(aFLambdaS355S0000000_3) { // from class: X.0oKo
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS355S0000000_3, "function");
                this.a = aFLambdaS355S0000000_3;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS463S0100000_30((Function1) AFLambdaS390S0000000_32.get$arr$(28), 30));
        Intrinsics.checkNotNullExpressionValue(observable, "map(...)");
        this.LIZJ = observable;
    }

    public final void LIZ(T t2) {
        this.LIZ = t2;
        this.LIZIZ.onNext(Optional.LIZJ(t2));
    }
}
