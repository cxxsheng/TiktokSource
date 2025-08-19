package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.bytedance.common.utility.Lists;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Ahv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274080Ahv {
    public static Room LIZ(long j) {
        LiveRoomListDataSource liveRoomListDataSource = LiveRoomListDataSource.LIZIZ;
        if (liveRoomListDataSource.getLiveRoomListProvider() != null && liveRoomListDataSource.getLiveRoomListProvider().LJJIIJ() != null) {
            Room roomLIZIZ = LIZIZ(j, liveRoomListDataSource.getLiveRoomListProvider().LJJIIJ());
            if (roomLIZIZ == null) {
                return LIZIZ(j, liveRoomListDataSource.getLiveRoomListProvider().LJJIII());
            }
            return roomLIZIZ;
        }
        return null;
    }

    public static Room LIZIZ(long j, List list) {
        if (Lists.isEmpty(list)) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Room room = (Room) it.next();
            if (room.getId() == j) {
                return room;
            }
        }
        return null;
    }
}
