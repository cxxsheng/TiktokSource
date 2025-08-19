package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1532905sa {
    @JvmStatic
    public static C1640606Nt LIZ() {
        ViewModel value;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epFb;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (interfaceC1702406epFb = roomDataContext.fb()) != null) {
            value = interfaceC1702406epFb.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof C1640606Nt)) {
            return null;
        }
        return (C1640606Nt) value;
    }
}
