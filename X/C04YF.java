package X;

import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.04YF, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04YF {
    @JvmStatic
    public static MiddlewareRoomContext LIZ(long j, DataCenter dataCenter) {
        Integer numValueOf;
        C1627510sLS c1627510sLS = null;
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
            C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(Long.valueOf(j));
            if (!(c1627510sLSLJFF2 instanceof MiddlewareRoomContext)) {
                c1627510sLSLJFF2 = null;
            }
            MiddlewareRoomContext middlewareRoomContext2 = (MiddlewareRoomContext) c1627510sLSLJFF2;
            if (middlewareRoomContext2 == null) {
                C1627510sLS c1627510sLSLJFF3 = C183P.LJFF(MiddlewareRoomContext.class);
                if (c1627510sLSLJFF3 instanceof MiddlewareRoomContext) {
                    c1627510sLS = c1627510sLSLJFF3;
                }
                return (MiddlewareRoomContext) c1627510sLS;
            }
            return middlewareRoomContext2;
        }
        return middlewareRoomContext;
    }
}
