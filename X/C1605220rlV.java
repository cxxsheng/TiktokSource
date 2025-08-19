package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IDouplusIndicatorMessage;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.link.ILinkServiceExternal;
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

/* renamed from: X.0rlV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605220rlV extends WidgetPresenter<InterfaceC1605250rlY> implements WeakHandler.IHandler, OnMessageListener {
    public long c;
    public long d;

    public C1605220rlV() {
        QmiHandler.setName2(new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this), "VSWatchUserPresenter_<init>_mHandler");
        this.c = 0L;
        this.d = 0L;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        QmiHandler.setName2(new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this), "VSWatchUserPresenter_detachView_mHandler");
        this.c = 0L;
        this.d = 0L;
        this.mMessageManager.removeMessageListener(this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1605250rlY interfaceC1605250rlY) {
        super.attachView((C1605220rlV) interfaceC1605250rlY);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.USER_SEQ.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.ROOM_RANK.getWsMethod(), this);
            this.mMessageManager.addMessageListener("WebcastRoomStatsMessage", this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        int i = message.what;
        if (getViewInterface() != 0 && i == 24) {
            Object obj = message.obj;
            if (obj instanceof Exception) {
                ((InterfaceC1605250rlY) getViewInterface()).Ei();
                return;
            }
            if (!(obj instanceof C1430760nE7)) {
                return;
            }
            T t2 = ((C1430760nE7) obj).data;
            if (!(t2 instanceof CurrentRankListResponse)) {
                return;
            }
            CurrentRankListResponse currentRankListResponse = (CurrentRankListResponse) t2;
            long j = currentRankListResponse.total;
            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).updateGameMsgViewUserCount(Long.valueOf(j));
            ((InterfaceC1605250rlY) getViewInterface()).p9();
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
    public final void onMessage(IMessage iMessage) {
        if (getViewInterface() != 0 && iMessage != null) {
            if (!(iMessage instanceof IDouplusIndicatorMessage) && (iMessage instanceof RoomStatsMessage) && C946830ada.LIZIZ() && getViewInterface() != 0) {
                RoomStatsMessage roomStatsMessage = (RoomStatsMessage) iMessage;
                if (getViewInterface() != 0) {
                    int displayType = (int) roomStatsMessage.getDisplayType();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleNewCountMessage  RoomStatsMessage : ");
                    sb.append(roomStatsMessage.getDisplayMiddle());
                    ALogger.i("WatchUserPresenter", StringBuilderCache.release(sb));
                    if (roomStatsMessage.getDisplayVersion() > this.d) {
                        this.d = roomStatsMessage.getDisplayVersion();
                        InterfaceC1605250rlY interfaceC1605250rlY = (InterfaceC1605250rlY) getViewInterface();
                        boolean zIs_hidden = roomStatsMessage.is_hidden();
                        roomStatsMessage.getDisplayValue();
                        interfaceC1605250rlY.Vd(displayType, roomStatsMessage.getDisplayMiddle(), roomStatsMessage.getDisplayLong(), zIs_hidden);
                    } else if (roomStatsMessage.getDisplayVersion() == this.d) {
                        if (roomStatsMessage.getIncremental()) {
                            if (roomStatsMessage.getDisplayValue() >= this.c) {
                                this.c = roomStatsMessage.getDisplayValue();
                                InterfaceC1605250rlY interfaceC1605250rlY2 = (InterfaceC1605250rlY) getViewInterface();
                                boolean zIs_hidden2 = roomStatsMessage.is_hidden();
                                roomStatsMessage.getDisplayValue();
                                interfaceC1605250rlY2.Vd(displayType, roomStatsMessage.getDisplayMiddle(), roomStatsMessage.getDisplayLong(), zIs_hidden2);
                            }
                        } else {
                            InterfaceC1605250rlY interfaceC1605250rlY3 = (InterfaceC1605250rlY) getViewInterface();
                            boolean zIs_hidden3 = roomStatsMessage.is_hidden();
                            roomStatsMessage.getDisplayValue();
                            interfaceC1605250rlY3.Vd(displayType, roomStatsMessage.getDisplayMiddle(), roomStatsMessage.getDisplayLong(), zIs_hidden3);
                        }
                    }
                    if (RoomContext.vo1() != null) {
                        RoomContext.vo1().sl1().setValue(roomStatsMessage);
                    }
                    long total = roomStatsMessage.getTotal();
                    DataCenter dataCenter = this.mDataCenter;
                    if (dataCenter != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(total);
                        sb2.append("");
                        dataCenter.lambda$put$1("data_member_count", Integer.valueOf(StringBuilderCache.release(sb2)));
                    }
                    ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).updateGameMsgViewUserCount(Long.valueOf(total));
                    ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).updateAudienceMemberCount(total);
                }
            }
            if ((iMessage instanceof RoomRankMessage) && C946830ada.LIZIZ() && getViewInterface() != 0) {
                RoomRankMessage roomRankMessage = (RoomRankMessage) iMessage;
                if (getViewInterface() != 0) {
                    ArrayList arrayList = new ArrayList();
                    if (!CollectionUtils.isEmpty(roomRankMessage.getRanks())) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("RoomRankMessage : ");
                        sb3.append(roomRankMessage.getRanks().size());
                        ALogger.i("WatchUserPresenter", StringBuilderCache.release(sb3));
                        int i = 0;
                        for (RoomRankMessage.IRoomRank iRoomRank : roomRankMessage.getRanks()) {
                            CurrentRankItem currentRankItem = new CurrentRankItem();
                            currentRankItem.setUser((User) ModelXCastToKt.toModel(iRoomRank.getUser()));
                            currentRankItem.exactlyScore = iRoomRank.getScoreStr();
                            currentRankItem.isHidden = iRoomRank.getProfileHidden();
                            i++;
                            currentRankItem.setRank(i);
                            arrayList.add(currentRankItem);
                        }
                    }
                    if (RoomContext.vo1() != null) {
                        RoomContext.vo1().rl1().setValue(roomRankMessage);
                    }
                    C0BC4 c0bc4 = (C0BC4) ((LiveRoomCacheManager) ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).roomCacheManager()).LIZJ.get(0L);
                    if (c0bc4 != null) {
                        c0bc4.LIZLLL = arrayList;
                        c0bc4.LIZJ = null;
                    }
                    ((InterfaceC1605250rlY) getViewInterface()).p9();
                }
            }
        }
    }
}
