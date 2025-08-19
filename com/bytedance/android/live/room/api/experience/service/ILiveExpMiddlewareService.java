package com.bytedance.android.live.room.api.experience.service;

import X.C279920ArL;
import X.InterfaceC1611180rv7;
import X.InterfaceC1620800sAd;
import X.InterfaceC1620900sAn;
import X.InterfaceC1621030sB0;
import X.InterfaceC1621060sB3;
import X.InterfaceC1621500sBl;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public interface ILiveExpMiddlewareService extends IService {
    public static final C279920ArL Companion = C279920ArL.LIZ;

    void checkResetPerfWhenRoomExit();

    InterfaceC1621030sB0 dispatcher();

    LayerDescriptor<? extends MiddlewareBaseLayerContext> getExpPushTetrisDesc();

    InterfaceC1620900sAn getSceneState(DataCenter dataCenter, InterfaceC1611180rv7 interfaceC1611180rv7);

    void handleResult(InterfaceC1621500sBl<? extends Object> interfaceC1621500sBl);

    void launch(int i);

    void processSource(InterfaceC1621060sB3 interfaceC1621060sB3);

    Disposable registerExpBizListener(InterfaceC1611180rv7 interfaceC1611180rv7, InterfaceC1620800sAd interfaceC1620800sAd);

    void shouldResetPerfBySwitchClose(boolean z);

    void showExpOptDialog();

    void showWIFISwitch4GPush();

    void stop(int i);

    void unregisterExpBizListener(InterfaceC1611180rv7 interfaceC1611180rv7, InterfaceC1620800sAd interfaceC1620800sAd);

    /* renamed from: com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService$-CC, reason: invalid class name */
    /* loaded from: classes52.dex */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static ILiveExpMiddlewareService ins() {
            ILiveExpMiddlewareService.Companion.getClass();
            IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveExpMiddlewareService.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
            return (ILiveExpMiddlewareService) iServiceLJIIJ;
        }
    }
}
