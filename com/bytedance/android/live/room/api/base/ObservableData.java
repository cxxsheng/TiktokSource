package com.bytedance.android.live.room.api.base;

import X.AbstractC1443570nYm;
import X.C1579790r6U;
import X.C1616720s43;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ObservableData<T> {
    public final PropertyOwner<AbstractC1443570nYm<T>> LIZ;
    public final Observable<T> LIZIZ;

    public ObservableData() {
        this(null);
    }

    public final T LIZ() {
        return (T) C1579790r6U.LIZIZ(this.LIZ.c);
    }

    public final Observable<T> LIZIZ() {
        PropertyOwner<AbstractC1443570nYm<T>> propertyOwner = this.LIZ;
        Observable<T> observable = (Observable<T>) propertyOwner.startWith((PropertyOwner<AbstractC1443570nYm<T>>) propertyOwner.c).filter(new C1616720s43(AFLambdaS358S0000000_6.get$arr$(183))).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(43), 8));
        Intrinsics.checkNotNullExpressionValue(observable, "map(...)");
        return observable;
    }

    public ObservableData(T t2) {
        PropertyOwner<AbstractC1443570nYm<T>> propertyOwner = new PropertyOwner<>(C1579790r6U.LIZ(t2));
        this.LIZ = propertyOwner;
        Observable<T> observable = (Observable<T>) propertyOwner.filter(new C1616720s43(AFLambdaS358S0000000_6.get$arr$(182))).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(42), 8));
        Intrinsics.checkNotNullExpressionValue(observable, "map(...)");
        this.LIZIZ = observable;
        Intrinsics.checkNotNullExpressionValue(propertyOwner.map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(41), 8)), "map(...)");
    }
}
