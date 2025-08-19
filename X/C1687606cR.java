package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06cR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1687606cR {
    public static C1687506cQ LIZ(DataCenter dataCenter) {
        C1687506cQ c1687506cQ;
        InterfaceC1702506eq interfaceC1702506eq;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        ViewModel viewModel = null;
        if (roomContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.b1.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[46])) != null) {
            viewModel = (ViewModel) interfaceC1702506eq.getValue();
        }
        if (!(viewModel instanceof C1687506cQ) || (c1687506cQ = (C1687506cQ) viewModel) == null) {
            return new C1687506cQ();
        }
        return c1687506cQ;
    }
}
