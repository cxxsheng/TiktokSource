package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;

/* renamed from: X.0CF8, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CF8 extends BaseMonitor {
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        C1461700o21.LIZ("ttlive_pk_open_api");
        C1461700o21.LIZIZ("ttlive_pk_open_api");
        C1461700o21.LIZ("ttlive_pk_finish_api");
        C1461700o21.LIZIZ("ttlive_pk_finish_api");
        C1461700o21.LIZ("ttlive_pk_stats_api");
        C1461700o21.LIZIZ("ttlive_pk_stats_api");
        C1461700o21.LIZ("ttlive_pk_sei_api");
        C1461700o21.LIZIZ("ttlive_pk_sei_api");
        C1461700o21.LIZ("ttlive_pk_permission_api");
        C1461700o21.LIZIZ("ttlive_pk_permission_api");
        LIZ = C1461700o21.LIZ("ttlive_interact_plugin_api");
        LIZIZ = C1461700o21.LIZIZ("ttlive_interact_plugin_api");
    }

    public static boolean LJIIZILJ(String str) {
        List list = (List) C0Q6W.q4.getValue(null, C0Q6W.LIZ[507]);
        if (!Lists.isEmpty(list) && list.contains(str)) {
            return true;
        }
        return false;
    }

    public static void LJIL(Map map) {
        map.put("event", "rtc_mix_sei");
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            map.put("room_id", currentRoom.getIdStr());
            map.put("anchor_id", currentRoom.getOwnerUserIdString());
        }
        LiveTraceLogger.inst().LJIIJJI("ttlive_link", map);
    }

    public static void LJJIFFI(String str, Map<String, Object> map) {
        if (LJIIZILJ(str)) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("event", str);
        map2.putAll(map);
        C936910aNa.LJII("ttlive_interact_event_api_all", 1, map2);
    }

    public static void LJJ(int i, long j) throws JSONException {
        HashMap map = new HashMap();
        map.put("pluginName", "live_resource");
        map.put("duration", Long.valueOf(j));
        map.put("pre_load_strategy", Integer.valueOf(i));
        C936910aNa.LJIIIZ(1, LIZIZ, 0L, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJ(String str, Map<String, Object> map) {
        boolean zEquals;
        if (LJIIZILJ(str)) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("event", str);
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user();
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null && iMiddlewareUserCenterUser != null) {
            map.put("room_id", currentRoom.getIdStr());
            map.put("anchor_id", currentRoom.getOwnerUserIdString());
            zEquals = Objects.equals(currentRoom.getOwnerUserIdString(), iMiddlewareUserCenterUser.getCurrentUserIdStr());
        } else {
            zEquals = false;
        }
        C936910aNa.LJII("ttlive_interact_event_api_all", C0CBN.LIZ(((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentScene(), str, zEquals), map);
        LiveTraceLogger.inst().LJIIJJI("ttlive_link", map);
    }

    public static void LJJI(String str, Throwable th) {
        if (LJIIZILJ(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("message", th.getMessage());
        map.put("event", str);
        StringBuilder sb = new StringBuilder();
        if (th.getStackTrace() != null) {
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("\t\t");
                sb2.append(stackTraceElement.toString());
                sb.append(StringBuilderCache.release(sb2));
            }
        }
        map.put("trace", sb.toString());
        C936910aNa.LJII("ttlive_interact_event_api_all", 1, map);
    }

    public static void LJIJJLI(String str, Map<String, Object> map, C0C9E c0c9e) {
        map.put("event", str);
        map.put("channel_id", Long.valueOf(c0c9e.getChannelId()));
        map.put("interact_id", c0c9e.getInteractId());
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            map.put("room_id", currentRoom.getIdStr());
            map.put("anchor_id", currentRoom.getOwnerUserIdString());
        }
        LiveTraceLogger.inst().LJIIJJI("ttlive_link", map);
    }

    public static void LJIJI(String str, Map<String, Object> map, C0C9E c0c9e, long j) {
        boolean zEquals;
        if (LJIIZILJ(str)) {
            return;
        }
        map.put("event", str);
        map.put("channel_id", Long.valueOf(c0c9e.getChannelId()));
        map.put("interact_id", c0c9e.getInteractId());
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user();
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null && iMiddlewareUserCenterUser != null) {
            map.put("room_id", currentRoom.getIdStr());
            map.put("anchor_id", currentRoom.getOwnerUserIdString());
            zEquals = Objects.equals(currentRoom.getOwnerUserIdString(), iMiddlewareUserCenterUser.getCurrentUserIdStr());
        } else {
            zEquals = false;
        }
        C936910aNa.LJIIIZ(C0CBN.LIZ(((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentScene(), str, zEquals), "ttlive_interact_event_api_all", j, map);
        LiveTraceLogger.inst().LJIIJJI("ttlive_link", map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJJ(String str, Map<String, Object> map, C0C9E c0c9e, boolean z) {
        boolean zEquals;
        if (LJIIZILJ(str)) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("event", str);
        map.put("channel_id", Long.valueOf(c0c9e.getChannelId()));
        map.put("interact_id", c0c9e.getInteractId());
        if (z) {
            map.put("rtc_info", c0c9e.getRtcInfo());
        }
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user();
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null && iMiddlewareUserCenterUser != null) {
            map.put("room_id", currentRoom.getIdStr());
            map.put("anchor_id", currentRoom.getOwnerUserIdString());
            zEquals = Objects.equals(currentRoom.getOwnerUserIdString(), iMiddlewareUserCenterUser.getCurrentUserIdStr());
        } else {
            zEquals = false;
        }
        C936910aNa.LJII("ttlive_interact_event_api_all", C0CBN.LIZ(((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentScene(), str, zEquals), map);
        LiveTraceLogger.inst().LJIIJJI("ttlive_link", map);
    }
}
