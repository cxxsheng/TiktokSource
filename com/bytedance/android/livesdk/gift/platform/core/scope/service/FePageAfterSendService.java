package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C1646420spx;
import X.InterfaceC1649080suF;
import Y.AConsumerS119S0100000_32;
import android.text.TextUtils;
import com.bytedance.android.livesdk.gift.configmodel.GiftAfterSendConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS157S1100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class FePageAfterSendService implements C07VH {
    public String a;
    public long b;
    public Disposable c;
    public Disposable d;
    public InterfaceC1649080suF e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LIZIZ();
        LIZ();
    }

    public final void LIZ() {
        this.b = 0L;
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
        this.a = null;
        InterfaceC1649080suF interfaceC1649080suF = this.e;
        if (interfaceC1649080suF != null) {
            interfaceC1649080suF.onEnd();
        }
    }

    public final void LIZIZ() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
        InterfaceC1649080suF interfaceC1649080suF = this.e;
        if (interfaceC1649080suF != null) {
            interfaceC1649080suF.onEnd();
        }
    }

    public final void LIZJ() {
        if (this.b <= 0) {
            return;
        }
        this.b = 0L;
        this.d = Observable.timer(C1646420spx.LIZLLL().LIZ().LIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 421), 228));
    }

    public final void LIZLLL(String str) {
        if (C1646420spx.LIZLLL().LIZ().LIZJ() == GiftAfterSendConfig.FePageConfigType.DURATION_TYPE.getType() && C1646420spx.LIZLLL().LIZ().LIZIZ() > 0 && !TextUtils.isEmpty(str)) {
            LIZIZ();
            InterfaceC1649080suF interfaceC1649080suF = this.e;
            if (interfaceC1649080suF != null) {
                interfaceC1649080suF.onStart();
            }
            this.c = Observable.timer(C1646420spx.LIZLLL().LIZ().LIZIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS157S1100000_32(str, this, 6), 228));
        }
    }
}
