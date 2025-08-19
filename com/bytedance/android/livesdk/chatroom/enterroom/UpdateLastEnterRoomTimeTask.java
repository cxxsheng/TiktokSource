package com.bytedance.android.livesdk.chatroom.enterroom;

import Y.AConsumerS90S0100000_2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;

/* loaded from: classes23.dex */
public final class UpdateLastEnterRoomTimeTask implements IUpdateLastEnterRoomTimeTask {
    public Disposable LIZ;

    @Override // com.bytedance.android.livesdk.chatroom.enterroom.IUpdateLastEnterRoomTimeTask
    public final Disposable getDisposable() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdk.chatroom.enterroom.IUpdateLastEnterRoomTimeTask
    public final void countDown() {
        this.LIZ = Observable.timer(30L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(41), 28), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(42), 28));
    }

    @Override // com.bytedance.android.livesdk.chatroom.enterroom.IUpdateLastEnterRoomTimeTask
    public final void setDisposable(Disposable disposable) {
        this.LIZ = disposable;
    }
}
