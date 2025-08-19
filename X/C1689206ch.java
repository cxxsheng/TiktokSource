package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1689206ch {
    public static InterfaceC1674506aK LIZ() {
        ViewModel value;
        InterfaceC1613830rzO roomExpService;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epLJJIIJZLJL;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomExpService = iRoomContextService.getRoomExpService(null, 0L)) != null && (interfaceC1702406epLJJIIJZLJL = roomExpService.LJJIIJZLJL()) != null) {
            value = interfaceC1702406epLJJIIJZLJL.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof InterfaceC1674506aK)) {
            return null;
        }
        return (InterfaceC1674506aK) value;
    }

    public static InterfaceC1689306ci LIZIZ() {
        ViewModel value;
        InterfaceC1613830rzO roomExpService;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epLJJIIJZLJL;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomExpService = iRoomContextService.getRoomExpService(null, 0L)) != null && (interfaceC1702406epLJJIIJZLJL = roomExpService.LJJIIJZLJL()) != null) {
            value = interfaceC1702406epLJJIIJZLJL.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof InterfaceC1689306ci)) {
            return null;
        }
        return (InterfaceC1689306ci) value;
    }

    public static final InterfaceC1613830rzO LIZLLL(C1627510sLS dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            return iRoomContextService.getRoomExpService(dataContext);
        }
        return null;
    }

    public static final InterfaceC1591810rPs LJI(C1627510sLS dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            return iRoomContextService.getRoomDataContext(dataContext);
        }
        return null;
    }

    public static final InterfaceC1613830rzO LIZJ(long j, DataCenter dataCenter) {
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            return iRoomContextService.getRoomExpService(dataCenter, j);
        }
        return null;
    }

    public static final InterfaceC1591810rPs LJFF(long j, DataCenter dataCenter) {
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            return iRoomContextService.getRoomDataContext(dataCenter, j);
        }
        return null;
    }
}
