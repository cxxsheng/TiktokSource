package com.bytedance.android.live.broadcast.minigame;

import X.C04YF;
import X.C1430760nE7;
import X.C1637570sbg;
import X.C259880A0h;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC940100aSj;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS74S0101000_30;
import Y.AFunctionS463S0100000_30;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.BroadcastMiniGameApi;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.CountDisplayUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.UserRankExtra;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdk.rank.model.CurrentRankItem;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.minigame.AudienceCountListener;
import com.bytedance.android.livesdkapi.minigame.AudienceListCallback;
import com.bytedance.android.livesdkapi.minigame.CurrentRankListResponse;
import com.bytedance.android.livesdkapi.minigame.FollowCallback;
import com.bytedance.android.livesdkapi.minigame.IAudienceModule;
import com.bytedance.android.livesdkapi.minigame.LikeCountListener;
import com.bytedance.android.livesdkapi.minigame.RoomDataCallback;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceModule implements IAudienceModule, WeakHandler.IHandler, OnMessageListener {
    public final BroadcastMiniGameInternalService a;
    public final IMessageManager b;
    public final CompositeDisposable c;
    public final int d;
    public final long e;
    public final String f;
    public final WeakHandler g;
    public AudienceListCallback h;
    public AudienceCountListener i;
    public LikeCountListener j;

    public final void LIZ() {
        AudienceListCallback audienceListCallback = this.h;
        if (audienceListCallback != null) {
            audienceListCallback.onResult(new CurrentRankListResponse(null, null, 0L, null, null));
        }
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IAudienceModule
    public final void setAudienceCountListener(AudienceCountListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IAudienceModule
    public final void setLikeCountListener(LikeCountListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j = listener;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        BaseLiveMessage baseLiveMessage;
        if (iMessage instanceof RoomStatsMessage) {
            long total = ((RoomStatsMessage) iMessage).getTotal();
            AudienceCountListener audienceCountListener = this.i;
            if (audienceCountListener != null) {
                String douyinChineseDisplayCount = CountDisplayUtil.getDouyinChineseDisplayCount(total);
                Intrinsics.checkNotNullExpressionValue(douyinChineseDisplayCount, "getDouyinChineseDisplayCount(...)");
                audienceCountListener.onUpdated(douyinChineseDisplayCount, total);
            }
        }
        if ((iMessage instanceof BaseLiveMessage) && (baseLiveMessage = (BaseLiveMessage) iMessage) != null && baseLiveMessage.getMessageType() == MessageType.LIKE_MESSAGE) {
            long j = ((C259880A0h) baseLiveMessage).d;
            LikeCountListener likeCountListener = this.j;
            if (likeCountListener != null) {
                String douyinChineseDisplayCount2 = CountDisplayUtil.getDouyinChineseDisplayCount(j);
                Intrinsics.checkNotNullExpressionValue(douyinChineseDisplayCount2, "getDouyinChineseDisplayCount(...)");
                likeCountListener.onUpdated(douyinChineseDisplayCount2, j);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IAudienceModule
    public final void fetchRoomData(RoomDataCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        MiniGameStartLiveViewModel miniGameStartLiveViewModelLIZIZ = this.a.LIZIZ();
        miniGameStartLiveViewModelLIZIZ.getClass();
        Disposable disposableSubscribe = ((BroadcastMiniGameApi) LiveBroadcastBaseClient.LIZ(BroadcastMiniGameApi.class)).getRoomStatus(miniGameStartLiveViewModelLIZIZ.getRoom().getValue().getOwnerUserIdString(), miniGameStartLiveViewModelLIZIZ.getRoom().getValue().getRoomId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(cb, 162), 99), new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(20), 99));
        if (disposableSubscribe != null) {
            miniGameStartLiveViewModelLIZIZ.Zk1(disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IAudienceModule
    public final void fetchAudienceList(AudienceListCallback cb) {
        String strValueOf;
        String secUid;
        InterfaceC1162204Zt<Room> room;
        User owner;
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.h = cb;
        InterfaceC940100aSj interfaceC940100aSjRoomInteractService = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IRoomService.class)).roomInteractService();
        WeakHandler weakHandler = this.g;
        long j = this.e;
        String str = this.f;
        int i = this.d;
        interfaceC940100aSjRoomInteractService.getClass();
        String str2 = null;
        if (LiveFlavorUtils.isDouyin) {
            Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
            if (currentRoom != null && currentRoom.getOwner() != null) {
                User owner2 = currentRoom.getOwner();
                Intrinsics.checkNotNull(owner2);
                secUid = owner2.getSecUid();
                Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
            } else {
                secUid = "";
            }
            MiddlewareRoomContext.y8.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
            if (middlewareRoomContextLIZ != null && (room = middlewareRoomContextLIZ.getRoom()) != null) {
                Room value = room.getValue();
                if (currentRoom != null && (owner = value.getOwner()) != null && !TextUtils.isEmpty(owner.getSecUid()) && !TextUtils.equals(owner.getSecUid(), secUid)) {
                    secUid = owner.getSecUid();
                    Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
                }
            }
            strValueOf = null;
            str2 = secUid;
        } else {
            strValueOf = String.valueOf(str);
        }
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user();
        GenerateApiMap generateApiMap = new GenerateApiMap();
        generateApiMap.putIfNotNull("sec_anchor_id", str2);
        generateApiMap.putIfNotNull("anchor_id", strValueOf);
        generateApiMap.putIfNotNull("room_id", String.valueOf(j));
        generateApiMap.putIfNotNull("rank_type", String.valueOf(i));
        generateApiMap.putIfNotNull("sec_user_id", iMiddlewareUserCenterUser.getCurrentUser().getSecUid());
        Observable<C1430760nE7<com.bytedance.android.livesdk.rank.model.CurrentRankListResponse, UserRankExtra>> audienceRankContent = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).getAudienceRankContent(generateApiMap.getMap());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        audienceRankContent.compose(new C945080aal()).subscribe(new AConsumerS74S0101000_30(weakHandler, i, 1), new AConsumerS74S0101000_30(weakHandler, i, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        List<CurrentRankItem> list;
        CompositeDisposable compositeDisposable;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what != 24) {
            return;
        }
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            ALogger.i("mini_game_live_audience", "msg error");
            LIZ();
            return;
        }
        if (obj instanceof C1430760nE7) {
            ALogger.i("mini_game_live_audience", obj.toString());
            Object obj2 = msg.obj;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.android.live.network.response.BaseResponse<com.bytedance.android.livesdk.rank.model.CurrentRankListResponse, com.bytedance.android.livesdk.chatroom.model.UserRankExtra>");
            C1430760nE7 c1430760nE7 = (C1430760nE7) obj2;
            com.bytedance.android.livesdk.rank.model.CurrentRankListResponse currentRankListResponse = null;
            if (c1430760nE7 != null && c1430760nE7.data != 0) {
                if (c1430760nE7 != null) {
                    currentRankListResponse = (com.bytedance.android.livesdk.rank.model.CurrentRankListResponse) c1430760nE7.data;
                }
                Intrinsics.checkNotNull(currentRankListResponse, "null cannot be cast to non-null type com.bytedance.android.livesdk.rank.model.CurrentRankListResponse");
                List<CurrentRankItem> list2 = currentRankListResponse.ranks;
                if ((list2 == null || list2.isEmpty()) && ((list = currentRankListResponse.seats) == null || list.isEmpty())) {
                    LIZ();
                    return;
                }
                CurrentRankListResponse currentRankListResponse2 = new CurrentRankListResponse(null, null, 0L, null, null);
                currentRankListResponse2.setCurrency(currentRankListResponse.currency);
                currentRankListResponse2.setMusicWave(currentRankListResponse.musicWave);
                currentRankListResponse2.setTotal(currentRankListResponse.total);
                currentRankListResponse2.setRulesUrl(currentRankListResponse.rulesUrl);
                Observable observableFromIterable = Observable.fromIterable(currentRankListResponse.ranks);
                final AFLambdaS357S0000000_5 aFLambdaS357S0000000_5 = AFLambdaS357S0000000_5.get$arr$(4);
                Disposable disposableSubscribe = observableFromIterable.filter(new Predicate(aFLambdaS357S0000000_5) { // from class: X.0o1z
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS357S0000000_5, "function");
                        this.a = aFLambdaS357S0000000_5;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj3) {
                        return ((Boolean) this.a.invoke(obj3)).booleanValue();
                    }
                }).map(new AFunctionS463S0100000_30((Function1) new ALambdaS935S0100000_51(this, 6), 6)).toList().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(currentRankListResponse2, this, 17), 97), new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(19), 97));
                if (disposableSubscribe == null || (compositeDisposable = this.c) == null) {
                    return;
                }
                compositeDisposable.add(disposableSubscribe);
                return;
            }
            LIZ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IAudienceModule
    public final void follow(String targetUid, FollowCallback cb) {
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        Intrinsics.checkNotNullParameter(cb, "cb");
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        FollowParams.Builder builder = new FollowParams.Builder();
        builder.setUserId(targetUid);
        Disposable disposableSubscribe = interfaceC1485280oe3User.follow(builder.build()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(cb, targetUid, 1), 97), new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(cb, targetUid, 2), 97));
        CompositeDisposable compositeDisposable = this.c;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    public AudienceModule(BroadcastMiniGameInternalService service, Room room, IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.a = service;
        this.b = messageManager;
        this.c = (CompositeDisposable) service.d.getValue();
        this.d = 30;
        this.e = room.getId();
        String ownerUserIdString = room.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        this.f = ownerUserIdString;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "AudienceModule_<init>_mHandler");
        this.g = weakHandler;
        messageManager.addMessageListener("WebcastRoomStatsMessage", this);
        messageManager.addMessageListener(MessageType.LIKE_MESSAGE.getIntType(), this);
    }
}
