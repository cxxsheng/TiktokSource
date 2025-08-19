package com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor;

import X.AbstractC1612970ry0;
import Y.AConsumerS119S0100000_32;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GlobalNextTabExecutor extends AbstractC1612970ry0 {
    public static final GlobalNextTabExecutor b = new GlobalNextTabExecutor();
    public static Disposable c;

    @Override // X.InterfaceC1613910rzW
    public final Disposable execute() {
        Disposable disposable = c;
        if (disposable != null && (!disposable.isDisposed())) {
            return disposable;
        }
        Disposable disposableSubscribe = Observable.just("").delay(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(53), 84));
        c = disposableSubscribe;
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "apply(...)");
        return disposableSubscribe;
    }
}
