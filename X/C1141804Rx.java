package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.04Rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1141804Rx {
    public static final Map<Long, Long> LIZ = new LinkedHashMap();
    public static boolean LIZIZ;
    public static long LIZJ;

    public static boolean LIZ(Room room) {
        User owner;
        long jLongValue;
        if (room == null) {
            return false;
        }
        long roomId = room.getRoomId();
        if (!C1141904Ry.LIZ.getValue().booleanValue() || LIZIZ || (owner = room.getOwner()) == null || !owner.isFollowing()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZJ;
        Map<Long, Long> map = LIZ;
        Long lValueOf = Long.valueOf(roomId);
        Long l = (Long) ((LinkedHashMap) map).get(Long.valueOf(roomId));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        map.put(lValueOf, Long.valueOf(jLongValue + jCurrentTimeMillis));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((Number) entry.getValue()).longValue() > 30000) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.size() <= 0 || !C04WQ.LJFF) {
            return false;
        }
        return true;
    }
}
