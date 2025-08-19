package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;

/* renamed from: X.05ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1472405ip<T> implements Observer {
    public static final C1472405ip<T> a = new C1472405ip<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Room currentRoom;
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        HashMap map = new HashMap();
        map.put("network_type", MiddlewareLiveLogger.LIZ());
        InterfaceC1591810rPs roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L);
        if (roomDataContext != null && (currentRoom = roomDataContext.getCurrentRoom()) != null) {
            map.putAll(C0C7G.LIZIZ(currentRoom));
        }
        middlewareLiveLoggerInst.sendLog("livesdk_backgroud_cut", map, IRoom.class, C274780Aj3.class);
    }
}
