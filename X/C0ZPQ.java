package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0ZPQ, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPQ {
    public static final InteractivityPlatformContext LIZ(DataCenter dataCenter) {
        ViewModel value;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epNa;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epNa = roomDataContext.Na()) != null) {
            value = interfaceC1702406epNa.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof InteractivityPlatformContext)) {
            return null;
        }
        return (InteractivityPlatformContext) value;
    }
}
