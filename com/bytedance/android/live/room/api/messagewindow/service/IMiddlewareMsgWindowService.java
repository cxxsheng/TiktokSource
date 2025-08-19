package com.bytedance.android.live.room.api.messagewindow.service;

import X.AbstractC1625090sHY;
import X.C06NX;
import X.C1627510sLS;
import X.InterfaceC1623900sFd;
import X.InterfaceC1623950sFi;
import X.InterfaceC1623990sFm;
import X.InterfaceC1625120sHb;
import X.InterfaceC1625280sHr;
import X.InterfaceC652690Pc8;
import com.bytedance.android.live.base.IService;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes27.dex */
public interface IMiddlewareMsgWindowService extends IService {
    InterfaceC1625120sHb cardAbilityImpl(AbstractC1625090sHY abstractC1625090sHY);

    C06NX cardBuilder();

    InterfaceC1623900sFd cardMonitor();

    InterfaceC652690Pc8 cardRecorder();

    InterfaceC1623950sFi cardStateDispatcher(DataCenter dataCenter);

    Class<?> getBackendModelClass();

    boolean getCardContainerOptConfig();

    C1627510sLS initCardContext(DataCenter dataCenter, C1627510sLS c1627510sLS);

    InterfaceC1625280sHr middlewareCardCtx(DataCenter dataCenter);

    InterfaceC1623990sFm msgWindowManager();
}
