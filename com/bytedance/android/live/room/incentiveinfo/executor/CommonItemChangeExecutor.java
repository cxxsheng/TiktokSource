package com.bytedance.android.live.room.incentiveinfo.executor;

import X.AbstractC1605370rlk;
import X.C1605510rly;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CommonItemChangeExecutor extends AbstractC1605370rlk {
    public static final long LJ = LiveInfraSettingKeys.LIVE_FLOW_STIMULATE_CONFIG.getValue().LIZJ;
    public Disposable LIZIZ;
    public Disposable LIZJ;
    public Disposable LIZLLL;

    public final void LJ() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = Observable.just("").delay(LJ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 74), 65));
    }

    public final Disposable LJFF() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LIZLLL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.LIZIZ;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        LJ();
        this.LIZJ = RxBus.LIZJ().LIZIZ(C1605510rly.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 75), 65));
        Disposable disposableLIZ = Disposables.LIZ(new AActionS592S0100000_32(this, 3));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        this.LIZIZ = disposableLIZ;
        return disposableLIZ;
    }
}
