package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.0POf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648300POf {
    public static C0PCZ LIZIZ() {
        InterfaceC1702406ep<C0PCZ> interfaceC1702406epZk1;
        C648350POk c648350POkLIZ = LIZ();
        if (c648350POkLIZ != null && (interfaceC1702406epZk1 = c648350POkLIZ.Zk1()) != null) {
            return interfaceC1702406epZk1.getValue();
        }
        return null;
    }

    public static C648350POk LIZ() {
        C648350POk c648350POk;
        C648350POk c648350POk2;
        InterfaceC1162704Zy<IRoom> interactionDataPrepared;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("VideoChorusDataContext");
        if (c1627510sLSLJFF instanceof C648350POk) {
            c648350POk = (C648350POk) c1627510sLSLJFF;
        } else {
            c648350POk = null;
        }
        C1627510sLS c1627510sLSLJFF2 = C183P.LJFF("VideoChorusFeedDataContext");
        if (c1627510sLSLJFF2 instanceof C648350POk) {
            c648350POk2 = (C648350POk) c1627510sLSLJFF2;
        } else {
            c648350POk2 = null;
        }
        if (c648350POk != null && !c648350POk.al1().getValue().booleanValue()) {
            return c648350POk;
        }
        if (c648350POk2 == null || !c648350POk2.al1().getValue().booleanValue() || ((interactionDataPrepared = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L).getInteractionDataPrepared()) != null && interactionDataPrepared.getValue() != null)) {
            return null;
        }
        return c648350POk2;
    }
}
