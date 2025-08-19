package com.bytedance.android.live.room.api.userinfo;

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
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.NavigationProxyService")
/* loaded from: classes34.dex */
public interface INavigationProxyService extends IService {
    InterfaceC1697006dx getAudienceGameContext();

    C07FZ getBroadcastService();

    InterfaceC1693306dM getDataCenterExtProxy();

    InterfaceC1612780rxh getDiggContext();

    C06XM getDrawCleanScreenViewModel();

    InterfaceC1694306dW getHsLiveAdMocService();

    C06NQ getILiveSdkProjectModeService();

    C06NB getLinkPlayerState();

    InterfaceC1694406dX getLinkServiceExternal();

    C06G2 getLiveLayerContextExt();

    C06N8 getLiveLogger();

    InterfaceC1671406Zp getLivePlatformPlayerManager();

    InterfaceC1693706dQ getLivePushPermissionHelper();

    InterfaceC1694506dY getLiveRoomEventParamUtils();

    C06G7 getMicRoomService();

    InterfaceC1694606dZ getPromotionAdLogger();

    InterfaceC1697106dy getRechargeServiceExternal();

    InterfaceC1693806dR getRoomMessageHelper();

    C04QY getScreenRotateService();

    InterfaceC1671306Zo getToolbarConfig();

    InterfaceC1695206df getUserService();

    C06NC getVSMediaUIConfigHelper();
}
