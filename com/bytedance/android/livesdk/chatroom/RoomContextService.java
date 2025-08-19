package com.bytedance.android.livesdk.chatroom;

import X.C07H5;
import X.C07QR;
import X.C07QS;
import X.C07QT;
import X.C07QY;
import X.C07QZ;
import X.C0C62;
import X.C0CIP;
import X.C1627510sLS;
import X.C1901307Qa;
import X.C1901407Qb;
import X.InterfaceC1591810rPs;
import X.InterfaceC1603630riw;
import X.InterfaceC1613830rzO;
import X.InterfaceC1622890sE0;
import X.InterfaceC18549078e;
import X.InterfaceC956770atc;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class RoomContextService implements IRoomContextService {
    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC1622890sE0 getBottomToolbarService(C1627510sLS dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        return new C07QY(dataContext);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC1591810rPs getRoomDataContext(C1627510sLS c1627510sLS) {
        return new C07QR(c1627510sLS);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC1603630riw getRoomDslService(C1627510sLS dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        return new C1901307Qa(dataContext);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC1613830rzO getRoomExpService(C1627510sLS dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        return new C07H5(dataContext);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC18549078e getRoomGiftService(C1627510sLS dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        return new C1901407Qb(dataContext);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public C0CIP getRoomInteractivityService(C1627510sLS c1627510sLS) {
        return new C07QT(c1627510sLS);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public C0C62 getRoomMultiLinkService(C1627510sLS c1627510sLS) {
        return new C07QS(c1627510sLS);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC956770atc getRoomProfileService(C1627510sLS dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        return new C07QZ(dataContext);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public BackendGeneratedData getPreEnterRoomBackendData(long j) {
        IPreEnterRoomManager preEnterRoomManager;
        MutableLiveData<BackendGeneratedData> preEnterRoomBackendData;
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (preEnterRoomManager = iRoomModuleService.getPreEnterRoomManager()) != null && (preEnterRoomBackendData = preEnterRoomManager.getPreEnterRoomBackendData(j)) != null) {
            return preEnterRoomBackendData.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC1622890sE0 getBottomToolbarService(DataCenter dataCenter, long j) {
        return new C07QY(j, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC1591810rPs getRoomDataContext(DataCenter dataCenter, long j) {
        return new C07QR(j, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC1603630riw getRoomDslService(DataCenter dataCenter, long j) {
        return new C1901307Qa(j, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC1613830rzO getRoomExpService(DataCenter dataCenter, long j) {
        return new C07H5(j, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC18549078e getRoomGiftService(DataCenter dataCenter, long j) {
        return new C1901407Qb(j, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public C0CIP getRoomInteractivityService(DataCenter dataCenter, long j) {
        return new C07QT(j, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public C0C62 getRoomMultiLinkService(DataCenter dataCenter, long j) {
        return new C07QS(j, dataCenter);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IRoomContextService
    public InterfaceC956770atc getRoomProfileService(DataCenter dataCenter, long j) {
        return new C07QZ(j, dataCenter);
    }
}
