package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06aM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1674706aM {
    public static final InterfaceC1583400rCJ LIZJ(MiddlewareRoomContext middlewareRoomContext) {
        ViewModel value;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epSl1;
        if (middlewareRoomContext != null && (interfaceC1702406epSl1 = middlewareRoomContext.Sl1()) != null) {
            value = interfaceC1702406epSl1.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof InterfaceC1583400rCJ)) {
            return null;
        }
        return (InterfaceC1583400rCJ) value;
    }

    public static final InterfaceC1583400rCJ LIZ(DataCenter dataCenter, C1627510sLS c1627510sLS) {
        ViewModel value;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epNa;
        ViewModel value2;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epNa2;
        if (c1627510sLS != null) {
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext2 = iRoomContextService.getRoomDataContext(c1627510sLS)) != null && (interfaceC1702406epNa2 = roomDataContext2.Na()) != null) {
                value2 = interfaceC1702406epNa2.getValue();
            } else {
                value2 = null;
            }
            if (!(value2 instanceof InterfaceC1583400rCJ)) {
                return null;
            }
            return (InterfaceC1583400rCJ) value2;
        }
        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService2 != null && (roomDataContext = iRoomContextService2.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epNa = roomDataContext.Na()) != null) {
            value = interfaceC1702406epNa.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof InterfaceC1583400rCJ)) {
            return null;
        }
        return (InterfaceC1583400rCJ) value;
    }
}
