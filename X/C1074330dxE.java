package X;

import Y.AConsumerS111S0100000_24;
import Y.AOSubscribeS772S0100000_24;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074330dxE {
    public static void LIZ(Context context, C1074310dxC params, Function1 onSuccess, Function1 onFailure) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Observable observableCreate = Observable.create(new AOSubscribeS772S0100000_24(params, 6));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Intrinsics.checkNotNullExpressionValue(RxExtKt.LIZ(observableCreate).subscribe(new AConsumerS111S0100000_24(new ALambdaS497S0200000_24(params, (C1074310dxC) onSuccess, (Function1<? super C1074320dxD, Unit>) 137), 58), new AConsumerS111S0100000_24(new ALambdaS247S0300000_24(onFailure, (Function1<? super Throwable, Unit>) params, (C1074310dxC) context, (Context) 53), 58)), "subscribe(...)");
    }
}
