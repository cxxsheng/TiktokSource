package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Q1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668000Q1z {
    public static InterfaceC314510CEk LIZJ(Long l) {
        InterfaceC1702406ep<InterfaceC314510CEk> interfaceC1702406epZk1;
        InterfaceC1162704Zy<InterfaceC314510CEk> interfaceC1162704ZyAl1;
        if (C0Q6W.LJJZZIII()) {
            C667990Q1y c667990Q1yLIZ = LIZ(l);
            if (c667990Q1yLIZ == null || (interfaceC1162704ZyAl1 = c667990Q1yLIZ.al1()) == null) {
                return null;
            }
            return interfaceC1162704ZyAl1.getValue();
        }
        C667990Q1y c667990Q1yLIZ2 = LIZ(l);
        if (c667990Q1yLIZ2 == null || (interfaceC1702406epZk1 = c667990Q1yLIZ2.Zk1()) == null) {
            return null;
        }
        return interfaceC1702406epZk1.getValue();
    }

    @JvmStatic
    public static C667990Q1y LIZ(Long l) {
        C667990Q1y c667990Q1y;
        String strRelease;
        C667990Q1y c667990Q1y2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoBl1;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162704Zy<IRoom> interactionDataPrepared;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoBl12;
        if (C668130Q2m.LIZ.getValue().booleanValue()) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF("MultiLinkDynamicContext");
            if (c1627510sLSLJFF instanceof C667990Q1y) {
                c667990Q1y = (C667990Q1y) c1627510sLSLJFF;
            } else {
                c667990Q1y = null;
            }
            if (!C668140Q2n.LIZ.getValue().booleanValue() || l == null || l.longValue() <= 0) {
                strRelease = "MultiLinkDynamicFeedContext";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MultiLinkDynamicFeedContext_");
                sb.append(l);
                strRelease = StringBuilderCache.release(sb);
            }
            C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(strRelease);
            if (c1627510sLSLJFF2 == null) {
                c1627510sLSLJFF2 = C183P.LJFF("MultiLinkDynamicFeedContext");
            }
            if (c1627510sLSLJFF2 instanceof C667990Q1y) {
                c667990Q1y2 = (C667990Q1y) c1627510sLSLJFF2;
            } else {
                c667990Q1y2 = null;
            }
            if (c667990Q1y != null && (interfaceC1702306eoBl12 = c667990Q1y.bl1()) != null && !interfaceC1702306eoBl12.getValue().booleanValue()) {
                return c667990Q1y;
            }
            if (c667990Q1y2 == null || (interfaceC1702306eoBl1 = c667990Q1y2.bl1()) == null || !interfaceC1702306eoBl1.getValue().booleanValue() || ((roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L)) != null && (interactionDataPrepared = roomDataContext.getInteractionDataPrepared()) != null && interactionDataPrepared.getValue() != null)) {
                return null;
            }
            return c667990Q1y2;
        }
        C1627510sLS c1627510sLSLJFF3 = C183P.LJFF(C0Q32.class);
        if (!(c1627510sLSLJFF3 instanceof C667990Q1y)) {
            return null;
        }
        return (C667990Q1y) c1627510sLSLJFF3;
    }
}
