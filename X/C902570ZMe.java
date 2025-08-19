package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.interactivity.api.seek.EpisodeInteractivityTracer;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0ZMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902570ZMe {
    @JvmStatic
    public static final long LIZIZ(DataCenter dataCenter) {
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        C04W4 value;
        if (dataCenter == null || (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) == null || (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) == null) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1162204Zt<C04W4> interfaceC1162204ZtQ9 = roomDataContext.q9();
        if (interfaceC1162204ZtQ9 == null || (value = interfaceC1162204ZtQ9.getValue()) == null) {
            return 0L;
        }
        return value.LIZ + (jCurrentTimeMillis - value.LIZIZ);
    }

    @JvmStatic
    public static final boolean LIZJ(DataCenter dataCenter) {
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        boolean zBooleanValue = false;
        if (dataCenter == null) {
            return false;
        }
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) != null && (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter)) != null) {
            Boolean bool = c1718006hLProvideContext.b;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check isPlaying: ");
            sb.append(zBooleanValue);
            EpisodeInteractivityTracer.LIZJ(StringBuilderCache.release(sb));
        }
        return zBooleanValue;
    }

    @JvmStatic
    public static final boolean LIZ(DataCenter dataCenter) {
        InterfaceC1591810rPs roomDataContext;
        IVSPlayerService iVSPlayerService;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        boolean z = true;
        if (dataCenter == null) {
            return true;
        }
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) != null && (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter)) != null) {
            if (!roomDataContext.x0() || c1718006hLProvideContext.pl1().getValue().longValue() <= 0 || c1718006hLProvideContext.bl1().getValue().longValue() <= 0 || c1718006hLProvideContext.pl1().getValue().longValue() - c1718006hLProvideContext.bl1().getValue().longValue() <= C902560ZMd.LIZ.getValue().intValue() * 1000) {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check canStartSeekMessageFetchInFirstShow: ");
            sb.append(z);
            EpisodeInteractivityTracer.LIZJ(StringBuilderCache.release(sb));
        }
        return z;
    }
}
