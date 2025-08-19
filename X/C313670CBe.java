package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313670CBe {
    public static final C0CIP LIZ() {
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomInteractivityService(null, 0L);
    }

    public static final MiddlewareRoomContext LIZIZ() {
        MiddlewareRoomContext.y8.getClass();
        return C04YF.LIZ(0L, null);
    }

    public static final C0C62 LIZJ() {
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomMultiLinkService(null, 0L);
    }

    public static final InterfaceC1591810rPs LJ() {
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L);
    }

    public static final C0C62 LIZLLL(RealTimeChorusMainViewWidget realTimeChorusMainViewWidget) {
        Intrinsics.checkNotNullParameter(realTimeChorusMainViewWidget, "<this>");
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomMultiLinkService(realTimeChorusMainViewWidget.getRoomContext());
    }

    public static final InterfaceC1591810rPs LJFF(MiddlewareRoomWidget middlewareRoomWidget) {
        Intrinsics.checkNotNullParameter(middlewareRoomWidget, "<this>");
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(middlewareRoomWidget.getRoomContext());
    }

    public static final InterfaceC1591810rPs LJI(Long l, DataCenter dataCenter) {
        long jLongValue;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return iRoomContextService.getRoomDataContext(dataCenter, jLongValue);
    }
}
