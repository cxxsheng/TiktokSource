package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;

/* renamed from: X.04RE, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04RE {
    public static void LIZ(int i, String str, long j, Map map) {
        String currentUserIdStr;
        String str2;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
        String str3 = "";
        if (!(filter instanceof IMiddlewareRoomFilter)) {
            currentUserIdStr = "";
            str2 = "";
        } else {
            IMiddlewareRoomFilter iMiddlewareRoomFilter = (IMiddlewareRoomFilter) filter;
            if (!iMiddlewareRoomFilter.getMap().containsKey("room_id")) {
                str2 = "";
            } else {
                str2 = iMiddlewareRoomFilter.getMap().get("room_id");
            }
            if (iMiddlewareRoomFilter.getMap().containsKey("anchor_id")) {
                str3 = iMiddlewareRoomFilter.getMap().get("anchor_id");
            }
            currentUserIdStr = iMiddlewareRoomFilter.getCurrentUserIdStr();
        }
        map.put("event", str);
        map.put("interval", Long.valueOf(j));
        map.put("room_id", str2);
        map.put("anchor_id", str3);
        map.put("user_id", currentUserIdStr);
        C936910aNa.LJII("ttlive_room_ping_audience", i, map);
    }
}
