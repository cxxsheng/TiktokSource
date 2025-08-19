package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.0POe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648290POe {
    public static C0PWJ LIZ() {
        C648340POj c648340POj;
        C648340POj c648340POj2;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("KtvJsbDataContext");
        if (c1627510sLSLJFF instanceof C648340POj) {
            c648340POj = (C648340POj) c1627510sLSLJFF;
        } else {
            c648340POj = null;
        }
        C1627510sLS c1627510sLSLJFF2 = C183P.LJFF("KtvJsbFeedDataContext");
        if (c1627510sLSLJFF2 instanceof C648340POj) {
            c648340POj2 = (C648340POj) c1627510sLSLJFF2;
        } else {
            c648340POj2 = null;
        }
        if (c648340POj == null || c648340POj.Zk1().getValue().booleanValue()) {
            if (c648340POj2 == null || !c648340POj2.Zk1().getValue().booleanValue()) {
                return null;
            }
            InterfaceC1162704Zy<IRoom> interactionDataPrepared = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L).getInteractionDataPrepared();
            if (interactionDataPrepared != null && interactionDataPrepared.getValue() != null) {
                return null;
            }
            c648340POj = c648340POj2;
        }
        InterfaceC1702506eq interfaceC1702506eq = (InterfaceC1702506eq) c648340POj.c.LIZ(c648340POj, C648340POj.e[1]);
        if (interfaceC1702506eq == null) {
            return null;
        }
        return (C0PWJ) interfaceC1702506eq.getValue();
    }
}
