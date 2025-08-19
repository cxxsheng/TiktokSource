package com.bytedance.android.livesdk.gift.platform.core.utils;

import X.C1640800sgt;
import Y.AConsumerS119S0100000_32;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS500S0200000_27;

/* loaded from: classes27.dex */
public final class GiftMemoryHelper {
    public Disposable LIZ;
    public Map<String, String> LIZIZ;
    public final boolean LIZJ = ((Boolean) C1640800sgt.LJJIJIL.getValue(null, C1640800sgt.LIZ[34])).booleanValue();

    public final void LIZ() {
        Disposable disposable = this.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = null;
    }

    public final void LIZIZ(Function0<Unit> function0) {
        if (!this.LIZJ) {
            return;
        }
        this.LIZIZ = null;
        Disposable disposable = this.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZ = Observable.timer(1000L, TimeUnit.MILLISECONDS).observeOn(Schedulers.computation()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS500S0200000_27(this, (GiftMemoryHelper) function0, (Function0<Unit>) 2), 238));
    }
}
