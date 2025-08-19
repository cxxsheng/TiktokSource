package X;

import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1619206Fn {
    public static final boolean LJFF(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        return !LJIIIIZZ(middlewareBaseLayerContext);
    }

    public static final boolean LIZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LIZJ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LIZLLL(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        Room roomLJIIJ = LJIIJ(middlewareBaseLayerContext);
        if (roomLJIIJ != null && roomLJIIJ.isMediaRoom() && !LIZJ(middlewareBaseLayerContext)) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_longer_video_within_live_type", (String) Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LJII(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        if (!LIZLLL(middlewareBaseLayerContext) && !LJIIIZ(middlewareBaseLayerContext)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIIZZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public static final Room LJIIJ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
        if (dataCenter == null) {
            return null;
        }
        return (Room) dataCenter.get("data_room", (String) null);
    }

    public static final MiddlewareRoomContext LJIIJJI(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        C04YF c04yf = MiddlewareRoomContext.y8;
        DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
        c04yf.getClass();
        return C04YF.LIZ(0L, dataCenter);
    }

    public static final boolean LIZIZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        IRoom iRoom;
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
        if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) != null && iRoom.isMediaRoom() && !LIZ(middlewareBaseLayerContext)) {
            return true;
        }
        return false;
    }

    public static final boolean LJI(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJn1;
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        if (!C1616906Eq.LIZ(middlewareBaseLayerContext)) {
            C04YF c04yf = MiddlewareRoomContext.y8;
            DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
            c04yf.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
            if (middlewareRoomContextLIZ != null && (interfaceC1162204ZtJn1 = middlewareRoomContextLIZ.Jn1()) != null && interfaceC1162204ZtJn1.getValue().booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIIIZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        IRoom iRoom;
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
        IRoom iRoom2 = null;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room");
        } else {
            iRoom = null;
        }
        DataCenter dataCenter2 = middlewareBaseLayerContext.getDataCenter();
        if (dataCenter2 != null) {
            iRoom2 = (IRoom) dataCenter2.get("data_prepare_room");
        }
        if (iRoom == null || iRoom.getId() <= 0) {
            iRoom = iRoom2;
        }
        if (iRoom != null) {
            return iRoom.isMergeVSRoom();
        }
        return false;
    }
}
