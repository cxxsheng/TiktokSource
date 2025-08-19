package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0ZMV, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZMV {
    public static final /* synthetic */ C0ZMV LIZ = new C0ZMV();

    public static InterfaceC1623330sEi LIZ(DataCenter dataCenter) {
        InterfaceC1618680s7D value;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epOc;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epOc = roomDataContext.oc()) != null) {
            value = interfaceC1702406epOc.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof InterfaceC1618680s7D) || value == null) {
            return null;
        }
        return value.z6();
    }
}
