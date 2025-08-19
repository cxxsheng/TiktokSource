package com.bytedance.android.live.core.utils.kt;

import X.C1906107Rw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import Y.AConsumerS91S0100000_3;
import android.graphics.Bitmap;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DataContextExtensionKt {
    public static final <T> Disposable LIZ(InterfaceC1162204Zt<T> interfaceC1162204Zt, Function1<? super T, Unit> notify) {
        Intrinsics.checkNotNullParameter(interfaceC1162204Zt, "<this>");
        Intrinsics.checkNotNullParameter(notify, "notify");
        notify.invoke(interfaceC1162204Zt.getValue());
        Disposable disposableSubscribe = interfaceC1162204Zt.onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(notify, (Function1<? super C1906107Rw, Unit>) 82), 36));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static final <T> Disposable LIZIZ(InterfaceC1162704Zy<T> interfaceC1162704Zy, Function1<? super T, Unit> notify) {
        Intrinsics.checkNotNullParameter(interfaceC1162704Zy, "<this>");
        Intrinsics.checkNotNullParameter(notify, "notify");
        notify.invoke(interfaceC1162704Zy.getValue());
        Disposable disposableSubscribe = interfaceC1162704Zy.onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(notify, (Function1<? super Bitmap, Unit>) 33), 36));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
