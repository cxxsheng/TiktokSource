package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287300B7t extends AbstractC287290B7s<JsonObject, JsonObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        InterfaceC1702406ep<InterfaceC1456140nt3> interfaceC1702406epXn1;
        InterfaceC1456140nt3 value;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epXn1 = roomContextLIZLLL.Xn1()) != null && (value = interfaceC1702406epXn1.getValue()) != null) {
            value.closePanel();
        }
    }
}
