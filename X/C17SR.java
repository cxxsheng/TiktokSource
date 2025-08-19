package X;

import com.bytedance.android.live.profit.redpacket.RedPacketMissReason;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17SR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17SR {
    public static final String LIZJ() {
        IRoom iRoomK6;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
            IRoomCart roomCart = iRoomK6.getRoomCart();
            if (roomCart != null && roomCart.getShowCartExt() == 1) {
                return "ecom";
            }
            IMainRoom iMainRoomLIZJ = C1647210srE.LIZJ(iRoomK6);
            if (iMainRoomLIZJ != null && (sceneTypeInfo = iMainRoomLIZJ.getSceneTypeInfo()) != null && sceneTypeInfo.isLife()) {
                return "life";
            }
            if (iRoomK6.getLiveRoomMode() == 1) {
                return "game";
            }
            return "other";
        }
        return "other";
    }

    public static final String LIZIZ(int i, String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        if (activityId.length() > 0 && i == 0) {
            return "vou_money";
        }
        if (activityId.length() > 0 && i == 1) {
            return "vou_gift";
        }
        if (i == 0) {
            return "money";
        }
        if (i == 1) {
            return "gift";
        }
        return String.valueOf(i);
    }

    public static final String LJFF(long j, String str) {
        Map<String, String> mapLIZ;
        if (str != null) {
            try {
                C0CW8 c0cw8 = (C0CW8) new Gson().fromJson(str, C0CW8.class);
                if (c0cw8 == null || (mapLIZ = c0cw8.LIZ()) == null) {
                    return "";
                }
                String str2 = mapLIZ.get(String.valueOf(j));
                if (str2 == null) {
                    return "";
                }
                return str2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.red.red44", "obtmet1num1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public static final void LIZ(Map<String, String> map, C17SY c17sy, boolean z) {
        String str;
        String str2;
        map.put("room_type", LIZJ());
        String str3 = c17sy.LIZ;
        str3.toString();
        map.put("redpackage_id", str3);
        map.put("redpackage_content", LIZIZ(c17sy.LJII, c17sy.LJIILIIL));
        if (c17sy.LIZLLL.compareTo(C21075617St.g) > 0) {
            str = "countdown_five";
        } else {
            str = "immediate";
        }
        map.put("redpackage_type", str);
        map.put("biz_type_id", String.valueOf(c17sy.LJIIIIZZ));
        map.put("params_for_special", "tppp");
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_anchor", str2);
    }

    public static final void LJ(C17SY currentPacket, boolean z, RedPacketMissReason reason) {
        String str;
        Intrinsics.checkNotNullParameter(currentPacket, "currentPacket");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Pair[] pairArr = new Pair[3];
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("is_anchor", str);
        pairArr[1] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason.getReasonString());
        pairArr[2] = TuplesKt.to("redpackage_send_num", LJFF(currentPacket.LJIIIIZZ, currentPacket.LJIILL));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        LIZ(mapMutableMapOf, currentPacket, z);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_redpackage_grab_disappear", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void LIZLLL(String str, String str2, String str3, String str4) {
        boolean zBooleanValue;
        C17G4 roomContext;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (interfaceC1702306eoIsAnchor = roomContext.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_anchor", String.valueOf(zBooleanValue)), TuplesKt.to("is_success", "0"), TuplesKt.to("redpackage_prize_result", "nop"), TuplesKt.to("redpackage_type", "countdown_five"));
        mapMutableMapOf.put("redpackage_id_list", str);
        mapMutableMapOf.put("redpackage_content_list", str2);
        mapMutableMapOf.put("redpackage_cnt", str3);
        if (str4 != null) {
            mapMutableMapOf.put("redpackage_send_num_list", str4);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_redpackage_result_toast_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
