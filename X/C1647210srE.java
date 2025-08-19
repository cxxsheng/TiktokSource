package X;

import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0srE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647210srE {
    public static final IMainRoom LIZJ(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        return (IMainRoom) iRoom.castToOrNull(IMainRoom.class);
    }

    public static final boolean LIZ(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        if (iRoom.getRoomAuthStatus() != null && !iRoom.getRoomAuthStatus().enableFansClub()) {
            return false;
        }
        return true;
    }

    public static final int LIZIZ(IRoom iRoom) {
        IMainRoomOthersData others;
        IGroupLiveData groupLiveData;
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        IMainRoom iMainRoom = (IMainRoom) iRoom.castToOrNull(IMainRoom.class);
        if (iMainRoom != null && (others = iMainRoom.getOthers()) != null && (groupLiveData = others.getGroupLiveData()) != null) {
            return groupLiveData.getCurrentGroupLiveMode();
        }
        return 0;
    }

    public static final boolean LIZLLL(IRoom iRoom) {
        IMainRoomOthersData others;
        IGroupLiveData groupLiveData;
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        IMainRoom iMainRoom = (IMainRoom) iRoom.castToOrNull(IMainRoom.class);
        if (iMainRoom != null && (others = iMainRoom.getOthers()) != null && (groupLiveData = others.getGroupLiveData()) != null) {
            return groupLiveData.mo323isGroupLive();
        }
        return false;
    }
}
