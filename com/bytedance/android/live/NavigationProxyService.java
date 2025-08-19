package com.bytedance.android.live;

import X.C04QY;
import X.C06G2;
import X.C06G7;
import X.C06N8;
import X.C06NB;
import X.C06NC;
import X.C06NQ;
import X.C06XM;
import X.C07FZ;
import X.InterfaceC1612780rxh;
import X.InterfaceC1671306Zo;
import X.InterfaceC1671406Zp;
import X.InterfaceC1693306dM;
import X.InterfaceC1693706dQ;
import X.InterfaceC1693806dR;
import X.InterfaceC1694306dW;
import X.InterfaceC1694406dX;
import X.InterfaceC1694506dY;
import X.InterfaceC1694606dZ;
import X.InterfaceC1695206df;
import X.InterfaceC1697006dx;
import X.InterfaceC1697106dy;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.ai.api.model.RechargeCurrentCacheData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.broadcast.api.IAnchorBizPanelService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.anchorbizpanel.OperateSource;
import com.bytedance.android.live.broadcast.api.anchorbizpanel.OperateType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService;
import com.bytedance.android.livesdk.viewmodel.DrawCleanScreenViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.util.IScreenRotateMonitor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Single;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class NavigationProxyService implements INavigationProxyService {
    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1697006dx getAudienceGameContext() {
        return new InterfaceC1697006dx() { // from class: X.06cw
            @Override // X.InterfaceC1697006dx
            public final String getCurrentGameName() {
                InterfaceC1162704Zy<C1464280o6B> interfaceC1162704ZyJl1;
                C1464280o6B value;
                C1929207aJ.w.getClass();
                C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
                if (c1929207aJLIZ != null && (interfaceC1162704ZyJl1 = c1929207aJLIZ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
                    return value.LJIILLIIL();
                }
                return null;
            }

            @Override // X.InterfaceC1697006dx
            public final Long getCurrentGameId() {
                InterfaceC1162704Zy<C1464280o6B> interfaceC1162704ZyJl1;
                C1464280o6B value;
                C1929207aJ.w.getClass();
                C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
                if (c1929207aJLIZ != null && (interfaceC1162704ZyJl1 = c1929207aJLIZ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
                    return Long.valueOf(value.LJIILL());
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public C07FZ getBroadcastService() {
        return new C07FZ() { // from class: X.07FX
            @Override // X.C07FZ
            public final void operatePanel(final OperateType type, final OperateSource enterFrom) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                LivePluginSPIManager.LJFF.getClass();
                C2320511Fle c2320511Fle = (C2320511Fle) LivePluginSPIManager.LIZ();
                c2320511Fle.LJ(new InterfaceC2320531Flg() { // from class: X.07FY
                    @Override // X.InterfaceC2320531Flg
                    public final void onSuccess(String track) {
                        Intrinsics.checkNotNullParameter(track, "track");
                        IAnchorBizPanelService iAnchorBizPanelServiceFetchAnchorBizPanelService = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).fetchAnchorBizPanelService();
                        if (iAnchorBizPanelServiceFetchAnchorBizPanelService != null) {
                            iAnchorBizPanelServiceFetchAnchorBizPanelService.operatePanel(type, enterFrom);
                        }
                    }
                });
                c2320511Fle.LIZ();
                c2320511Fle.LIZIZ();
                c2320511Fle.LIZJ();
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1693306dM getDataCenterExtProxy() {
        return new InterfaceC1693306dM() { // from class: X.06dA
            @Override // X.InterfaceC1693306dM
            public final C1695606dj LIZ(DataCenter dataCenter) {
                InterfaceC1692906dI interfaceC1692906dIVsCompatRoomSafety;
                if (dataCenter != null && (interfaceC1692906dIVsCompatRoomSafety = DataCenterExtensionsKt.vsCompatRoomSafety(dataCenter)) != null) {
                    return interfaceC1692906dIVsCompatRoomSafety.LJIJJ();
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1612780rxh getDiggContext() {
        return new InterfaceC1612780rxh() { // from class: X.06fw
            @Override // X.InterfaceC1612780rxh
            public final InterfaceC1162204Zt<Long> LIZ() {
                C1709906g2 c1709906g2LIZ;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL == null || (c1709906g2LIZ = C1709506fy.LIZ(roomContextLIZLLL)) == null) {
                    return null;
                }
                return c1709906g2LIZ.Zk1();
            }

            @Override // X.InterfaceC1612780rxh
            public final InterfaceC1162204Zt<Long> LIZIZ(C1627510sLS c1627510sLS) {
                C1709906g2 c1709906g2LIZ;
                if (!(c1627510sLS instanceof RoomContext) || (c1709906g2LIZ = C1709506fy.LIZ((MiddlewareRoomContext) c1627510sLS)) == null) {
                    return null;
                }
                return c1709906g2LIZ.Zk1();
            }

            @Override // X.InterfaceC1612780rxh
            public final InterfaceC1162704Zy<InterfaceC1708806fr> LIZJ(DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                C1709906g2 c1709906g2LIZ = C1709506fy.LIZ(C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2));
                if (c1709906g2LIZ != null) {
                    return c1709906g2LIZ.al1();
                }
                return null;
            }

            @Override // X.InterfaceC1612780rxh
            public final InterfaceC1162204Zt<Boolean> LIZLLL(DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                C1709906g2 c1709906g2LIZ = C1709506fy.LIZ(C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2));
                if (c1709906g2LIZ != null) {
                    return c1709906g2LIZ.cl1();
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public C06XM getDrawCleanScreenViewModel() {
        return new C06XM() { // from class: X.06WS
            @Override // X.C06XM
            public final void LIZ(DataCenter dataCenter, View view, Room room) {
                RoomContext roomContextLIZLLL;
                InterfaceC1162704Zy<DrawCleanScreenViewModel> interfaceC1162704ZyDo1;
                DrawCleanScreenViewModel value;
                if ((room instanceof Room) && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2)) != null && (interfaceC1162704ZyDo1 = roomContextLIZLLL.do1()) != null && (value = interfaceC1162704ZyDo1.getValue()) != null) {
                    value.Zk1(view);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1694306dW getHsLiveAdMocService() {
        return new InterfaceC1694306dW() { // from class: X.06dN
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public C06NQ getILiveSdkProjectModeService() {
        return new C06NQ() { // from class: X.06d1
            @Override // X.C06NQ
            public final Boolean isPerfToolsDebug() {
                ILiveSdkProjectModeService iLiveSdkProjectModeService = (ILiveSdkProjectModeService) ServiceManager.getService(ILiveSdkProjectModeService.class);
                if (iLiveSdkProjectModeService != null) {
                    return Boolean.valueOf(iLiveSdkProjectModeService.isPerfToolsDebug());
                }
                return null;
            }

            @Override // X.C06NQ
            public final void LIZ(FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                ILiveSdkProjectModeService iLiveSdkProjectModeService = (ILiveSdkProjectModeService) ServiceManager.getService(ILiveSdkProjectModeService.class);
                if (iLiveSdkProjectModeService != null) {
                    iLiveSdkProjectModeService.initAndShowPerfTools(activity);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public C06NB getLinkPlayerState() {
        return new C06NB() { // from class: X.06dL
            @Override // X.C06NB
            public final C0C7H LIZ() {
                return C0C7H.LJIIJ();
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1694406dX getLinkServiceExternal() {
        return new InterfaceC1694406dX() { // from class: X.06d9
            @Override // X.InterfaceC1694406dX
            public final String getLinkAnchorCount() {
                String linkAnchorCount;
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal == null || (linkAnchorCount = iLinkServiceExternal.getLinkAnchorCount()) == null) {
                    return "";
                }
                return linkAnchorCount;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public C06G2 getLiveLayerContextExt() {
        return new C06G2() { // from class: X.06G1
            @Override // X.C06G2
            public final void LIZ(MiddlewareBaseLayerContext layerContext, ElementType elementType, boolean z) {
                C1567205y7 c1567205y7;
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                Intrinsics.checkNotNullParameter(elementType, "elementType");
                if ((layerContext instanceof C1567205y7) && (c1567205y7 = (C1567205y7) layerContext) != null) {
                    C1618306Fe.LIZIZ(c1567205y7, elementType, z);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public C06N8 getLiveLogger() {
        return new C06N8() { // from class: X.06Pf
            @Override // X.C06N8
            public final void LIZ() {
                C2359291HGy.LJII = "0";
                MiddlewareLiveLogger.LJ = "0";
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1671406Zp getLivePlatformPlayerManager() {
        return new InterfaceC1671406Zp() { // from class: X.06dF
            @Override // X.InterfaceC1671406Zp
            public final ILivePlayerClient getCurrentClient() {
                return LivePlatformPlayerManager.getCurrentClient();
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1693706dQ getLivePushPermissionHelper() {
        return new InterfaceC1693706dQ() { // from class: X.06dB
            @Override // X.InterfaceC1693706dQ
            public final void Sb(FragmentActivity fragmentActivity, String str) {
                C1781206rX.LIZ(fragmentActivity, str);
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1694506dY getLiveRoomEventParamUtils() {
        return new InterfaceC1694506dY() { // from class: X.06dO
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public C06G7 getMicRoomService() {
        return new C06G7() { // from class: X.06Ma
            @Override // X.C06G7
            public final Class<? extends LiveRecyclableWidget> getMicRoomOfficialInfoWidget() {
                Class<? extends LiveRecyclableWidget> micRoomOfficialInfoWidget = ((IMicRoomService) ServiceManager.LJIIJ(IMicRoomService.class)).getMicRoomOfficialInfoWidget();
                Intrinsics.checkNotNullExpressionValue(micRoomOfficialInfoWidget, "getMicRoomOfficialInfoWidget(...)");
                return micRoomOfficialInfoWidget;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1694606dZ getPromotionAdLogger() {
        return new InterfaceC1694606dZ() { // from class: X.06dP
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1697106dy getRechargeServiceExternal() {
        return new InterfaceC1697106dy() { // from class: X.06dw
            @Override // X.InterfaceC1697106dy
            public final RechargeCurrentCacheData getCurrentRechargeCacheDataObject() {
                IRechargeServiceExternal iRechargeServiceExternal = (IRechargeServiceExternal) ServiceManager.getService(IRechargeServiceExternal.class);
                if (iRechargeServiceExternal != null) {
                    return iRechargeServiceExternal.getCurrentRechargeCacheDataObject();
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1693806dR getRoomMessageHelper() {
        return new InterfaceC1693806dR() { // from class: X.06cV
            @Override // X.InterfaceC1693806dR
            public final void LIZ(C1627510sLS c1627510sLS, long j, String str, String str2) {
                if (!(c1627510sLS instanceof RoomContext)) {
                    return;
                }
                C2572809vv c2572809vvLIZLLL = C2572909vw.LIZLLL(j, null, "", 5, str, "#FF8533", "7", "");
                Intrinsics.checkNotNullExpressionValue(c2572809vvLIZLLL, "getRoomPushMessage(...)");
                c2572809vvLIZLLL.l = R.drawable.__res_0x7f086a23;
                if (!TextUtils.isEmpty(str2)) {
                    c2572809vvLIZLLL.setSource(str2);
                }
                IMessageManager iMessageManagerLIZLLL = C1461740o25.LIZLLL((MiddlewareRoomContext) c1627510sLS);
                if (iMessageManagerLIZLLL != null) {
                    iMessageManagerLIZLLL.insertMessage(c2572809vvLIZLLL, true);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public C04QY getScreenRotateService() {
        return new C04QY() { // from class: X.04PR
            @Override // X.C04QY
            public final void LIZ(DataCenter dataCenter) {
                IScreenRotateMonitor iScreenRotateMonitorRotateMonitor;
                IScreenRotateService iScreenRotateService = (IScreenRotateService) ServiceManager.getService(IScreenRotateService.class);
                if (iScreenRotateService != null && (iScreenRotateMonitorRotateMonitor = iScreenRotateService.rotateMonitor(dataCenter)) != null) {
                    iScreenRotateMonitorRotateMonitor.markClickToRotate(0);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1671306Zo getToolbarConfig() {
        return new InterfaceC1671306Zo() { // from class: X.06cz
            @Override // X.InterfaceC1671306Zo
            public final void LIZ(DataCenter dataCenter, List<? extends ToolbarButton> list) {
                InterfaceC1795706ts toolbarConfig;
                Intrinsics.checkNotNullParameter(list, "list");
                IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
                if (iRoomService != null && (toolbarConfig = iRoomService.getToolbarConfig()) != null) {
                    toolbarConfig.LIZ(dataCenter, list);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public InterfaceC1695206df getUserService() {
        return new InterfaceC1695206df() { // from class: X.06cv
            @Override // X.InterfaceC1695206df
            public final User LIZ(IBaseUser iBaseUser) {
                return User.from(iBaseUser);
            }

            @Override // X.InterfaceC1695206df
            public final Single<C1430760nE7<IBaseUser, UserExtra>> LLILZ(String id) {
                InterfaceC1485280oe3 interfaceC1485280oe3User;
                Intrinsics.checkNotNullParameter(id, "id");
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                    return interfaceC1485280oe3User.LLILZ(id);
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.userinfo.INavigationProxyService
    public C06NC getVSMediaUIConfigHelper() {
        return new C06NC() { // from class: X.06NE
            @Override // X.C06NC
            public final boolean LIZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
                if (!(middlewareBaseLayerContext instanceof C1567205y7)) {
                    return false;
                }
                return VSMediaUIConfigHelper.LIZ(middlewareBaseLayerContext);
            }
        };
    }
}
