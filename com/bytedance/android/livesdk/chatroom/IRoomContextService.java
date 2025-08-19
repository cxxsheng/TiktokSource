package com.bytedance.android.livesdk.chatroom;

import X.C0C62;
import X.C0CIP;
import X.C1627510sLS;
import X.InterfaceC1591810rPs;
import X.InterfaceC1603630riw;
import X.InterfaceC1613830rzO;
import X.InterfaceC1622890sE0;
import X.InterfaceC18549078e;
import X.InterfaceC956770atc;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes34.dex */
public interface IRoomContextService extends IService {
    InterfaceC1622890sE0 getBottomToolbarService(C1627510sLS c1627510sLS);

    InterfaceC1622890sE0 getBottomToolbarService(DataCenter dataCenter, long j);

    BackendGeneratedData getPreEnterRoomBackendData(long j);

    InterfaceC1591810rPs getRoomDataContext(C1627510sLS c1627510sLS);

    InterfaceC1591810rPs getRoomDataContext(DataCenter dataCenter, long j);

    InterfaceC1603630riw getRoomDslService(C1627510sLS c1627510sLS);

    InterfaceC1603630riw getRoomDslService(DataCenter dataCenter, long j);

    InterfaceC1613830rzO getRoomExpService(C1627510sLS c1627510sLS);

    InterfaceC1613830rzO getRoomExpService(DataCenter dataCenter, long j);

    InterfaceC18549078e getRoomGiftService(C1627510sLS c1627510sLS);

    InterfaceC18549078e getRoomGiftService(DataCenter dataCenter, long j);

    C0CIP getRoomInteractivityService(C1627510sLS c1627510sLS);

    C0CIP getRoomInteractivityService(DataCenter dataCenter, long j);

    C0C62 getRoomMultiLinkService(C1627510sLS c1627510sLS);

    C0C62 getRoomMultiLinkService(DataCenter dataCenter, long j);

    InterfaceC956770atc getRoomProfileService(C1627510sLS c1627510sLS);

    InterfaceC956770atc getRoomProfileService(DataCenter dataCenter, long j);
}
