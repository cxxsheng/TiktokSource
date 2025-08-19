package com.bytedance.android.gamecp.business.enterroom;

import X.C11UE;
import X.InterfaceC19599411fR;
import Y.AConsumerS126S0100000_39;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS923S0100000_39;

/* loaded from: classes35.dex */
public final class AnchorFloatBallTask implements InterfaceC19599411fR {
    public Disposable LIZ;
    public Disposable LIZIZ;

    @Override // X.InterfaceC19599411fR
    public final void LIZ() {
    }

    @Override // X.InterfaceC19599411fR
    public final void cancel() {
        Disposable disposable = this.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LIZIZ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void LIZIZ() {
        C11UE value = new SettingKey<C11UE>() { // from class: X.11UD
            {
                new C11UE();
                new C11UE();
            }
        }.getValue();
        this.LIZ = Observable.interval(value.LIZ(), value.LIZIZ(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 49), 24), new AConsumerS126S0100000_39((Function1) AFLambdaS395S0000000_37.get$arr$(13), 24));
    }
}
