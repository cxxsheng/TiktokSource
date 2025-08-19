package com.bytedance.android.live.effect.sticker.viewmodel;

import X.InterfaceC1162204Zt;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class StickerBaseViewModelKt {
    public static final <T> Disposable LIZ(InterfaceC1162204Zt<T> interfaceC1162204Zt, Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(interfaceC1162204Zt, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        observer.invoke(interfaceC1162204Zt.getValue());
        Disposable disposableSubscribe = interfaceC1162204Zt.onValueChanged().subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(observer, (Function1<? super RoomCreateInfo, Unit>) 62), 25));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
