package com.bytedance.android.livesdk.chatroom.detail;

import X.C12M5;
import X.C919980ZwH;
import X.C941030aUE;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher;
import com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi;
import com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.config.LIVE_ENTER_LATENCY_IMPROVE_LEVEL;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class RoomPreloadFetcher extends BaseRoomFetcher {
    public final BaseRoomFetcher.FetchListener LJ;
    public final long LJFF;
    public Disposable LJI;

    @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher
    public final Observable<C941030aUE<Room>> fetchRoom() {
        return Observable.empty();
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher
    public final void start() {
        RoomManagementRetrofitApi roomManagementRetrofitApi;
        Observable<C12M5<Room>> observableSubscribeOn;
        Observable<C12M5<Room>> observableObserveOn;
        if (this.mFetching) {
            return;
        }
        this.mFetching = true;
        LiveClient liveClientLIZ = C919980ZwH.LIZ();
        Disposable disposableSubscribe = null;
        if (liveClientLIZ != null && (roomManagementRetrofitApi = (RoomManagementRetrofitApi) liveClientLIZ.getService(RoomManagementRetrofitApi.class)) != null) {
            long j = this.LJFF;
            int iLJI = LiveSplitEnterRoomUtils.LJI();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("latency_ab_tag", LIVE_ENTER_LATENCY_IMPROVE_LEVEL.INSTANCE.getValue());
            String str = this.LIZLLL;
            if (str != null) {
                linkedHashMap.put("live_distribution_scene", str);
            }
            Observable<C12M5<Room>> observableSplitEnterRoom = roomManagementRetrofitApi.splitEnterRoom(j, iLJI, linkedHashMap);
            if (observableSplitEnterRoom != null && (observableSubscribeOn = observableSplitEnterRoom.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 142), 44), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 143), 44));
            }
        }
        this.LJI = disposableSubscribe;
    }

    public RoomPreloadFetcher(BaseRoomFetcher.FetchListener fetchListener, long j) {
        super(fetchListener);
        this.LJ = fetchListener;
        this.LJFF = j;
    }
}
