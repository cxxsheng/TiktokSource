package com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.presenter;

import X.C04YG;
import X.C0BVG;
import X.C0BVP;
import X.C1713006gX;
import X.C1906107Rw;
import X.InterfaceC1162204Zt;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.BroadcastLiveMultiCameraApi;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.api.CommonMultiCameraApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS8S0101100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ConnectSubDevicePresenter {
    public final LifecycleOwner LIZ;
    public final C0BVG LIZIZ;
    public final DataCenter LIZJ;

    public final void LIZJ(List<C0BVP> list) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (list != null) {
            this.LIZIZ.LIZ.setValue(list);
            return;
        }
        this.LIZIZ.LIZIZ.setValue(Boolean.TRUE);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null) {
            return;
        }
        long roomId = value.getRoomId();
        C1713006gX.LIZLLL().getClass();
        Disposable disposableSubscribe = ((BroadcastLiveMultiCameraApi) LiveClient.get().getService(BroadcastLiveMultiCameraApi.class)).getDeviceViewList(Long.valueOf(roomId), true).timeout(3L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load time out"))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 14), 6), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 15), 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        RxExtKt.lifecycle(disposableSubscribe, this.LIZ);
    }

    public final void LIZIZ(long j, long j2) {
        Object next;
        Integer numLIZLLL;
        List<C0BVP> value = this.LIZIZ.LIZ.getValue();
        int iIntValue = 0;
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Long lLIZ = ((C0BVP) next).LIZ();
                    if (lLIZ != null && lLIZ.longValue() == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0BVP c0bvp = (C0BVP) next;
            if (c0bvp != null && (numLIZLLL = c0bvp.LIZLLL()) != null) {
                iIntValue = numLIZLLL.intValue();
            }
        }
        List<C0BVP> value2 = this.LIZIZ.LIZ.getValue();
        if (value2 != null) {
            for (C0BVP c0bvp2 : value2) {
                Long lLIZ2 = c0bvp2.LIZ();
                if (lLIZ2 != null && lLIZ2.longValue() == j) {
                    c0bvp2.LJFF(1);
                }
            }
        }
        this.LIZIZ.LIZ.setValue(value2);
        C1713006gX.LIZLLL().getClass();
        Disposable disposableSubscribe = ((BroadcastLiveMultiCameraApi) LiveClient.get().getService(BroadcastLiveMultiCameraApi.class)).handShake(Long.valueOf(j), Long.valueOf(j2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(16), 6), new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(this, j, iIntValue, 0), 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        RxExtKt.lifecycle(disposableSubscribe, this.LIZ);
    }

    public ConnectSubDevicePresenter(LifecycleOwner lifecycleOwner, C0BVG viewModel, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = viewModel;
        this.LIZJ = dataCenter;
    }

    public final void LIZ(String str, Long l, Function1<? super Boolean, Unit> callBack) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            C1713006gX.LIZLLL().getClass();
            Disposable disposableSubscribe = ((CommonMultiCameraApi) LiveClient.get().getService(CommonMultiCameraApi.class)).deleteView(Long.valueOf(roomId), str, 3, l).timeout(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, (ConnectSubDevicePresenter) callBack, (Function1<? super Boolean, Unit>) 1), 6), new AConsumerS94S0100000_6((Function1) new ALambdaS887S0100000_3(callBack, (Function1<? super C1906107Rw, Unit>) 2), 6));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            RxExtKt.lifecycle(disposableSubscribe, this.LIZ);
        }
    }
}
