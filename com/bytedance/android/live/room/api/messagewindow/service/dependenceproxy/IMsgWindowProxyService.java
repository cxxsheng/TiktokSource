package com.bytedance.android.live.room.api.messagewindow.service.dependenceproxy;

import X.C0ZPJ;
import X.InterfaceC1418990mv8;
import X.InterfaceC1626210sJM;
import X.InterfaceC1626260sJR;
import X.InterfaceC1626390sJe;
import X.InterfaceC1626400sJf;
import X.InterfaceC1636606Mf;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.MsgWindowProxyService")
/* loaded from: classes27.dex */
public interface IMsgWindowProxyService extends IService {
    InterfaceC1626390sJe getDSGuideUtils();

    InterfaceC1636606Mf getDSLContainerDynamicProxy();

    InterfaceC1418990mv8 getExternalBrowserService();

    InterfaceC1626210sJM getLiveRoomBackendUtils();

    InterfaceC1626260sJR getLiveRoomEventParamUtils();

    InterfaceC1626400sJf getOpenPlatformAnchorService();

    C0ZPJ getVSRoomLog();
}
