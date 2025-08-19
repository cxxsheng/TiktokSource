package X;

import com.bytedance.android.live.broadcast.viewmodel.AnchorStatusViewModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;

/* renamed from: X.07Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1902007Qh {
    public static final AnchorStatusViewModel LIZ(RoomContext roomContext) {
        InterfaceC1456140nt3 value;
        InterfaceC1702406ep<InterfaceC1456140nt3> interfaceC1702406epXn1;
        if (roomContext != null && (interfaceC1702406epXn1 = roomContext.Xn1()) != null) {
            value = interfaceC1702406epXn1.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof AnchorStatusViewModel)) {
            return null;
        }
        return (AnchorStatusViewModel) value;
    }
}
