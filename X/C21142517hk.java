package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21142517hk implements C07VH {
    public long a;
    public final CompositeDisposable b = new CompositeDisposable();
    public final InterfaceC21142417hj c = C21201217rD.LJFF().getEffectApiAddParam();
    public long d;

    @Override // X.C07VH
    public final void onStart() {
        LIZ();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
    }

    public final void LIZ() {
        if (!this.c.getEnable()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis - this.d < this.c.getRefreshInterval()) {
            return;
        }
        this.d = jCurrentTimeMillis;
        Single singleCreate = Single.create(new SingleOnSubscribe<Long>() { // from class: X.17fB
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Long> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                emitter.onSuccess(Long.valueOf(((InterfaceC21128017fP) C1486800ogV.LIZ(InterfaceC21128017fP.class)).LLJILJILJ()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(source)");
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Single singleSubscribeOn = singleCreate.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Disposable disposableSubscribe = singleSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 53), 179), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(31), 180));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.b.add(disposableSubscribe);
    }
}
