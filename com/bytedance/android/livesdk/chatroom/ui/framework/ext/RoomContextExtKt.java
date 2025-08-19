package com.bytedance.android.livesdk.chatroom.ui.framework.ext;

import Y.AConsumerS90S0100000_2;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RoomContextExtKt {
    public static final Disposable LIZ(RoomContext roomContext, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(roomContext, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (roomContext.getInteractionDataPrepared().getValue() != null) {
            callback.invoke();
            return null;
        }
        return roomContext.getInteractionDataPrepared().onValueChanged().subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(callback, (Function0<Unit>) 91), 55));
    }
}
