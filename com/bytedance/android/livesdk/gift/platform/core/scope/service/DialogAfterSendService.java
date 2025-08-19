package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C1646420spx;
import X.InterfaceC1649080suF;
import Y.AConsumerS119S0100000_32;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class DialogAfterSendService implements C07VH {
    public Disposable a;
    public long b;
    public InterfaceC1649080suF c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LIZ();
    }

    public final void LIZ() {
        this.b = 0L;
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
        InterfaceC1649080suF interfaceC1649080suF = this.c;
        if (interfaceC1649080suF != null) {
            interfaceC1649080suF.onEnd();
        }
    }

    public final void LIZIZ() {
        if (this.b <= 0) {
            return;
        }
        if ((System.currentTimeMillis() - this.b) + C1646420spx.LIZLLL().LIZIZ().LIZ() > C1646420spx.LIZLLL().LIZIZ().LIZJ()) {
            LIZ();
        } else {
            this.b = 0L;
            this.a = Observable.timer(C1646420spx.LIZLLL().LIZIZ().LIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 420), 227));
        }
    }
}
