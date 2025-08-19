package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.07YR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07YR {
    public final IRoom LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public final List<C07YS> LJ;
    public long LJFF;

    public C07YR() {
        IRoom value;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String ownerUserIdString;
        String string;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        String currentUserIdStr = null;
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.LIZ = value;
        String str = "0L";
        this.LIZIZ = (value == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) ? "0L" : string;
        if (value != null && (ownerUserIdString = value.getOwnerUserIdString()) != null) {
            str = ownerUserIdString;
        }
        this.LIZJ = str;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        }
        this.LIZLLL = currentUserIdStr;
        this.LJ = new ArrayList();
        this.LJFF = 100L;
    }
}
