package com.bytedance.android.livesdk.chatroom.room;

import X.C04NF;
import X.C04T5;
import X.C1713006gX;
import X.C283020AwL;
import X.C941030aUE;
import X.InterfaceC907930Zcq;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS33S0200100_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SchemaStreamRequestManager {
    public static final Lazy<SchemaStreamRequestManager> LJIIJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS320S0000000_22.get$arr$(457));
    public Disposable LIZ;
    public long LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public long LJFF;
    public InterfaceC907930Zcq LJI;
    public State LJ = State.InActive;
    public long LJII = -1;
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(NitaOptAB.OPEN_ALL));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(128));

    public enum State {
        InActive,
        Fetching,
        Done
    }

    public final void LIZLLL() {
        this.LJ = State.InActive;
        Disposable disposable = this.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LIZIZ = 0L;
        this.LJFF = 0L;
        this.LJII = -1L;
        this.LJI = null;
    }

    public static void LIZ(String str) {
        ALogger.i("SchemaStreamRequestManager", str);
    }

    public final void LIZJ(long j, Bundle bundle, Room room) {
        int i;
        RoomRetrofitApi roomRetrofitApi;
        Observable<C941030aUE<Room>> roomInfoByScene;
        Observable<C941030aUE<Room>> observableSubscribeOn;
        Observable<C941030aUE<Room>> observableObserveOn;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LIZLLL();
        if (((Boolean) this.LJIIIIZZ.getValue()).booleanValue() && j > 0 && (i = bundle.getInt("live.intent.extra.ITEM_TYPE", 1)) != 25) {
            switch (i) {
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    this.LIZIZ = j;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start fetch, roomId = ");
                    sb.append(j);
                    LIZ(StringBuilderCache.release(sb));
                    this.LJFF = System.currentTimeMillis();
                    Disposable disposableSubscribe = null;
                    if (((Boolean) this.LJIIIZ.getValue()).booleanValue() && room != null && room.getCompoundStreamData() != null) {
                        LIZIZ(this, j, bundle, room);
                        break;
                    } else {
                        this.LJ = State.Fetching;
                        C1713006gX.LIZLLL().getClass();
                        LiveClient liveClient = LiveClient.get();
                        if (liveClient != null && (roomRetrofitApi = (RoomRetrofitApi) liveClient.getService(RoomRetrofitApi.class)) != null && (roomInfoByScene = roomRetrofitApi.getRoomInfoByScene(j, "vs_schema_preview")) != null && (observableSubscribeOn = roomInfoByScene.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS33S0200100_22(this, j, bundle, 1), 61), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 161), 61));
                        }
                        this.LIZ = disposableSubscribe;
                        break;
                    }
                    break;
            }
        }
    }

    public static void LIZIZ(SchemaStreamRequestManager schemaStreamRequestManager, long j, Bundle bundle, Room room) {
        C04NF livePlayerOptimizer;
        ILivePlayerClient iLivePlayerClientPlayer;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> startPullStream;
        schemaStreamRequestManager.getClass();
        String compoundStreamData = room.getCompoundStreamData();
        String strLIZ = C283020AwL.LIZ(room);
        if (compoundStreamData == null) {
            schemaStreamRequestManager.LIZLLL();
            return;
        }
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.INSTANCE.curRoomPlayer();
        if (iLivePlatformPlayerCurRoomPlayer != null && iLivePlatformPlayerCurRoomPlayer.roomId() == j && (iLivePlayerClientPlayer = iLivePlatformPlayerCurRoomPlayer.player()) != null && (eventHub = iLivePlayerClientPlayer.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null && Intrinsics.areEqual(startPullStream.getValue(), Boolean.TRUE)) {
            LIZ("skip already pull");
            return;
        }
        IPullStreamService iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
        if (iPullStreamService != null && (livePlayerOptimizer = iPullStreamService.getLivePlayerOptimizer()) != null) {
            long roomId = room.getRoomId();
            StreamUrl streamUrl = room.getStreamUrl();
            if (streamUrl != null) {
                RoomBundleUtilsKt.putPullOriginStreamUrl(bundle, streamUrl);
            }
            bundle.putString("live.intent.extra.PULL_SDK_PARAMS", room.getSdkParams());
            RoomBundleUtilsKt.putPullStreamData(bundle, compoundStreamData);
            bundle.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", strLIZ);
            ((C04T5) livePlayerOptimizer).LIZJ(roomId, bundle);
        }
        if (bundle.getBoolean("live.intent.extra.EXTRA_LIVE_PRE_PULL_STREAM", false)) {
            schemaStreamRequestManager.LIZJ = compoundStreamData;
            schemaStreamRequestManager.LIZLLL = strLIZ;
            schemaStreamRequestManager.LJ = State.Done;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trigger pre pull cost = ");
            sb.append(System.currentTimeMillis() - schemaStreamRequestManager.LJFF);
            LIZ(StringBuilderCache.release(sb));
            InterfaceC907930Zcq interfaceC907930Zcq = schemaStreamRequestManager.LJI;
            if (interfaceC907930Zcq != null) {
                interfaceC907930Zcq.onSuccess(compoundStreamData, strLIZ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("call success done = ");
            sb2.append(System.currentTimeMillis() - schemaStreamRequestManager.LJFF);
            LIZ(StringBuilderCache.release(sb2));
            return;
        }
        schemaStreamRequestManager.LIZLLL();
    }
}
