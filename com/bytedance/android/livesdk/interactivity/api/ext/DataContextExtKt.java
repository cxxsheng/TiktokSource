package com.bytedance.android.livesdk.interactivity.api.ext;

import X.InterfaceC1702406ep;
import Y.AConsumerS91S0100000_3;
import android.graphics.Bitmap;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DataContextExtKt {
    public static final <T> Disposable LIZ(InterfaceC1702406ep<T> interfaceC1702406ep, Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(interfaceC1702406ep, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        T value = interfaceC1702406ep.getValue();
        if (interfaceC1702406ep.hasValue() && value != null) {
            action.invoke(value);
            return null;
        }
        return interfaceC1702406ep.LIZIZ().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(action, (Function1<? super Bitmap, Unit>) 131), 507));
    }
}
