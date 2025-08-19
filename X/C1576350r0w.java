package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576350r0w {
    public static final /* synthetic */ int LJIIL = 0;
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public boolean LJI;
    public long LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;

    @JvmStatic
    public static final void LIZIZ() {
        InterfaceC1702406ep<C1576350r0w> interfaceC1702406epG11;
        C1576350r0w value;
        Intrinsics.checkNotNullParameter(C1578090r3k.LIZ, "<this>");
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epG11 = interfaceC1583400rCJLIZ.G11()) != null && (value = interfaceC1702406epG11.getValue()) != null) {
            value.LJ++;
        }
    }

    public final void LIZ() {
        InterfaceC1591810rPs roomDataContext;
        if (!this.LJI) {
            return;
        }
        this.LJI = false;
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(System.currentTimeMillis() - this.LJII));
        map.put("comment_show_cnt", String.valueOf(this.LJIIIIZZ));
        map.put("other_comment_show_cnt", String.valueOf(this.LJIIIZ));
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && roomDataContext.isMediaRoom()) {
            map.put("is_media_room", ProfileManager.VERSION);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_comment_interflow_watch", map, IRoom.class, C274780Aj3.class);
    }
}
