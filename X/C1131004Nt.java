package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.04Nt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1131004Nt {
    public static C1808506vw LIZ(DataCenter dataCenter) {
        ViewModel value;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epZm1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epZm1 = roomContextLIZLLL.zm1()) != null) {
            value = interfaceC1702406epZm1.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof C1808506vw)) {
            return null;
        }
        return (C1808506vw) value;
    }
}
