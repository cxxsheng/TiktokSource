package X;

import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.04YG, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04YG {
    @JvmStatic
    public final RoomContext LIZIZ(DataCenter dataCenter) {
        return LIZLLL(this, dataCenter, 0L, 2);
    }

    @JvmStatic
    public static RoomContext LIZ(long j, DataCenter dataCenter) {
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(j, dataCenter);
        if (middlewareRoomContextLIZ instanceof RoomContext) {
            return (RoomContext) middlewareRoomContextLIZ;
        }
        return null;
    }

    @JvmStatic
    public static RoomContext LIZJ(DataCenter dataCenter, String str) {
        Integer numValueOf;
        MiddlewareRoomContext.y8.getClass();
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(numValueOf);
        if (!(c1627510sLSLJFF instanceof MiddlewareRoomContext)) {
            c1627510sLSLJFF = null;
        }
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) c1627510sLSLJFF;
        if (middlewareRoomContext == null) {
            C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(str);
            if (!(c1627510sLSLJFF2 instanceof MiddlewareRoomContext)) {
                c1627510sLSLJFF2 = null;
            }
            middlewareRoomContext = (MiddlewareRoomContext) c1627510sLSLJFF2;
        }
        if (!(middlewareRoomContext instanceof RoomContext)) {
            return null;
        }
        return (RoomContext) middlewareRoomContext;
    }

    public static /* synthetic */ RoomContext LIZLLL(C04YG c04yg, DataCenter dataCenter, long j, int i) {
        if ((i & 1) != 0) {
            dataCenter = null;
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        c04yg.getClass();
        return LIZ(j, dataCenter);
    }
}
