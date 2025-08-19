package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0msU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417350msU extends AbstractC1409620mg1<C1417360msV, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean zBooleanValue;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1417360msV params = (C1417360msV) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean boolLIZ = params.LIZ();
        if (boolLIZ != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.J9.LIZ(roomContextLIZLLL, RoomContext.S9[57])) != null) {
            interfaceC1162304Zu.setValue(Boolean.valueOf(zBooleanValue));
        }
        finishWithSuccess();
    }
}
