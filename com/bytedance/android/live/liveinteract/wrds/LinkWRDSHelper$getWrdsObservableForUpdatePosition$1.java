package com.bytedance.android.live.liveinteract.wrds;

import X.C0PZH;
import X.C12M5;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkerUpdatePositionResult;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkWRDSHelper$getWrdsObservableForUpdatePosition$1<T> implements SingleOnSubscribe {
    public final /* synthetic */ C0PZH LIZ;
    public final /* synthetic */ C12M5<ILinkerUpdatePositionResult> LIZIZ;

    public LinkWRDSHelper$getWrdsObservableForUpdatePosition$1(C12M5 c12m5, C0PZH c0pzh) {
        this.LIZ = c0pzh;
        this.LIZIZ = c12m5;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<C12M5<ILinkerUpdatePositionResult>> singleEmitter) {
        Intrinsics.checkNotNullParameter(singleEmitter, "singleEmitter");
        if (LinkWRDSHelper.LIZ() && this.LIZ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LIZ.al1().LIZLLL(this.LIZIZ.LIZJ.getVersion(), LinkWRDSHelper.LIZJ()).take(1L).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, (long) this.LIZIZ, (C12M5<IJoinChannelResultBridge>) singleEmitter, (SingleEmitter<C12M5<IJoinChannelResultBridge>>) 31), 217), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, (long) this.LIZIZ, (C12M5<IJoinChannelResultBridge>) singleEmitter, (SingleEmitter<C12M5<IJoinChannelResultBridge>>) 32), 217));
        } else {
            singleEmitter.onSuccess(this.LIZIZ);
        }
    }
}
