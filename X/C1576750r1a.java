package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.seek.EpisodeInteractivityTracer;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0r1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576750r1a {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final long LIZ(IRoom iRoom) {
        IEpisodeExtraInfo episodeExtra;
        Long id;
        if (iRoom != null && (episodeExtra = iRoom.getEpisodeExtra()) != null && (id = episodeExtra.getId()) != null) {
            return id.longValue();
        }
        return 0L;
    }

    public static void LIZJ(IBaseLiveMessage iBaseLiveMessage, DataCenter dataCenter) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        EpisodeInteractivityTracer.LIZ("insert real time message manager");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epLJIIL = roomDataContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.insertMessage(iBaseLiveMessage, true);
        }
    }

    @JvmStatic
    public static final void LIZIZ(IBaseLiveMessage iBaseLiveMessage, DataCenter dataCenter) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLa;
        IMessageManager value;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null) {
            if (roomDataContext.x0()) {
                LIZJ(iBaseLiveMessage, dataCenter);
                EpisodeInteractivityTracer.LIZ("insert seek time message manager");
                IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService2 != null && (roomDataContext2 = iRoomContextService2.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epLa = roomDataContext2.La()) != null && (value = interfaceC1702406epLa.getValue()) != null) {
                    value.insertMessage(iBaseLiveMessage, true);
                    return;
                }
                return;
            }
            LIZJ(iBaseLiveMessage, dataCenter);
        }
    }
}
