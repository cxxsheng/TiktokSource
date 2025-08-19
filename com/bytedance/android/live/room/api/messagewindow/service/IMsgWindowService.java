package com.bytedance.android.live.room.api.messagewindow.service;

import X.C06NV;
import X.C06NX;
import X.C1471820oIL;
import X.C1623740sFN;
import X.C1627510sLS;
import X.InterfaceC1623900sFd;
import X.InterfaceC1623930sFg;
import X.InterfaceC1623990sFm;
import X.InterfaceC2395601IjT;
import X.InterfaceC652690Pc8;
import android.content.Context;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.room.api.messagewindow.manager.IFloatingBannerManager;
import com.bytedance.android.live.room.api.messagewindow.process.MsgWindowAdjustSource;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.live.messagewindow.MsgWindowService")
/* loaded from: classes27.dex */
public interface IMsgWindowService extends IMiddlewareMsgWindowService {
    C06NV businessCards();

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    C06NX cardBuilder();

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    InterfaceC1623900sFd cardMonitor();

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    InterfaceC652690Pc8 cardRecorder();

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    InterfaceC1623930sFg cardStateDispatcher(DataCenter dataCenter);

    InterfaceC2395601IjT commonCardBuilder();

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    boolean getCardContainerOptConfig();

    LayerDescriptor<? extends LayerContext> getCommonCardServiceTetrisDesc();

    Tetris getCommonCardServiceWidget();

    C1471820oIL getCommonCardWrapper(DataCenter dataCenter, int i);

    IFloatingBannerManager getFloatingBannerManager(DataCenter dataCenter);

    LayerDescriptor<? extends LayerContext> getMsgWindowCardTetrisDesc();

    Class<? extends LiveRecyclableWidget> getPreviewMsgWinBottomRightWidget();

    boolean getSingleCommonCardSettingConfig(int i);

    LayerDescriptor<? extends LayerContext> getTempDraggableComponentTetrisDesc();

    LayerDescriptor<? extends LayerContext> getTopLeftMsgWindowCardTetrisDesc();

    LayerDescriptor<? extends LayerContext> getTopRightMsgWindowCardTetrisDesc();

    LayerDescriptor<? extends LayerContext> getVideoOrLinkShellCardTetrisDesc();

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    C1627510sLS initCardContext(DataCenter dataCenter, C1627510sLS c1627510sLS);

    IFloatingBannerManager initFloatingBannerManager(Context context, C1627510sLS c1627510sLS, DataCenter dataCenter);

    @Override // com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService
    InterfaceC1623990sFm msgWindowManager();

    void msgWindowPositionAdjust(MsgWindowAdjustSource msgWindowAdjustSource, C1623740sFN c1623740sFN);

    void storeCommonCardWrapper(DataCenter dataCenter, int i, C1471820oIL c1471820oIL);
}
