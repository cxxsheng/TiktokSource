package com.bytedance.android.live.room.navi.userinfo_p;

import X.C1606420rnR;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1162704Zy;
import Y.AConsumerS91S0100000_3;
import android.graphics.Bitmap;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class UserInfoContextExtKt {
    public static final <T> C951570alE<InterfaceC1162704Zy<T>> LIZ(C1627510sLS c1627510sLS) {
        Intrinsics.checkNotNullParameter(c1627510sLS, "<this>");
        return C1606420rnR.LIZIZ(c1627510sLS, AFLambdaS355S0000000_3.get$arr$(55));
    }

    public static final <T> Disposable LIZIZ(InterfaceC1162704Zy<T> interfaceC1162704Zy, Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(interfaceC1162704Zy, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        T value = interfaceC1162704Zy.getValue();
        if (value != null) {
            observer.invoke(value);
        }
        Disposable disposableSubscribe = interfaceC1162704Zy.onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(observer, (Function1<? super Bitmap, Unit>) 56), 61));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
