package com.bytedance.android.live.room.api.messagewindow.state;

import X.AbstractC1443570nYm;
import X.C1579790r6U;
import X.C1616740s45;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class MsgWindowState<T> {
    public final PropertyOwner<AbstractC1443570nYm<T>> LIZ;
    public final Observable<T> LIZIZ;

    public MsgWindowState() {
        this(null);
    }

    public final Observable<T> LIZ() {
        PropertyOwner<AbstractC1443570nYm<T>> propertyOwner = this.LIZ;
        Observable<T> observable = (Observable<T>) propertyOwner.startWith((PropertyOwner<AbstractC1443570nYm<T>>) propertyOwner.c).filter(new C1616740s45(AFLambdaS358S0000000_6.get$arr$(185))).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(52), 9));
        Intrinsics.checkNotNullExpressionValue(observable, "map(...)");
        return observable;
    }

    public MsgWindowState(T t2) {
        PropertyOwner<AbstractC1443570nYm<T>> propertyOwner = new PropertyOwner<>(C1579790r6U.LIZ(t2));
        this.LIZ = propertyOwner;
        Observable<T> observable = (Observable<T>) propertyOwner.filter(new C1616740s45(AFLambdaS358S0000000_6.get$arr$(184))).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(51), 9));
        Intrinsics.checkNotNullExpressionValue(observable, "map(...)");
        this.LIZIZ = observable;
        Intrinsics.checkNotNullExpressionValue(propertyOwner.map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(50), 9)), "map(...)");
    }
}
