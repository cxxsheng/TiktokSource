package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZOT, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZOT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("AudienceRoomLabelUtils", msg);
    }

    public static boolean LIZ(DataCenter dataCenter) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Boolean bool;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null && bool.booleanValue()) {
            return false;
        }
        Boolean value = C0ZOU.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!value.booleanValue()) {
            return false;
        }
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
        if (middlewareRoomContextLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) middlewareRoomContextLIZ.x8.LIZ(middlewareRoomContextLIZ, MiddlewareRoomContext.z8[307])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }
}
