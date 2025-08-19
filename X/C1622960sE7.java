package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0sE7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622960sE7 {
    public static InterfaceC1591810rPs LIZIZ(DataCenter dataCenter) {
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(dataCenter, 0L);
    }

    public static InterfaceC1622890sE0 LIZ(DataCenter dataCenter, int i) {
        if ((i & 1) != 0) {
            dataCenter = null;
        }
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getBottomToolbarService(dataCenter, 0L);
    }
}
