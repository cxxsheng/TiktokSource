package com.bytedance.android.gamecp.host_api.service;

import X.C11HR;
import X.C12CM;
import X.InterfaceC1682940tmr;
import X.InterfaceC19530911Mq;
import X.InterfaceC19535511Ok;
import X.InterfaceC19541511Qs;
import X.InterfaceC19606911ge;
import X.InterfaceC19609611h5;
import X.InterfaceC19643111mU;
import X.InterfaceC19710511xM;
import com.bytedance.android.gamecp.host_api.business.IHostBusiness;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService;
import com.bytedance.android.gamecp.host_api.platform.IHostAction;
import com.bytedance.android.gamecp.host_api.service.aircompress.IHostAirCompressService;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;

/* loaded from: classes35.dex */
public interface IHostService extends IBaseHostService {
    ILiveActionHandleService getActionHandleService();

    InterfaceC19606911ge getAiService();

    IBrowserService getBrowserService();

    IHostCloudGameService getCloudGameService();

    IFeatureService getFeatureServiceApi();

    IHostAction getHostAction();

    IHostAirCompressService getHostAirCompressService();

    IHostAppService getHostAppService();

    IHostBusiness getHostBusiness();

    C11HR getHostCommonSubscribeService();

    IHostContext getHostContext();

    InterfaceC19535511Ok getHostDownloadService();

    IHostFmpCalculatorService getHostFmpCalculatorService();

    InterfaceC19643111mU getHostFoldPadService();

    IHostGameBindService getHostGameBindService();

    IHostMonitorService getHostMonitorService();

    C12CM getHostNetwork();

    InterfaceC1682940tmr getHostPlayCardService();

    InterfaceC19530911Mq getHostRouteOutCertDataService();

    InterfaceC19541511Qs getHostSettingService();

    IHostStateService getHostStateService();

    InterfaceC19609611h5 getHostVerifyService();

    IHostVideoPlayerService getHostVideoPlayerService();

    IHostLiveService getLiveService();

    IHostLogService getLogService();

    InterfaceC19710511xM getStrategyService();

    IHostUserService getUserService();
}
