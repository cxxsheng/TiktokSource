package com.bytedance.android.livesdk.interactivity.api.chatchannel.utils;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.core.arch.mvvm.Property;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MiddlewareChatChannelUtilsKt {
    public static final <T> Disposable LIZ(Property<T> property, Function1<? super T, Unit> notify) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Intrinsics.checkNotNullParameter(notify, "notify");
        notify.invoke(property.getValue());
        Disposable disposableSubscribe = property.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS890S0100000_6(notify, (Function1<? super RoomCreateInfo, Unit>) 567), 258));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
