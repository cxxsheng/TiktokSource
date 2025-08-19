package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;

/* renamed from: X.0r4O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578490r4O {
    public static final InterfaceC1580710r7y LIZ(RoomContext roomContext) {
        ViewModel value;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epSl1;
        if (roomContext != null && (interfaceC1702406epSl1 = roomContext.Sl1()) != null) {
            value = interfaceC1702406epSl1.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof InterfaceC1580710r7y)) {
            return null;
        }
        return (InterfaceC1580710r7y) value;
    }
}
