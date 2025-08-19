package X;

import com.bytedance.android.livesdk.interactivity.service.model.ICommunityMainRoom;
import com.bytedance.android.livesdkapi.depend.model.live.ClientComponent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomPlatformComponentsData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAvator;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPublicScreenInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGY, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGY {
    public static final ClientComponent LIZ(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        ICommunityMainRoom iCommunityMainRoom = (ICommunityMainRoom) iRoom.castToOrNull(ICommunityMainRoom.class);
        if (iCommunityMainRoom != null) {
            return iCommunityMainRoom.getClientComponentData();
        }
        return null;
    }

    public static final RoomPublicScreenInfo LIZIZ(IRoom iRoom) {
        IRoomPlatformComponentsData roomPlatformComponentsData;
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        ICommunityMainRoom iCommunityMainRoom = (ICommunityMainRoom) iRoom.castToOrNull(ICommunityMainRoom.class);
        if (iCommunityMainRoom != null && (roomPlatformComponentsData = iCommunityMainRoom.getRoomPlatformComponentsData()) != null) {
            return roomPlatformComponentsData.getPublicScreenInfo();
        }
        return null;
    }

    public static final RoomAvator LIZJ(IRoom iRoom) {
        IRoomPlatformComponentsData roomPlatformComponentsData;
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        ICommunityMainRoom iCommunityMainRoom = (ICommunityMainRoom) iRoom.castToOrNull(ICommunityMainRoom.class);
        if (iCommunityMainRoom != null && (roomPlatformComponentsData = iCommunityMainRoom.getRoomPlatformComponentsData()) != null) {
            return roomPlatformComponentsData.getRoomAvator();
        }
        return null;
    }
}
