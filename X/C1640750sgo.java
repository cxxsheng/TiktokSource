package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import java.util.LinkedHashMap;

/* renamed from: X.0sgo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640750sgo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j) {
        IRoom iRoomK6;
        String anchorId;
        IBaseUser iBaseUserLZ0;
        String idString;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("status_code", 0);
        linkedHashMap.put("status", 0);
        linkedHashMap.put("source_type", Integer.valueOf(i));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("duration", Long.valueOf(j));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1636430sZq interfaceC1636430sZq = (InterfaceC1636430sZq) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1636450sZs.class);
        C07VH c07vh = null;
        if (interfaceC1636430sZq != null) {
            iRoomK6 = interfaceC1636430sZq.k6();
        } else {
            iRoomK6 = null;
        }
        if (!(iRoomK6 instanceof IRoom)) {
            iRoomK6 = null;
        }
        String str = "";
        if (iRoomK6 != null) {
            linkedHashMap3.put("room_id", Long.valueOf(iRoomK6.getId()));
            String anchorId2 = iRoomK6.getAnchorId();
            if (anchorId2 == null) {
                anchorId2 = "";
            }
            linkedHashMap3.put("anchor_id", anchorId2);
        }
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            c07vh = (C07VH) ScopeManager.LJFF(giftScopeLIZIZ, InterfaceC1640760sgp.class);
        }
        InterfaceC1640760sgp interfaceC1640760sgp = (InterfaceC1640760sgp) c07vh;
        if (interfaceC1640760sgp != null && (iBaseUserLZ0 = interfaceC1640760sgp.lZ0()) != null && (idString = iBaseUserLZ0.getIdString()) != null) {
            str = idString;
        } else if (iRoomK6 != null && (anchorId = iRoomK6.getAnchorId()) != null) {
            str = anchorId;
        }
        linkedHashMap3.put("to_anchor_id", str);
        String strLIZ = C1640780sgr.LIZ("ttlive_asset_list_status");
        C1640980shB c1640980shB = new C1640980shB();
        c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
        new C406200FpX(c1640980shB.LIZ).LIZIZ(linkedHashMap);
        new C406200FpX(c1640980shB.LIZIZ).LIZIZ(linkedHashMap2);
        new C406200FpX(c1640980shB.LIZJ).LIZIZ(linkedHashMap3);
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
    }
}
