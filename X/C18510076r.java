package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.076r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18510076r {
    @JvmStatic
    public static final void LIZJ(final boolean z) {
        Single.create(new SingleOnSubscribe() { // from class: X.076k
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (z) {
                    ClearScreenLogUtils.Companion.LIZLLL(null, "slide_room", MapsKt__MapsKt.emptyMap());
                } else {
                    ClearScreenLogUtils.Companion.LJFF(null, "slide_room", MapsKt__MapsKt.emptyMap());
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    @JvmStatic
    public static final int LIZ(InterfaceC275220Ajl interfaceC275220Ajl) {
        long id;
        InterfaceC1162204Zt<Integer> cleanMode;
        InterfaceC275220Ajl realAction;
        IRoom curRoom;
        C04YG c04yg = RoomContext.R9;
        if (interfaceC275220Ajl != null && (realAction = interfaceC275220Ajl.getRealAction()) != null && (curRoom = realAction.getCurRoom()) != null) {
            id = curRoom.getId();
        } else {
            id = 0;
        }
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(id, null);
        if (roomContextLIZ != null && (cleanMode = roomContextLIZ.getCleanMode()) != null) {
            return cleanMode.getValue().intValue();
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZIZ(InterfaceC275220Ajl interfaceC275220Ajl) {
        long roomId;
        InterfaceC275220Ajl realAction;
        IRoom curRoom;
        C04YG c04yg = RoomContext.R9;
        if (interfaceC275220Ajl != null && (realAction = interfaceC275220Ajl.getRealAction()) != null && (curRoom = realAction.getCurRoom()) != null) {
            roomId = curRoom.getRoomId();
        } else {
            roomId = 0;
        }
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(roomId, null);
        if (roomContextLIZ != null) {
            return roomContextLIZ.e9;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZLLL(boolean z, InterfaceC275220Ajl interfaceC275220Ajl) {
        long roomId;
        InterfaceC275220Ajl realAction;
        IRoom curRoom;
        C04YG c04yg = RoomContext.R9;
        if (interfaceC275220Ajl != null && (realAction = interfaceC275220Ajl.getRealAction()) != null && (curRoom = realAction.getCurRoom()) != null) {
            roomId = curRoom.getRoomId();
        } else {
            roomId = 0;
        }
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(roomId, null);
        if (roomContextLIZ != null) {
            roomContextLIZ.e9 = z;
        }
    }

    @JvmStatic
    public static final boolean LJ(Room room, DataCenter dataCenter) {
        long roomId;
        if (CleanScreenABUtils.LIZ()) {
            C04YG c04yg = RoomContext.R9;
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(roomId, dataCenter);
            if (roomContextLIZ != null && roomContextLIZ.e9) {
                return true;
            }
            return false;
        }
        return false;
    }
}
