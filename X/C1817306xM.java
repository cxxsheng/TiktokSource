package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06xM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1817306xM {
    public static BottomToolbarViewModel LIZ(DataCenter dataCenter) {
        ViewModel value;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epMl1;
        if (dataCenter == null) {
            return null;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epMl1 = roomContextLIZLLL.ml1()) != null) {
            value = interfaceC1702406epMl1.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof BottomToolbarViewModel)) {
            return null;
        }
        return (BottomToolbarViewModel) value;
    }
}
