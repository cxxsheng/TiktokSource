package com.bytedance.android.livesdk.livecommerce;

import X.C0OGU;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS765S0100000_14;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECommerceSDK {
    public static final ECommerceSDK INSTANCE = new ECommerceSDK();

    @JvmStatic
    public static final void init(Function1<? super Boolean, Unit> function1) {
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS765S0100000_14(function1, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(31), 15), new AConsumerS101S0100000_14((Function1) new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 50), 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C0OGU.LIZIZ(disposableSubscribe);
    }
}
