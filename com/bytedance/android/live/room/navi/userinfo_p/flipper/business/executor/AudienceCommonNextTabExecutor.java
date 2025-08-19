package com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor;

import X.AbstractC1612970ry0;
import Y.AConsumerS119S0100000_32;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AudienceCommonNextTabExecutor extends AbstractC1612970ry0 {
    public final long b = 5000;
    public Disposable c;

    @Override // X.InterfaceC1613910rzW
    public final Disposable execute() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposableSubscribe = Observable.just("").delay(this.b, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 93), 81));
        this.c = disposableSubscribe;
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "apply(...)");
        return disposableSubscribe;
    }
}
