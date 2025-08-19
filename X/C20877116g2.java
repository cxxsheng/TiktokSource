package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.16g2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20877116g2 {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;

    public final void LIZIZ(Map<String, String> map) {
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        String strLIZ;
        String strLIZJ;
        C20903816kL c20903816kLN;
        C20900016jj c20900016jjS0;
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (iRoomBaseSF0 = roomContext.sF0()) != null) {
            IRoom iRoom = (IRoom) iRoomBaseSF0;
            map.put("room_id", String.valueOf(iRoom.getId()));
            IBaseUser owner = iRoom.getOwner();
            Long lValueOf = null;
            if (owner != null) {
                strLIZ = C1639270seQ.LIZ(owner);
            } else {
                strLIZ = null;
            }
            map.put("anchor_id", String.valueOf(strLIZ));
            map.put("live_type", C916070Zpy.LIZ(iRoom.getStreamType()));
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
            if (interfaceC20901816k1 != null && (c20900016jjS0 = interfaceC20901816k1.s0()) != null) {
                strLIZJ = c20900016jjS0.LIZJ();
            } else {
                strLIZJ = "";
            }
            map.put("connection_type", strLIZJ);
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
            if (interfaceC20901816k12 != null && (c20903816kLN = interfaceC20901816k12.N()) != null) {
                lValueOf = Long.valueOf(c20903816kLN.LIZJ());
            }
            map.put("channel_id", String.valueOf(lValueOf));
        }
    }

    public C20877116g2(C20900616jp c20900616jp, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = c20900616jp;
    }

    public static void LIZ(Map map, C20906116ki c20906116ki) {
        Object obj;
        Object obj2;
        map.put("connection_enter_from", c20906116ki.LIZIZ.toString());
        boolean z = c20906116ki.LJIIIIZZ;
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("switch_channel", obj);
        map.put("match_type", String.valueOf(c20906116ki.LIZJ));
        map.put("invitee_list", c20906116ki.LIZLLL);
        if (!c20906116ki.LJIIIZ) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("multi_to_multi", obj2);
        if (!c20906116ki.LJI) {
            str = "0";
        }
        map.put("from_pk_multi_invite", str);
    }

    public final void LIZJ(String str, Map<String, String> map) {
        Object objCreateFailure;
        C20939316q4 c20939316q4X1;
        C20939316q4 c20939316q4X12;
        C20939316q4 c20939316q4X13;
        try {
            objCreateFailure = new JSONObject(MapsKt__MapsKt.toMap(map));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.ut.con84", "tra1e", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str2 = (String) ((LinkedHashMap) map).get("error_msg");
        C21223317um.LJ("ttlive_anchor_link_connect", str + ' ' + map, null);
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (c20939316q4X13 = interfaceC20901816k1.x1()) != null) {
            c20939316q4X13.LJI(jSONObject);
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
        if (interfaceC20901816k12 != null && (c20939316q4X12 = interfaceC20901816k12.x1()) != null) {
            c20939316q4X12.LIZJ(jSONObject);
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZIZ;
        if (interfaceC20901816k13 != null && (c20939316q4X1 = interfaceC20901816k13.x1()) != null) {
            c20939316q4X1.LJJIFFI(0, str, str2, jSONObject, null, null);
        }
    }
}
