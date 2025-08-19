package X;

import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AtT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281240AtT {
    @JvmStatic
    public static C281230AtS LIZJ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("PreRoomInfoContext");
        if (!(c1627510sLSLJFF instanceof C281230AtS)) {
            c1627510sLSLJFF = null;
        }
        return (C281230AtS) c1627510sLSLJFF;
    }

    @JvmStatic
    public static HashMap LIZIZ() {
        int i;
        Pair[] pairArr = new Pair[2];
        C281230AtS c281230AtSLIZJ = LIZJ();
        if (c281230AtSLIZJ != null) {
            i = c281230AtSLIZJ.b;
        } else {
            i = -1;
        }
        int i2 = 0;
        pairArr[0] = TuplesKt.to("pre_room_orientation", String.valueOf(i));
        C281230AtS c281230AtSLIZJ2 = LIZJ();
        if (c281230AtSLIZJ2 != null && c281230AtSLIZJ2.e) {
            i2 = 1;
        }
        pairArr[1] = TuplesKt.to("is_support_landscape", String.valueOf(i2));
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    @JvmStatic
    public static C281260AtV LIZ(RoomSession roomSession) {
        StreamUrlExtra streamUrlExtra;
        int width;
        int height;
        Pair<Integer, Integer> videoSize;
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        Room room = roomSession.LJLLLLLL;
        if (room != null) {
            streamUrlExtra = room.getStreamUrlExtra();
        } else {
            streamUrlExtra = null;
        }
        boolean z = false;
        if (streamUrlExtra != null) {
            width = streamUrlExtra.getWidth();
        } else {
            width = 0;
        }
        Integer numValueOf = Integer.valueOf(width);
        if (streamUrlExtra != null) {
            height = streamUrlExtra.getHeight();
        } else {
            height = 0;
        }
        Pair<Integer, Integer> pair = new Pair<>(numValueOf, Integer.valueOf(height));
        long j = roomSession.LJIIL;
        String str = roomSession.LJIILJJIL;
        ILivePlayerClient iLivePlayerClientLJJIJ = roomSession.LJJIJ();
        if (iLivePlayerClientLJJIJ != null && (videoSize = iLivePlayerClientLJJIJ.getVideoSize()) != null) {
            pair = videoSize;
        }
        int iLJII = roomSession.LJII();
        if (room == null || room.getRoomAuthStatus() == null || room.getRoomAuthStatus().isEnableSwitchLandscape() || room.isPaidRoom()) {
            z = true;
        }
        return new C281260AtV(j, str, pair, iLJII, z);
    }

    @JvmStatic
    public static void LIZLLL(C281260AtV roomInfo) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        boolean z = false;
        if (roomInfo.LIZLLL == 1) {
            i = 0;
        } else {
            i = 1;
        }
        Pair<Integer, Integer> pair = roomInfo.LIZJ;
        int iIntValue = pair.getFirst().intValue();
        int iIntValue2 = pair.getSecond().intValue();
        if (LIZJ() != null) {
            LIZJ();
        }
        C281230AtS c281230AtSLIZJ = LIZJ();
        if (c281230AtSLIZJ != null) {
            C281230AtS c281230AtSLIZJ2 = LIZJ();
            if (c281230AtSLIZJ2 != null) {
                i2 = c281230AtSLIZJ2.d;
            } else {
                i2 = -1;
            }
            c281230AtSLIZJ.b = i2;
        }
        C281230AtS c281230AtSLIZJ3 = LIZJ();
        if (c281230AtSLIZJ3 != null) {
            c281230AtSLIZJ3.c = roomInfo.LIZ;
        }
        C281230AtS c281230AtSLIZJ4 = LIZJ();
        if (c281230AtSLIZJ4 != null) {
            c281230AtSLIZJ4.d = i;
        }
        C281230AtS c281230AtSLIZJ5 = LIZJ();
        if (c281230AtSLIZJ5 != null) {
            if (iIntValue > iIntValue2 && roomInfo.LJ) {
                z = true;
            }
            c281230AtSLIZJ5.e = z;
        }
        C281230AtS c281230AtSLIZJ6 = LIZJ();
        if (c281230AtSLIZJ6 != null) {
            c281230AtSLIZJ6.f = roomInfo;
        }
        String msg = roomInfo.toString();
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
