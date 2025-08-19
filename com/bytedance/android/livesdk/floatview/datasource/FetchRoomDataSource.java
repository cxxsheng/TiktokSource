package com.bytedance.android.livesdk.floatview.datasource;

import X.C1634230sWI;
import X.C651402Zh;
import X.C941030aUE;
import X.InterfaceC1152704Wc;
import X.InterfaceC918970Zue;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FetchRoomDataSource implements InterfaceC1152704Wc {
    public static final C651402Zh<Long, Room> LIZLLL = new C651402Zh<>();
    public final long LIZ;
    public Room LIZIZ;
    public Disposable LIZJ;

    @Override // X.InterfaceC1152704Wc
    public final Room LIZJ() {
        return this.LIZIZ;
    }

    public FetchRoomDataSource(long j) {
        this.LIZ = j;
    }

    @Override // X.InterfaceC1152704Wc
    public final void LIZ(LifecycleOwner lifecycleOwner, Function1<? super Room, Unit> action) {
        Disposable disposableLIZJ;
        RoomRetrofitApi roomRetrofitApi;
        Observable<C941030aUE<Room>> roomInfoByScene;
        Observable<C941030aUE<Room>> observableObserveOn;
        Observable<C941030aUE<Room>> observableSubscribeOn;
        Observable<R> map;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.LIZIZ == null) {
            this.LIZIZ = LIZLLL.get(Long.valueOf(this.LIZ));
        }
        Room room = this.LIZIZ;
        if (room != null) {
            action.invoke(room);
            return;
        }
        if (lifecycleOwner == null) {
            return;
        }
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        LiveClient liveClient = LiveClient.get();
        if (liveClient != null && (roomRetrofitApi = (RoomRetrofitApi) liveClient.getService(RoomRetrofitApi.class)) != null && (roomInfoByScene = roomRetrofitApi.getRoomInfoByScene(this.LIZ, "product_detail_preview")) != null && (observableObserveOn = roomInfoByScene.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null && (map = observableSubscribeOn.map(new AFunctionS455S0100000_22(AFLambdaS354S0000000_2.get$arr$(57), 4))) != 0 && (interfaceC918970Zue = (InterfaceC918970Zue) map.as(C1634230sWI.LJFF(lifecycleOwner))) != null) {
            disposableLIZJ = interfaceC918970Zue.LIZJ(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, (FetchRoomDataSource) action, (Function1<? super Room, Unit>) 49), 98), new AConsumerS109S0100000_22((Function1) AFLambdaS355S0000000_3.get$arr$(466), 98));
        } else {
            disposableLIZJ = null;
        }
        this.LIZJ = disposableLIZJ;
    }
}
