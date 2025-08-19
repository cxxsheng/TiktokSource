package X;

import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06DN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06DN {
    public static final boolean LIZIZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        return !LIZJ(middlewareBaseLayerContext);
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
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public static final boolean LIZLLL(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        IRoom iRoomLJ = LJ(middlewareBaseLayerContext);
        if (iRoomLJ != null) {
            return iRoomLJ.isMergeVSRoom();
        }
        return false;
    }

    public static final IRoom LJ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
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
        if (iRoom != null && iRoom.getId() > 0) {
            return iRoom;
        }
        return iRoom2;
    }
}
