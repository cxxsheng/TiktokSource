package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05zX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1576005zX {
    @JvmStatic
    public static void LIZ(DataCenter dataCenter, C06OH behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null) {
            C1575905zW c1575905zW = new C1575905zW(1, behavior);
            List<C1575905zW> list = roomContextLIZLLL.z9;
            if (list != null) {
                list.add(c1575905zW);
                return;
            }
            InterfaceC1616790s4A<C1575905zW> interfaceC1616790s4AIo1 = roomContextLIZLLL.io1();
            if (interfaceC1616790s4AIo1 == null) {
                return;
            }
            interfaceC1616790s4AIo1.LIZ(c1575905zW);
        }
    }

    @JvmStatic
    public static void LIZIZ(DataCenter dataCenter, C06OH behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null) {
            C1575905zW c1575905zW = new C1575905zW(2, behavior);
            List<C1575905zW> list = roomContextLIZLLL.z9;
            if (list != null) {
                list.add(c1575905zW);
                return;
            }
            InterfaceC1616790s4A<C1575905zW> interfaceC1616790s4AIo1 = roomContextLIZLLL.io1();
            if (interfaceC1616790s4AIo1 == null) {
                return;
            }
            interfaceC1616790s4AIo1.LIZ(c1575905zW);
        }
    }
}
