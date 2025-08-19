package X;

import android.util.Pair;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Ajh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275180Ajh {
    public static int LIZ() {
        if (C273540Ah3.LIZ.getValue().LIZJ()) {
            return -1;
        }
        return 1;
    }

    public static int LIZIZ() {
        Map<String, String> nQEParams = ((IMiddlewareHostApp) ServiceManager.getService(IHostApp.class)).getNQEParams();
        if (nQEParams != null && nQEParams.containsKey("net_effective_connection_type")) {
            return Integer.valueOf(nQEParams.get("net_effective_connection_type")).intValue();
        }
        return -1;
    }

    public static int LIZLLL() {
        Pair pair;
        IFeatureService iFeatureService;
        InterfaceC912590ZkM featureManager;
        int iLIZ;
        InterfaceC912590ZkM featureManager2;
        int i;
        int iLIZ2;
        C273540Ah3 c273540Ah3 = C273540Ah3.LIZ;
        C275210Ajk value = c273540Ah3.getValue();
        int iLJ = value.LJ();
        if (value.LJIIJ()) {
            double dLIZIZ = (LIZIZ() / Math.abs(8)) + iLJ;
            if (dLIZIZ >= 2.75d) {
                iLIZ2 = iLJ - LIZ();
            } else {
                iLIZ2 = iLJ;
            }
            if (dLIZIZ < 2.5d) {
                iLIZ2 += LIZ();
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(iLIZ2));
        } else {
            int i2 = -1;
            if (value.LJIIIZ()) {
                IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService2 == null || (featureManager2 = iFeatureService2.getFeatureManager()) == null || !LIZJ(((Long) featureManager2.getFeature("will_quit_room_id", 0L)).longValue())) {
                    pair = new Pair(Boolean.FALSE, Integer.valueOf(iLJ));
                } else {
                    if (((Boolean) featureManager2.getFeature("will_quit_room", Boolean.FALSE)).booleanValue()) {
                        if (!c273540Ah3.getValue().LIZIZ()) {
                            i2 = 1;
                        }
                        i = i2 + iLJ;
                    } else {
                        if (!c273540Ah3.getValue().LIZIZ()) {
                            i2 = 1;
                        }
                        i = iLJ - i2;
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i));
                }
            } else if (value.LJIIIIZZ()) {
                int iLIZIZ = LIZIZ();
                if (iLIZIZ < -1 || iLIZIZ > 8 || (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) == null || (featureManager = iFeatureService.getFeatureManager()) == null || !LIZJ(((Long) featureManager.getFeature("will_quit_room_id", 0L)).longValue())) {
                    pair = new Pair(Boolean.FALSE, Integer.valueOf(iLJ));
                } else {
                    if (((Boolean) featureManager.getFeature("will_quit_room", Boolean.FALSE)).booleanValue()) {
                        i2 = 1;
                    }
                    C275210Ajk value2 = c273540Ah3.getValue();
                    double dLJI = (((value2.LJI() * iLIZIZ) + (value2.LJFF() * i2)) / Math.abs(8)) + iLJ;
                    if (dLJI >= 2.5d) {
                        iLIZ = iLJ - LIZ();
                    } else {
                        iLIZ = iLJ;
                    }
                    if (dLJI <= 2.125d) {
                        iLIZ += LIZ();
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(iLIZ));
                }
            } else {
                pair = null;
            }
        }
        if (pair != null) {
            iLJ = ((Integer) pair.second).intValue();
            HashMap map = new HashMap();
            map.put("loadmore_type", "smart_loadmore");
            map.put("status", "0");
            map.put("compute_mode", Integer.valueOf(value.LIZ()));
            map.put("compute_result", pair.first);
            map.put("compute_size", pair.second);
            C2359291HGy.LIZLLL().sendLog("livesdk_inner_feed_loadmore", map, new C274780Aj3(), Room.class);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compute prefetch size= ");
        sb.append(iLJ);
        sb.append(", mode= ");
        sb.append(value.LIZ());
        ALogger.d("LoadMoreHelper", StringBuilderCache.release(sb));
        if (iLJ <= 0 && (iLJ = c273540Ah3.getValue().LJ()) <= 0) {
            return 2;
        }
        return iLJ;
    }

    public static boolean LIZJ(long j) {
        Room value;
        if (!C273540Ah3.LIZ.getValue().LIZLLL()) {
            return true;
        }
        RoomContext roomContextVo1 = RoomContext.vo1();
        if (roomContextVo1 != null && roomContextVo1.getRoom() != null && (value = roomContextVo1.getRoom().getValue()) != null && value.getRoomId() == j) {
            return true;
        }
        return false;
    }
}
