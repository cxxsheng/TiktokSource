package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0o2P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461940o2P {
    @JvmStatic
    public static ShelfInfo LIZIZ() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        AbstractC1461890o2K abstractC1461890o2KLIZ = LIZ();
        if (abstractC1461890o2KLIZ != null && (interfaceC1162704ZyZk1 = abstractC1461890o2KLIZ.Zk1()) != null) {
            return interfaceC1162704ZyZk1.getValue();
        }
        return null;
    }

    @JvmStatic
    public static AbstractC1461890o2K LIZ() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            return (AbstractC1461890o2K) C1461920o2N.LIZ(C1469760oF1.class);
        }
        return (AbstractC1461890o2K) C1461920o2N.LIZ(C1462200o2p.class);
    }
}
