package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPlatformComponentsData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomTitle;

/* renamed from: X.06Fq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1619506Fq {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Room room) {
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomTitle roomTitle;
        Boolean boolValueOf;
        if (room != null && (roomPlatformComponentsData = room.roomPlatformComponentsData) != null && (roomTitle = roomPlatformComponentsData.getRoomTitle()) != null && (boolValueOf = Boolean.valueOf(roomTitle.getPortraitShow())) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }
}
