package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20869116ek {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, String inviteeId, boolean z) {
        String str;
        Object obj;
        String str2;
        String strLIZ;
        String strLJIIZILJ;
        String anchorId;
        String strLJIIZILJ2;
        String strLIZ2;
        Long lValueOf;
        String requestId;
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(inviteeId, "inviteeId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("invite_type", "anchor");
        String str3 = "relink_team";
        if (z) {
            str = "relink_team";
        } else {
            str = "relink_tab";
        }
        linkedHashMap.put("source", str);
        if (z) {
            obj = "relink_team";
        } else {
            obj = "relink_player";
        }
        linkedHashMap.put("connection_type", obj);
        String str4 = "";
        if (i != 2) {
            str2 = "";
        } else {
            str2 = "manual_nlink";
        }
        linkedHashMap.put("connection_sub_type", str2);
        linkedHashMap.put("invited_cnt", String.valueOf(i2));
        linkedHashMap.put("npk_link_type", "single");
        linkedHashMap.put("invite_mode", "connection");
        String strValueOf = "0";
        linkedHashMap.put("is_oncemore", "0");
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ = "";
        }
        linkedHashMap.put("anchor_connect_status", strLIZ);
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJJJJZI2.LJIIZILJ();
        }
        linkedHashMap.put("room_status", strLJIIZILJ);
        linkedHashMap.put("audience_connect_cnt", "0");
        linkedHashMap.put("anchor_connection_type", "invite");
        InterfaceC1487320ohL interfaceC1487320ohL = C20897716jM.a;
        if (interfaceC1487320ohL == null || (roomContext = interfaceC1487320ohL.getRoomContext()) == null || (room = roomContext.getRoom()) == null || (value = room.getValue()) == null || (anchorId = value.getAnchorId()) == null) {
            anchorId = "";
        }
        linkedHashMap.put("inviter_id", anchorId);
        linkedHashMap.put("invitee_id", inviteeId);
        if (!z) {
            str3 = "relink_player";
        }
        linkedHashMap.put("invitee_list", str3);
        C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI3 == null) {
            strLJIIZILJ2 = "";
        } else {
            strLJIIZILJ2 = c20900016jjLJJJJZI3.LJIIZILJ();
        }
        linkedHashMap.put("invitee_room_status", strLJIIZILJ2);
        C20900016jj c20900016jjLJJJJZI4 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI4 == null || (strLIZ2 = c20900016jjLJJJJZI4.LIZ()) == null) {
            strLIZ2 = "";
        }
        linkedHashMap.put("invitee_connect_cnt", strLIZ2);
        InterfaceC20919816mv interfaceC20919816mvLJFF = C20901916k2.LJFF();
        if (interfaceC20919816mvLJFF != null && (requestId = interfaceC20919816mvLJFF.getRequestId()) != null) {
            str4 = requestId;
        }
        linkedHashMap.put("request_id", str4);
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        Long lValueOf2 = null;
        if (c20903816kLLJIIIZ != null) {
            lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("channel_id", String.valueOf(lValueOf));
        if (C20903616kJ.LIZLLL()) {
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null) {
                lValueOf2 = Long.valueOf(c20903316kGLJJJJIZL.LJIIJJI());
            }
            strValueOf = String.valueOf(lValueOf2);
        }
        linkedHashMap.put("pk_id", strValueOf);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
