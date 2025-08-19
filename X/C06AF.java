package X;

import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06AF, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06AF {
    public static final boolean LIZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LIZIZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        IRoom iRoomMiddlewareRoom;
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
        if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null && iRoomMiddlewareRoom.isMediaRoom() && !LIZ(middlewareBaseLayerContext)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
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
