package X;

import com.bytedance.android.live.browser.jsbridge.base.StreamBottomOffsetResultModel;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0msY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417390msY extends AbstractC1414920moZ<JsonObject, StreamBottomOffsetResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0msZ] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Number numberValueOf;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StreamBottomOffsetResultModel streamBottomOffsetResultModel = new StreamBottomOffsetResultModel();
        streamBottomOffsetResultModel.LIZ(StreamBottomOffsetResultModel.Code.Success);
        ?? r4 = new Object() { // from class: X.0msZ

            @SerializedName("bottomOffset")
            public Number LIZ;

            public final void LIZ(Number number) {
                this.LIZ = number;
            }
        };
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) roomContextLIZLLL.R.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[34])) != null) {
            numberValueOf = Long.valueOf(((Number) interfaceC1162304Zu2.getValue()).longValue());
        } else {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL2.Q.LIZ(roomContextLIZLLL2, MiddlewareRoomContext.z8[33])) != null) {
                numberValueOf = (Number) interfaceC1162304Zu.getValue();
            } else {
                numberValueOf = 200L;
            }
        }
        r4.LIZ(numberValueOf);
        streamBottomOffsetResultModel.LIZIZ(r4);
        finishWithResult(streamBottomOffsetResultModel);
    }
}
