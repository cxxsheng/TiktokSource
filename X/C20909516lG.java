package X;

import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20909516lG {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;

    public final C20900016jj LIZJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.s0();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LIZIZ() {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20909516lG.LIZIZ():java.util.Map");
    }

    public final Map<String, String> LIZ() {
        C20910916lU c20910916lUT2;
        C20909616lH c20909616lH;
        LinkedHashMap linkedHashMap;
        long jLongValue;
        Object obj;
        Object obj2;
        AbstractC20915216mB abstractC20915216mBKT0;
        String str;
        boolean z;
        String strLJIILIIL;
        Integer numValueOf;
        InterfaceC20912116lg interfaceC20912116lgU1;
        Map<String, String> commonLogParams;
        C20893516ig c20893516igU2;
        Integer numValueOf2;
        C20893516ig c20893516igU22;
        InterfaceC20893416if interfaceC20893416ifLLLLLLZZ;
        InterfaceC1162204Zt<String> interfaceC1162204ZtFY0;
        String value;
        boolean z2;
        Object obj3;
        C20906116ki c20906116kiLJIIIZ;
        Object obj4;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ;
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        InterfaceC20912116lg interfaceC20912116lgU12;
        InterfaceC20912116lg interfaceC20912116lgU13;
        int iIntValue;
        InterfaceC20893416if interfaceC20893416ifLLLLLLZZ2;
        C20878416gF c20878416gFE01;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (c20910916lUT2 = interfaceC20901816k1.t2()) != null && (c20909616lH = c20910916lUT2.e) != null) {
            Boolean bool = c20909616lH.LIZIZ;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                linkedHashMap = new LinkedHashMap();
                InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
                if (interfaceC20901816k12 != null && (interfaceC20893416ifLLLLLLZZ2 = interfaceC20901816k12.LLLLLLZZ()) != null && (c20878416gFE01 = interfaceC20893416ifLLLLLLZZ2.E01()) != null) {
                    linkedHashMap.putAll(c20878416gFE01.LIZ());
                }
                linkedHashMap.put("pk_type", ProfileManager.VERSION);
                linkedHashMap.put("pk_mode", "npk");
                Long l = c20909616lH.LIZJ;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                linkedHashMap.put("pk_id", String.valueOf(jLongValue));
                linkedHashMap.put("is_transform", ProfileManager.VERSION);
                String str2 = "0";
                if (!c20909616lH.LJFF) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_oncemore", obj);
                Integer num = c20909616lH.LJI;
                if (num != null) {
                    linkedHashMap.put("pk_time", String.valueOf(num.intValue()));
                }
                String str3 = c20909616lH.LJII;
                if (str3 != null) {
                    linkedHashMap.put("invite_mode", str3);
                }
                String str4 = c20909616lH.LJIIIIZZ;
                if (str4 != null) {
                    linkedHashMap.put("theme", str4);
                }
                Integer num2 = c20909616lH.LJIIIZ;
                if (num2 != null) {
                    linkedHashMap.put("connection_anchor_cnt", String.valueOf(num2.intValue()));
                }
                HashMap<String, Integer> map = c20909616lH.LJ;
                int i = 0;
                boolean z3 = false;
                for (String str5 : map.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(str5, "next(...)");
                    Integer num3 = map.get(str5);
                    if (num3 != null && ((iIntValue = num3.intValue()) == 3 || iIntValue == 4)) {
                        z3 = true;
                    } else {
                        i++;
                    }
                }
                linkedHashMap.put("pk_anchor_cnt", String.valueOf(i));
                if (!z3) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                linkedHashMap.put("guest_in", obj2);
                InterfaceC20901816k1 interfaceC20901816k13 = this.LIZIZ;
                if (interfaceC20901816k13 != null && (interfaceC20912116lgU13 = interfaceC20901816k13.U1()) != null) {
                    abstractC20915216mBKT0 = interfaceC20912116lgU13.kT0();
                } else {
                    abstractC20915216mBKT0 = null;
                }
                String str6 = "pve";
                if (abstractC20915216mBKT0 instanceof C20915316mC) {
                    str = "pve";
                } else {
                    str = "connection";
                }
                linkedHashMap.put("from_room_status", str);
                InterfaceC20901816k1 interfaceC20901816k14 = this.LIZIZ;
                if (interfaceC20901816k14 != null && (interfaceC20912116lgU12 = interfaceC20901816k14.U1()) != null && interfaceC20912116lgU12.LJJLI()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    str6 = "pk";
                }
                linkedHashMap.put("room_status", str6);
                C20900016jj c20900016jjLIZJ = LIZJ();
                String str7 = "";
                if (c20900016jjLIZJ == null) {
                    strLJIILIIL = "";
                } else {
                    strLJIILIIL = c20900016jjLIZJ.LJIILIIL();
                }
                linkedHashMap.put("is_manager", strLJIILIIL);
                String str8 = c20909616lH.LJIIJJI;
                if (str8 != null) {
                    linkedHashMap.put("anchor_type", str8);
                }
                String str9 = c20909616lH.LJIIL;
                if (str9 != null) {
                    linkedHashMap.put("npk_link_type", str9);
                }
                String str10 = c20909616lH.LJIL;
                if (str10 == null) {
                    str10 = "link_banner";
                }
                linkedHashMap.put("source", str10);
                String str11 = c20909616lH.LJIILIIL;
                if (str11 != null) {
                    linkedHashMap.put("invitee_connection_status", str11);
                }
                InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
                if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (iRoomBaseSF0 = roomContext.sF0()) != null) {
                    IRoom iRoom = (IRoom) iRoomBaseSF0;
                    Intrinsics.checkNotNullParameter(iRoom, "<this>");
                    linkedHashMap.put("audience_num", String.valueOf(iRoom.getUserCount()));
                }
                String str12 = c20909616lH.LJIILJJIL;
                if (str12 != null) {
                    linkedHashMap.put("customize_pk_type", str12);
                }
                String str13 = c20909616lH.LJIILL;
                if (str13 != null) {
                    linkedHashMap.put("giftvalue_exchange_rate", str13);
                }
                String str14 = c20909616lH.LJIILLIIL;
                if (str14 != null) {
                    linkedHashMap.put("giftuv_exchange_rate", str14);
                }
                String str15 = c20909616lH.LJIIZILJ;
                if (str15 != null) {
                    linkedHashMap.put("ticket_exchange_rate", str15);
                }
                String str16 = c20909616lH.LJIJ;
                if (str16 != null) {
                    linkedHashMap.put("like_exchange_rate", str16);
                }
                String str17 = c20909616lH.LJIJI;
                if (str17 != null) {
                    linkedHashMap.put("membership_exchange_rate", str17);
                }
                Long lValueOf = Long.valueOf(c20909616lH.LJIJJ);
                if (lValueOf.longValue() > 0) {
                    linkedHashMap.put("focus_gift_id", String.valueOf(lValueOf.longValue()));
                }
                String str18 = c20909616lH.LJIJJLI;
                if (str18 != null && str18.length() > 0) {
                    linkedHashMap.put("focus_gift_name", str18);
                }
                if (zBooleanValue) {
                    C20900016jj c20900016jjLIZJ2 = LIZJ();
                    if (c20900016jjLIZJ2 != null) {
                        c20900016jjLIZJ2.LJIILLIIL(linkedHashMap);
                    }
                    C20900016jj c20900016jjLIZJ3 = LIZJ();
                    if (c20900016jjLIZJ3 != null) {
                        C20902216k5 c20902216k5LJIIJ = c20900016jjLIZJ3.LJIIJ();
                        if (c20902216k5LJIIJ != null && c20902216k5LJIIJ.LJFF()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            C20903316kG c20903316kGLJIIJJI = c20900016jjLIZJ3.LJIIJJI();
                            if (c20903316kGLJIIJJI == null || (iPKLinkBizDataServiceLJIIIZ = c20903316kGLJIIJJI.LJIIIZ()) == null || !iPKLinkBizDataServiceLJIIIZ.jD()) {
                                obj4 = "0";
                            } else {
                                obj4 = ProfileManager.VERSION;
                            }
                            linkedHashMap.put("is_n_invite", obj4);
                        } else {
                            C20906116ki c20906116kiLJIIIZ2 = c20900016jjLIZJ3.LJIIIZ();
                            if (c20906116kiLJIIIZ2 == null || !c20906116kiLJIIIZ2.LJI || (c20906116kiLJIIIZ = c20900016jjLIZJ3.LJIIIZ()) == null || c20906116kiLJIIIZ.LJII) {
                                obj3 = "0";
                            } else {
                                obj3 = ProfileManager.VERSION;
                            }
                            linkedHashMap.put("is_n_invite", obj3);
                        }
                    }
                } else {
                    linkedHashMap.put("connection_type", "pk");
                }
                if (LIZJ() != null) {
                    numValueOf = Integer.valueOf(C20905316ka.LIZIZ());
                } else {
                    numValueOf = null;
                }
                linkedHashMap.put("audience_connect_cnt", String.valueOf(numValueOf));
                InterfaceC20901816k1 interfaceC20901816k15 = this.LIZIZ;
                if (interfaceC20901816k15 != null && (interfaceC20893416ifLLLLLLZZ = interfaceC20901816k15.LLLLLLZZ()) != null && (interfaceC1162204ZtFY0 = interfaceC20893416ifLLLLLLZZ.FY0()) != null && (value = interfaceC1162204ZtFY0.getValue()) != null) {
                    linkedHashMap.put("connection_sub_type", value);
                }
                linkedHashMap.put("anchor_connect_status", String.valueOf(map.size()));
                InterfaceC20901816k1 interfaceC20901816k16 = this.LIZIZ;
                if (interfaceC20901816k16 != null && (c20893516igU22 = interfaceC20901816k16.u2()) != null && C20964416u7.LIZJ(c20893516igU22.LIZLLL())) {
                    linkedHashMap.put("from_room_status", "live");
                    linkedHashMap.put("anchor_connect_status", "4");
                    linkedHashMap.put("connection_anchor_cnt", "4");
                    linkedHashMap.put("invite_mode", "routine_pk");
                    linkedHashMap.put("room_status", "pk");
                    linkedHashMap.put("source", "pk_banner");
                }
                InterfaceC20901816k1 interfaceC20901816k17 = this.LIZIZ;
                if (interfaceC20901816k17 != null && (c20893516igU2 = interfaceC20901816k17.u2()) != null && (numValueOf2 = Integer.valueOf(c20893516igU2.LIZLLL())) != null && numValueOf2.intValue() == 6) {
                    str2 = ProfileManager.VERSION;
                }
                linkedHashMap.put("if_strategy_invite", str2);
                InterfaceC20901816k1 interfaceC20901816k18 = this.LIZIZ;
                if (interfaceC20901816k18 != null && (interfaceC20912116lgU1 = interfaceC20901816k18.U1()) != null && (commonLogParams = interfaceC20912116lgU1.getCommonLogParams()) != null) {
                    linkedHashMap.putAll(commonLogParams);
                    Map<String, String> map2 = c20909616lH.LJJI;
                    if (map2 != null) {
                        linkedHashMap.putAll(map2);
                    }
                    IBattleAttachedInfo iBattleAttachedInfo = c20909616lH.LJJIFFI;
                    if (iBattleAttachedInfo != null) {
                        String strategyLogId = iBattleAttachedInfo.getStrategyLogId();
                        if (strategyLogId != null) {
                            str7 = strategyLogId;
                        }
                        linkedHashMap.put("request_id", str7);
                    }
                }
            } else {
                linkedHashMap = new LinkedHashMap();
            }
            linkedHashMap2.putAll(linkedHashMap);
        }
        return linkedHashMap2;
    }

    public C20909516lG(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = interfaceC20901816k1;
    }
}
