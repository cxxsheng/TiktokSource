package X;

import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import com.bytedance.android.livesdkapi.distribution.RoomExitAction;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AwF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282960AwF {
    public boolean LIZ = true;
    public final Map<ExternalRoomExitReason, RoomExitAction> LIZIZ;
    public RoomExitAction LIZJ;
    public boolean LIZLLL;

    public C282960AwF() {
        ExternalRoomExitReason externalRoomExitReason = ExternalRoomExitReason.LIVE_DISTRIBUTION_EXIT;
        RoomExitAction roomExitAction = RoomExitAction.REMOVE_CONTAINER;
        this.LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(externalRoomExitReason, roomExitAction), TuplesKt.to(ExternalRoomExitReason.NORMAL, roomExitAction), TuplesKt.to(ExternalRoomExitReason.SLIDE, RoomExitAction.NO_ACTION), TuplesKt.to(ExternalRoomExitReason.LIVE_END, roomExitAction), TuplesKt.to(ExternalRoomExitReason.NEW_ROOM_CREATE, roomExitAction), TuplesKt.to(ExternalRoomExitReason.USER_PASSIVE_KICTOUT, roomExitAction), TuplesKt.to(ExternalRoomExitReason.USER_PROACTIVE_LEAVE, roomExitAction), TuplesKt.to(ExternalRoomExitReason.REPEAT_ENTER, roomExitAction), TuplesKt.to(ExternalRoomExitReason.ROOM_ERROR, roomExitAction));
        this.LIZJ = roomExitAction;
        this.LIZLLL = true;
    }

    public final RoomExitAction LIZ(ExternalRoomExitReason endReason) {
        Intrinsics.checkNotNullParameter(endReason, "endReason");
        RoomExitAction roomExitAction = this.LIZIZ.get(endReason);
        if (roomExitAction == null) {
            return RoomExitAction.REMOVE_CONTAINER;
        }
        return roomExitAction;
    }
}
