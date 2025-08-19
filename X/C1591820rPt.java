package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.service.monitor.EventName;
import com.bytedance.android.livesdk.interactivity.service.monitor.MonitorEvent;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591820rPt {
    public static InterfaceC1702406ep<InterfaceC1591830rPu> LIZ;

    public static InterfaceC1702406ep LIZ() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<InterfaceC1591830rPu> interfaceC1702406ep = LIZ;
        if (interfaceC1702406ep == null) {
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null) {
                return null;
            }
            return roomDataContext.Nb();
        }
        return interfaceC1702406ep;
    }

    @JvmStatic
    public static final void LJI(MonitorEvent newEvent) {
        Intrinsics.checkNotNullParameter(newEvent, "newEvent");
        InterfaceC1702406ep interfaceC1702406epLIZ = LIZ();
        if (interfaceC1702406epLIZ != null) {
            interfaceC1702406epLIZ.LIZ(new ALambdaS916S0100000_32(newEvent, 490));
        }
    }

    @JvmStatic
    public static final void LIZLLL(EventName eventName, Map params) {
        InterfaceC1591830rPu interfaceC1591830rPu;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1702406ep interfaceC1702406epLIZ = LIZ();
        if (interfaceC1702406epLIZ != null && (interfaceC1591830rPu = (InterfaceC1591830rPu) interfaceC1702406epLIZ.getValue()) != null) {
            interfaceC1591830rPu.LJ(eventName, params);
        }
    }

    @JvmStatic
    public static final void LJFF(EventName eventName, String nodeName, long j) {
        InterfaceC1591830rPu interfaceC1591830rPu;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        InterfaceC1702406ep interfaceC1702406epLIZ = LIZ();
        if (interfaceC1702406epLIZ != null && (interfaceC1591830rPu = (InterfaceC1591830rPu) interfaceC1702406epLIZ.getValue()) != null) {
            interfaceC1591830rPu.onValueNodeEvent(eventName, nodeName, j);
        }
    }

    @JvmStatic
    public static final void LIZIZ(EventName eventName, String nodeName, String value) {
        InterfaceC1591830rPu interfaceC1591830rPu;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC1702406ep interfaceC1702406epLIZ = LIZ();
        if (interfaceC1702406epLIZ != null && (interfaceC1591830rPu = (InterfaceC1591830rPu) interfaceC1702406epLIZ.getValue()) != null) {
            interfaceC1591830rPu.LIZJ(eventName, nodeName, value);
        }
    }

    @JvmStatic
    public static final void LIZJ(EventName eventName, String fieldName, String fieldValue) {
        InterfaceC1591830rPu interfaceC1591830rPu;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(fieldValue, "fieldValue");
        InterfaceC1702406ep interfaceC1702406epLIZ = LIZ();
        if (interfaceC1702406epLIZ != null && (interfaceC1591830rPu = (InterfaceC1591830rPu) interfaceC1702406epLIZ.getValue()) != null) {
            interfaceC1591830rPu.onDescFieldEvent(eventName, fieldName, fieldValue);
        }
    }

    @JvmStatic
    public static final void LJ(EventName eventName, String indiName, long j) {
        InterfaceC1591830rPu interfaceC1591830rPu;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(indiName, "indiName");
        InterfaceC1702406ep interfaceC1702406epLIZ = LIZ();
        if (interfaceC1702406epLIZ != null && (interfaceC1591830rPu = (InterfaceC1591830rPu) interfaceC1702406epLIZ.getValue()) != null) {
            interfaceC1591830rPu.onIndicatorUpdateEvent(eventName, indiName, j, 1L);
        }
    }
}
