package com.bytedance.android.live.room;

import X.InterfaceC1447630nfK;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;

@ServiceLookup("com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService")
/* loaded from: classes34.dex */
public interface IExternalFunctionInjector extends IService {
    void clearLiveRoomController(String str, int i);

    void clearLiveRoomController(String str, int i, ILiveRoomControllerProvider.ProviderSource providerSource);

    ILiveRoomController getLiveRoomController(long j, int i);

    ILiveRoomController getLiveRoomController(String str, int i);

    ILiveRoomController getLiveRoomController(String str, int i, ILiveRoomControllerProvider.ProviderSource providerSource);

    InterfaceC1447630nfK getStartLivePreviewController();

    <T extends ILiveRoomControllerProvider> void injectRoomControllerProvider(T t2);
}
