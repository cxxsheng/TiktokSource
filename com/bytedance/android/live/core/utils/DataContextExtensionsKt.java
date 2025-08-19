package com.bytedance.android.live.core.utils;

import X.AbstractC1443570nYm;
import X.C0PBC;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DataContextExtensionsKt {
    public static final <T> Observable<T> getOnValuePresent(InterfaceC1162704Zy<T> interfaceC1162704Zy) {
        Intrinsics.checkNotNullParameter(interfaceC1162704Zy, "<this>");
        Observable<AbstractC1443570nYm<T>> observableOnValueChanged = interfaceC1162704Zy.onValueChanged();
        final AFLambdaS388S0000000_30 aFLambdaS388S0000000_30 = AFLambdaS388S0000000_30.get$arr$(177);
        Observable<T> observable = (Observable<T>) observableOnValueChanged.filter(new Predicate(aFLambdaS388S0000000_30) { // from class: X.0s49
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS388S0000000_30, "function");
                this.a = aFLambdaS388S0000000_30;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(21), 2));
        Intrinsics.checkNotNullExpressionValue(observable, "map(...)");
        return observable;
    }

    public static final <T> void LIZIZ(Observable<T> observable, InterfaceC1616790s4A<T> member) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(member, "member");
        observable.subscribe(member.LIZIZ());
    }

    public static final void LIZ(PropertyOwner propertyOwner, InterfaceC1162204Zt member) {
        Intrinsics.checkNotNullParameter(propertyOwner, "<this>");
        Intrinsics.checkNotNullParameter(member, "member");
        C0PBC.LIZJ(propertyOwner).takeUntil(member.onValueChanged().ignoreElements().toObservable()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS886S0100000_2(member, (InterfaceC1162304Zu<Object>) 32), 11));
    }
}
