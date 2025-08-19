package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IDouplusIndicatorMessage;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdk.rank.model.CurrentRankItem;
import com.bytedance.android.livesdk.rank.model.CurrentRankListResponse;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605230rlW extends WidgetPresenter<InterfaceC1605240rlX> implements WeakHandler.IHandler, OnMessageListener {
    public boolean c;
    public long d;
    public long e;

    public C1605230rlW() {
        QmiHandler.setName2(new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this), "WatchUserPresenter_<init>_mHandler");
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        QmiHandler.setName2(new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this), "WatchUserPresenter_detachView_mHandler");
        this.d = 0L;
        this.e = 0L;
        this.mMessageManager.removeMessageListener(this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1605240rlX iWatchUserListView) {
        Intrinsics.checkNotNullParameter(iWatchUserListView, "iWatchUserListView");
        super.attachView((C1605230rlW) iWatchUserListView);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.USER_SEQ.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.ROOM_RANK.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.ROOM_STATS.getWsMethod(), this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (getViewInterface() != 0 && i == 24) {
            Object obj = msg.obj;
            if (obj instanceof Exception) {
                T viewInterface = getViewInterface();
                Intrinsics.checkNotNull(viewInterface);
                Intrinsics.checkNotNull(msg.obj, "null cannot be cast to non-null type java.lang.Exception");
                ((InterfaceC1605240rlX) viewInterface).Ei();
                return;
            }
            if (!(obj instanceof C1430760nE7)) {
                return;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.network.response.BaseResponse<*, *>");
            T t2 = ((C1430760nE7) obj).data;
            if (!(t2 instanceof CurrentRankListResponse)) {
                return;
            }
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.rank.model.CurrentRankListResponse");
            CurrentRankListResponse currentRankListResponse = (CurrentRankListResponse) t2;
            long j = currentRankListResponse.total;
            IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
            if (iBroadcastService != null) {
                iBroadcastService.updateGameMsgViewUserCount(Long.valueOf(j));
            }
            T viewInterface2 = getViewInterface();
            Intrinsics.checkNotNull(viewInterface2);
            ((InterfaceC1605240rlX) viewInterface2).p9();
            ALogger.i("updateWatchUser totalCount by interface", String.valueOf(j));
            List<CurrentRankItem> list = currentRankListResponse.ranks;
            if (list != null) {
                ALogger.i("updateWatchUser list size by interface", String.valueOf(list.size()));
            }
            List<CurrentRankItem> list2 = currentRankListResponse.seats;
            if (list2 == null) {
                return;
            }
            ALogger.i("updateWatchUser seats size by interface", String.valueOf(list2.size()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) {
        InterfaceC1154804Wx interfaceC1154804WxRoomCacheManager;
        C0BC4 c0bc4;
        Intrinsics.checkNotNullParameter(message, "message");
        if (getViewInterface() == 0) {
            return;
        }
        message.getIntType();
        if (message instanceof IDouplusIndicatorMessage) {
            return;
        }
        int i = 0;
        if ((message instanceof RoomStatsMessage) && (C946830ada.LIZIZ() || this.c)) {
            if (getViewInterface() != 0) {
                RoomStatsMessage roomStatsMessage = (RoomStatsMessage) message;
                if (getViewInterface() != 0 && roomStatsMessage != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleNewCountMessage  RoomStatsMessage : ");
                    sb.append(roomStatsMessage.getDisplayMiddle());
                    ALogger.i("WatchUserPresenter", StringBuilderCache.release(sb));
                    if (roomStatsMessage.getDisplayVersion() > this.e) {
                        this.e = roomStatsMessage.getDisplayVersion();
                        T viewInterface = getViewInterface();
                        Intrinsics.checkNotNull(viewInterface);
                        boolean zIs_hidden = roomStatsMessage.is_hidden();
                        roomStatsMessage.getDisplayValue();
                        ((InterfaceC1605240rlX) viewInterface).Vd((int) roomStatsMessage.getDisplayType(), roomStatsMessage.getDisplayMiddle(), roomStatsMessage.getDisplayLong(), zIs_hidden);
                    } else if (roomStatsMessage.getDisplayVersion() == this.e) {
                        if (roomStatsMessage.getIncremental()) {
                            if (roomStatsMessage.getDisplayValue() >= this.d) {
                                this.d = roomStatsMessage.getDisplayValue();
                                T viewInterface2 = getViewInterface();
                                Intrinsics.checkNotNull(viewInterface2);
                                boolean zIs_hidden2 = roomStatsMessage.is_hidden();
                                roomStatsMessage.getDisplayValue();
                                ((InterfaceC1605240rlX) viewInterface2).Vd((int) roomStatsMessage.getDisplayType(), roomStatsMessage.getDisplayMiddle(), roomStatsMessage.getDisplayLong(), zIs_hidden2);
                            }
                        } else {
                            T viewInterface3 = getViewInterface();
                            Intrinsics.checkNotNull(viewInterface3);
                            boolean zIs_hidden3 = roomStatsMessage.is_hidden();
                            roomStatsMessage.getDisplayValue();
                            ((InterfaceC1605240rlX) viewInterface3).Vd((int) roomStatsMessage.getDisplayType(), roomStatsMessage.getDisplayMiddle(), roomStatsMessage.getDisplayLong(), zIs_hidden3);
                        }
                    }
                    C04YG c04yg = RoomContext.R9;
                    if (C04YG.LIZLLL(c04yg, null, 0L, 3) != null) {
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                        Intrinsics.checkNotNull(roomContextLIZLLL);
                        roomContextLIZLLL.sl1().setValue(roomStatsMessage);
                    }
                    long total = roomStatsMessage.getTotal();
                    DataCenter dataCenter = this.mDataCenter;
                    if (dataCenter != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(total);
                        sb2.append("");
                        dataCenter.lambda$put$1("data_member_count", Integer.valueOf(StringBuilderCache.release(sb2)));
                    }
                    IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                    if (iBroadcastService != null) {
                        iBroadcastService.updateGameMsgViewUserCount(Long.valueOf(total));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!(message instanceof RoomRankMessage)) {
            return;
        }
        if ((!C946830ada.LIZIZ() && !this.c) || getViewInterface() == 0) {
            return;
        }
        RoomRankMessage roomRankMessage = (RoomRankMessage) message;
        if (getViewInterface() == 0 || roomRankMessage == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!CollectionUtils.isEmpty(roomRankMessage.getRanks())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("RoomRankMessage : ");
            List<RoomRankMessage.IRoomRank> ranks = roomRankMessage.getRanks();
            Intrinsics.checkNotNull(ranks);
            sb3.append(ranks.size());
            ALogger.i("WatchUserPresenter", StringBuilderCache.release(sb3));
            List<RoomRankMessage.IRoomRank> ranks2 = roomRankMessage.getRanks();
            Intrinsics.checkNotNull(ranks2);
            for (RoomRankMessage.IRoomRank iRoomRank : ranks2) {
                CurrentRankItem currentRankItem = new CurrentRankItem();
                currentRankItem.setUser((User) ModelXCastToKt.toModel(iRoomRank.getUser()));
                currentRankItem.exactlyScore = iRoomRank.getScoreStr();
                currentRankItem.isHidden = iRoomRank.getProfileHidden();
                i++;
                currentRankItem.setRank(i);
                arrayList.add(currentRankItem);
            }
        }
        C04YG c04yg2 = RoomContext.R9;
        if (C04YG.LIZLLL(c04yg2, null, 0L, 3) != null) {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg2, null, 0L, 3);
            Intrinsics.checkNotNull(roomContextLIZLLL2);
            roomContextLIZLLL2.rl1().setValue(roomRankMessage);
        }
        IMiddlewareRoomService iMiddlewareRoomService = (IMiddlewareRoomService) ServiceManager.getService(IRoomService.class);
        if (iMiddlewareRoomService != null && (interfaceC1154804WxRoomCacheManager = iMiddlewareRoomService.roomCacheManager()) != null && (c0bc4 = (C0BC4) ((LiveRoomCacheManager) interfaceC1154804WxRoomCacheManager).LIZJ.get(0L)) != null) {
            c0bc4.LIZLLL = arrayList;
            c0bc4.LIZJ = null;
        }
        T viewInterface4 = getViewInterface();
        Intrinsics.checkNotNull(viewInterface4);
        ((InterfaceC1605240rlX) viewInterface4).p9();
    }
}
