package X;

import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.api.IPlatformAudienceRankService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rlT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605200rlT extends AbstractC1605210rlU implements OnMessageListener {
    public boolean c;
    public long d;
    public long e;
    public WidgetPresenter<InterfaceC1689806cn> f;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        this.d = 0L;
        this.e = 0L;
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        WidgetPresenter<InterfaceC1689806cn> widgetPresenter = this.f;
        if (widgetPresenter != null) {
            widgetPresenter.detachView();
        }
        this.f = null;
    }

    public final void LJJJJLI(RoomStatsMessage roomStatsMessage) {
        InterfaceC1689806cn interfaceC1689806cn = (InterfaceC1689806cn) getViewInterface();
        if (interfaceC1689806cn != null) {
            interfaceC1689806cn.Yv(roomStatsMessage.getDisplayValue(), roomStatsMessage.getDisplayMiddle(), roomStatsMessage.getDisplayLong(), roomStatsMessage.is_hidden());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1689806cn interfaceC1689806cn) {
        WidgetPresenter<InterfaceC1689806cn> platformWatchUserPresenter;
        super.attachView((C1605200rlT) interfaceC1689806cn);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener("WebcastRoomRankMessage", this);
            iMessageManager.addMessageListener("WebcastRoomStatsMessage", this);
        }
        IPlatformAudienceRankService iPlatformAudienceRankService = (IPlatformAudienceRankService) ServiceManager.getService(IPlatformAudienceRankService.class);
        if (iPlatformAudienceRankService != null) {
            platformWatchUserPresenter = iPlatformAudienceRankService.getPlatformWatchUserPresenter();
        } else {
            platformWatchUserPresenter = null;
        }
        this.f = platformWatchUserPresenter;
        if (platformWatchUserPresenter != null) {
            platformWatchUserPresenter.attachView((WidgetPresenter<InterfaceC1689806cn>) interfaceC1689806cn);
        }
    }

    public final void LJJJJZ(RoomStatsMessage roomStatsMessage) {
        if (roomStatsMessage != null && getViewInterface() != 0 && roomStatsMessage.getDisplayVersion() >= this.e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleNewCountMessage  RoomStatsMessage : ");
            sb.append(roomStatsMessage.getDisplayMiddle());
            ALogger.i("LiveWatchPresenterKt", StringBuilderCache.release(sb));
            if (roomStatsMessage.getDisplayVersion() > this.e) {
                this.e = roomStatsMessage.getDisplayVersion();
                LJJJJLL(roomStatsMessage);
            } else {
                if (roomStatsMessage.getIncremental()) {
                    if (roomStatsMessage.getDisplayValue() <= this.d) {
                        return;
                    }
                    this.d = roomStatsMessage.getDisplayValue();
                    LJJJJLL(roomStatsMessage);
                    return;
                }
                LJJJJLL(roomStatsMessage);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        RoomRankMessage roomRankMessage;
        IRoom iRoomMiddlewareRoom;
        if (getViewInterface() != null && iMessage != null) {
            String messageMethod = iMessage.getMessageMethod();
            Long lValueOf = null;
            RoomStatsMessage roomStatsMessage = null;
            lValueOf = null;
            if (Intrinsics.areEqual(messageMethod, "WebcastRoomStatsMessage")) {
                if (iMessage instanceof RoomStatsMessage) {
                    roomStatsMessage = (RoomStatsMessage) iMessage;
                }
                LJJJJZ(roomStatsMessage);
            } else {
                if (!Intrinsics.areEqual(messageMethod, "WebcastRoomRankMessage")) {
                    return;
                }
                if (iMessage instanceof RoomRankMessage) {
                    roomRankMessage = (RoomRankMessage) iMessage;
                } else {
                    roomRankMessage = null;
                }
                DataCenter dataCenter = this.mDataCenter;
                if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null) {
                    lValueOf = Long.valueOf(iRoomMiddlewareRoom.getRoomId());
                }
                LJJJLIIL(roomRankMessage, lValueOf);
            }
        }
    }

    public final void LJJJJLL(RoomStatsMessage roomStatsMessage) {
        IPlatformAudienceRankService iPlatformAudienceRankService;
        IRoom iRoomMiddlewareRoom;
        InterfaceC1613830rzO roomExpService;
        IRoom iRoomMiddlewareRoom2;
        InterfaceC1613830rzO roomExpService2;
        InterfaceC1162704Zy<RoomStatsMessage> interfaceC1162704ZyLJIIZILJ;
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null && (iRoomMiddlewareRoom2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null) {
            long roomId = iRoomMiddlewareRoom2.getRoomId();
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomExpService2 = iRoomContextService.getRoomExpService(this.mDataCenter, roomId)) != null && (interfaceC1162704ZyLJIIZILJ = roomExpService2.LJIIZILJ()) != null) {
                interfaceC1162704ZyLJIIZILJ.setValue(roomStatsMessage);
            }
        }
        DataCenter dataCenter2 = this.mDataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_member_count", Integer.valueOf((int) roomStatsMessage.getTotal()));
        }
        ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).updateAudienceMemberCount(roomStatsMessage.getTotal());
        DataCenter mDataCenter = this.mDataCenter;
        Intrinsics.checkNotNullExpressionValue(mDataCenter, "mDataCenter");
        long total = roomStatsMessage.getTotal();
        InterfaceC1689306ci interfaceC1689306ciLIZIZ = C1689206ch.LIZIZ();
        if (interfaceC1689306ciLIZIZ != null) {
            interfaceC1689306ciLIZIZ.Y11(total);
        }
        if (C1414440mnn.LIZ.getValue().booleanValue() || (iPlatformAudienceRankService = (IPlatformAudienceRankService) ServiceManager.getService(IPlatformAudienceRankService.class)) == null || !iPlatformAudienceRankService.interceptAudienceCountRefresh()) {
            LJJJJLI(roomStatsMessage);
        }
        DataCenter dataCenter3 = this.mDataCenter;
        if (dataCenter3 != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter3)) != null) {
            long roomId2 = iRoomMiddlewareRoom.getRoomId();
            IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService2 != null && (roomExpService = iRoomContextService2.getRoomExpService(this.mDataCenter, roomId2)) != null) {
                roomExpService.LIZ(roomStatsMessage.getTotal());
            }
        }
    }

    public final void LJJJLIIL(RoomRankMessage roomRankMessage, Long l) {
        InterfaceC1613830rzO roomExpService;
        InterfaceC1162704Zy<RoomRankMessage> interfaceC1162704ZyLJJIII;
        if (roomRankMessage != null && getViewInterface() != 0) {
            ArrayList arrayList = new ArrayList();
            List<RoomRankMessage.IRoomRank> ranks = roomRankMessage.getRanks();
            if (ranks != null && (!ranks.isEmpty())) {
                int i = 0;
                for (Object obj : ranks) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    RoomRankMessage.IRoomRank iRoomRank = (RoomRankMessage.IRoomRank) obj;
                    arrayList.add(new C1604930rl2(iRoomRank.getUser(), i2, iRoomRank.getProfileHidden(), iRoomRank.getScoreStr()));
                    i = i2;
                }
            }
            if (l != null) {
                long jLongValue = l.longValue();
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService != null && (roomExpService = iRoomContextService.getRoomExpService(this.mDataCenter, jLongValue)) != null && (interfaceC1162704ZyLJJIII = roomExpService.LJJIII()) != null) {
                    interfaceC1162704ZyLJJIII.setValue(roomRankMessage);
                }
            }
            InterfaceC1689806cn interfaceC1689806cn = (InterfaceC1689806cn) getViewInterface();
            if (interfaceC1689806cn != null) {
                interfaceC1689806cn.er(arrayList);
            }
        }
    }

    public final void LJJJJZI(RoomViewStats roomViewStats, Long l) {
        InterfaceC1613830rzO roomExpService;
        InterfaceC1162704Zy<RoomRankMessage> interfaceC1162704ZyLJJIII;
        RoomRankMessage value;
        InterfaceC1613830rzO roomExpService2;
        InterfaceC1162704Zy<RoomStatsMessage> interfaceC1162704ZyLJIIZILJ;
        RoomStatsMessage value2;
        if (l != null) {
            l.longValue();
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomExpService2 = iRoomContextService.getRoomExpService(this.mDataCenter, l.longValue())) != null && (interfaceC1162704ZyLJIIZILJ = roomExpService2.LJIIZILJ()) != null && (value2 = interfaceC1162704ZyLJIIZILJ.getValue()) != null) {
                LJJJJZ(value2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("  handleEnterData   RoomStatsMessage : ");
                sb.append(value2.getDisplayMiddle());
                ALogger.i("LiveWatchPresenterKt", StringBuilderCache.release(sb));
            } else if (roomViewStats != null) {
                RoomStatsMessage roomStatsMessage = (RoomStatsMessage) ((FlexModel) C21248617yr.LIZLLL(RoomStatsMessage.class));
                roomStatsMessage.set_hidden(roomViewStats.isHidden());
                roomStatsMessage.setDisplayVersion(roomViewStats.getDisplayVersion());
                roomStatsMessage.setDisplayMiddle(roomViewStats.getDisplayMiddle());
                roomStatsMessage.setDisplayLong(roomViewStats.getDisplayLong());
                roomStatsMessage.setIncremental(roomViewStats.isIncremental());
                LJJJJZ(roomStatsMessage);
            }
            IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService2 != null && (roomExpService = iRoomContextService2.getRoomExpService(this.mDataCenter, l.longValue())) != null && (interfaceC1162704ZyLJJIII = roomExpService.LJJIII()) != null && (value = interfaceC1162704ZyLJJIII.getValue()) != null) {
                LJJJLIIL(value, l);
            }
        }
    }
}
