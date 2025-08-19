package com.bytedance.android.live.broadcast.utils;

import X.C1451280nlD;
import X.C1631590sS2;
import X.InterfaceC1450980nkj;
import Y.AConsumerS91S0100000_3;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class PauseCountdownHelper implements InterfaceC1450980nkj {
    public final int LIZ = C1451280nlD.LIZ.getValue().LIZ;
    public Disposable LIZIZ;
    public final DataCenter LIZJ;

    @Override // X.InterfaceC1450980nkj
    public final void onDestroy() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = null;
    }

    @Override // X.InterfaceC1450980nkj
    public final void LIZ() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 21), 16));
    }

    public PauseCountdownHelper(DataCenter dataCenter) {
        this.LIZJ = dataCenter;
    }
}
