package X;

import com.bytedance.android.livesdkapi.depend.model.live.LoadStrategy;
import com.bytedance.android.livesdkapi.depend.model.live.MorePanelData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;

/* renamed from: X.078D, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C078D {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Room room) {
        RoomOthersData roomOthersData;
        MorePanelData morePanelInfo;
        if (room != null && (roomOthersData = room.others) != null && (morePanelInfo = roomOthersData.getMorePanelInfo()) != null && morePanelInfo.getLoadStrategy() == LoadStrategy.RoomData.getValue()) {
            return true;
        }
        return false;
    }
}
