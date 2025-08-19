package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleSelfData;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.log.LogCommonInstance;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20921316nA {
    public final InterfaceC20896516jA LIZ;
    public final InterfaceC1487320ohL LIZIZ;
    public final InterfaceC20901816k1 LIZJ;
    public InterfaceC20897816jN LIZLLL;

    public final C20903816kL LJFF() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.N();
        }
        return null;
    }

    public final C20893516ig LJI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.u2();
        }
        return null;
    }

    public final InterfaceC20872216fF LJII() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.O0();
        }
        return null;
    }

    public final C20902216k5 LJIIIIZZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A2();
        }
        return null;
    }

    public final C20903316kG LJIIIZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIIII();
        }
        return null;
    }

    public final C20880916ge LJIIJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLLZLL();
        }
        return null;
    }

    public final C20900016jj LJIIJJI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.s0();
        }
        return null;
    }

    public final String LIZIZ() {
        InterfaceC20941316qO interfaceC20941316qOLIZ;
        C20902216k5 c20902216k5LJIIIIZZ = LJIIIIZZ();
        int iLLILZ = 0;
        if (c20902216k5LJIIIIZZ != null && c20902216k5LJIIIIZZ.LJFF()) {
            iLLILZ = 2;
        } else {
            C20902216k5 c20902216k5LJIIIIZZ2 = LJIIIIZZ();
            if (c20902216k5LJIIIIZZ2 != null && (interfaceC20941316qOLIZ = c20902216k5LJIIIIZZ2.LIZ()) != null) {
                iLLILZ = interfaceC20941316qOLIZ.LLILZ();
            }
        }
        return String.valueOf(iLLILZ);
    }

    public final String LJIILL() {
        C20902216k5 c20902216k5LJIIIIZZ = LJIIIIZZ();
        if (c20902216k5LJIIIIZZ != null && c20902216k5LJIIIIZZ.LJ()) {
            return "anchor";
        }
        C20902216k5 c20902216k5LJIIIIZZ2 = LJIIIIZZ();
        if (c20902216k5LJIIIIZZ2 != null && c20902216k5LJIIIIZZ2.LJFF()) {
            return "pk";
        }
        return "live";
    }

    @Deprecated(message = "replace with RevLinkLogHelper")
    public final String LIZJ() {
        boolean z;
        String str;
        InterfaceC20912116lg interfaceC20912116lgU1;
        InterfaceC20912116lg interfaceC20912116lgU12;
        C17G4 roomContext;
        String strLIZLLL;
        C20902216k5 c20902216k5LJIIIIZZ = LJIIIIZZ();
        if (c20902216k5LJIIIIZZ != null && c20902216k5LJIIIIZZ.LJFF()) {
            C20903816kL c20903816kLLJFF = LJFF();
            if (c20903816kLLJFF == null || (strLIZLLL = c20903816kLLJFF.LIZLLL()) == null) {
                return "";
            }
            return strLIZLLL;
        }
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZIZ;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && roomContext.Qv()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "link";
        if (!z) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
            if (interfaceC20901816k1 == null || (interfaceC20912116lgU12 = interfaceC20901816k1.U1()) == null || !interfaceC20912116lgU12.Gh0()) {
                return "link";
            }
            return "pk";
        }
        C20893516ig c20893516igLJI = LJI();
        if (c20893516igLJI != null && c20893516igLJI.LIZLLL() == 4) {
            str = "random";
        } else {
            str = "manual";
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZJ;
        if (interfaceC20901816k12 != null && (interfaceC20912116lgU1 = interfaceC20901816k12.U1()) != null && interfaceC20912116lgU1.Gh0()) {
            str2 = "npk";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final String LJIIL() {
        Map<String, Long> mapEmptyMap;
        C20910916lU c20910916lUT2;
        C20909616lH c20909616lH;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        String strLJ = null;
        if (interfaceC20901816k1 == null || (c20910916lUT2 = interfaceC20901816k1.t2()) == null || (c20909616lH = c20910916lUT2.e) == null || (mapEmptyMap = c20909616lH.LJIIJ) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        C20880916ge c20880916geLJIIJ = LJIIJ();
        if (c20880916geLJIIJ != null) {
            strLJ = c20880916geLJIIJ.LJ();
        }
        Pair pairLIZ = C01VQ.LIZ(strLJ, mapEmptyMap);
        List list = (List) pairLIZ.getFirst();
        List list2 = (List) pairLIZ.getSecond();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(list.size());
        sb.append('V');
        sb.append(list2.size());
        return StringBuilderCache.release(sb);
    }

    public final void LJJII() {
        String str;
        String str2;
        InterfaceC20912116lg interfaceC20912116lgU1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20880916ge c20880916geLJIIJ = LJIIJ();
        if (c20880916geLJIIJ != null && c20880916geLJIIJ.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_anchor", str);
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null && (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) != null && interfaceC20912116lgU1.Gh0()) {
            str2 = "play";
        } else {
            str2 = "connection";
        }
        linkedHashMap.put("linkmic_status", str2);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_revenue_interact_feedback_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final String LIZLLL() {
        boolean z;
        InterfaceC20941316qO interfaceC20941316qOLIZ;
        List<IAnchorLinkUser> onlineUserList;
        String strLJ;
        C20905716ke pkService;
        IBaseUser iBaseUserLIZLLL;
        String idString;
        C20902216k5 c20902216k5LJIIIIZZ = LJIIIIZZ();
        if (c20902216k5LJIIIIZZ != null && c20902216k5LJIIIIZZ.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC20897816jN interfaceC20897816jN = this.LIZLLL;
            if (interfaceC20897816jN == null || (pkService = interfaceC20897816jN.getPkService()) == null || (iBaseUserLIZLLL = pkService.LIZLLL()) == null || (idString = iBaseUserLIZLLL.getIdString()) == null) {
                return "";
            }
            return idString;
        }
        C20902216k5 c20902216k5LJIIIIZZ2 = LJIIIIZZ();
        if (c20902216k5LJIIIIZZ2 != null && (interfaceC20941316qOLIZ = c20902216k5LJIIIIZZ2.LIZ()) != null && (onlineUserList = interfaceC20941316qOLIZ.getOnlineUserList()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(onlineUserList, 10));
            Iterator<T> it = onlineUserList.iterator();
            while (true) {
                String idString2 = null;
                if (!it.hasNext()) {
                    break;
                }
                IBaseUser user = ((IPkLinkUserInfo) it.next()).getUser();
                if (user != null) {
                    idString2 = user.getIdString();
                }
                arrayList.add(idString2);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                C20880916ge c20880916geLJIIJ = LJIIJ();
                if (c20880916geLJIIJ != null) {
                    strLJ = c20880916geLJIIJ.LJ();
                } else {
                    strLJ = null;
                }
                if (!Intrinsics.areEqual(next, strLJ)) {
                    arrayList2.add(next);
                }
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }

    public static String LJ(IBattleRival iBattleRival) {
        if (iBattleRival != null && C20922516nM.LIZ(iBattleRival)) {
            if (iBattleRival.getRoomScene() == 1) {
                return "pk";
            }
            return "anchor";
        }
        return "live";
    }

    public final String LJJIIZI(int i) {
        Integer numValueOf;
        C20893516ig c20893516igLJI = LJI();
        if (c20893516igLJI != null) {
            numValueOf = Integer.valueOf(c20893516igLJI.LIZIZ());
        } else {
            numValueOf = null;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "";
                    }
                    return "invitee_follow";
                }
                if (numValueOf == null || numValueOf.intValue() != 13) {
                    return "invitee";
                }
            } else {
                return "inviter_follow";
            }
        } else if (numValueOf != null && numValueOf.intValue() == 13) {
            return "invitee";
        }
        return "inviter";
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20921316nA.LJJIFFI(java.lang.String):void");
    }

    public final void LJJIIJ(boolean z) {
        Map<String, String> mapEmptyMap;
        String strLIZJ;
        String linkAnchorCount;
        String str;
        String string;
        C20900116jk c20900116jkI;
        String str2;
        String str3;
        Object obj;
        String string2;
        InterfaceC20941316qO linkUserCenter;
        C20897916jO c20897916jOYF0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C670470QBm chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
        C20903316kG c20903316kGLJIIIZ = LJIIIZ();
        if (c20903316kGLJIIIZ != null) {
            mapEmptyMap = c20903316kGLJIIIZ.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        C20900016jj c20900016jjLJIIJJI = LJIIJJI();
        String str4 = "";
        if (c20900016jjLJIIJJI == null) {
            strLIZJ = "";
        } else {
            strLIZJ = c20900016jjLJIIJJI.LIZJ();
        }
        linkedHashMap.put("connection_type", strLIZJ);
        InterfaceC20897816jN interfaceC20897816jN = this.LIZLLL;
        if (interfaceC20897816jN == null || (c20897916jOYF0 = interfaceC20897816jN.YF0()) == null || (linkAnchorCount = c20897916jOYF0.getLinkAnchorCount()) == null) {
            linkAnchorCount = "";
        }
        linkedHashMap.put("anchor_cnt", linkAnchorCount);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        linkedHashMap.put("mute_type", str);
        InterfaceC20872216fF interfaceC20872216fFLJII = LJII();
        if (interfaceC20872216fFLJII == null || (linkUserCenter = interfaceC20872216fFLJII.getLinkUserCenter()) == null || (string = Integer.valueOf(linkUserCenter.LLILZ()).toString()) == null) {
            string = "2";
        }
        linkedHashMap.put("anchor_connect_status", string);
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            c20900116jkI = interfaceC20901816k1.i();
        } else {
            c20900116jkI = null;
        }
        if (c20900116jkI != null && c20900116jkI.LJI()) {
            str2 = "pk";
        } else {
            str2 = "connection";
        }
        linkedHashMap.put("room_status", str2);
        if (chorusService != null && chorusService.LJ()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("if_chorus", str3);
        if (chorusService != null && chorusService.LJ()) {
            String str5 = "leader";
            if (chorusService.LIZLLL() == 1) {
                obj = "leader";
            } else {
                obj = "follower";
            }
            linkedHashMap.put("chorus_role_type", obj);
            if (chorusService.LIZLLL() == 1) {
                str5 = "follower";
            }
            linkedHashMap.put("chorus_right_role_type", str5);
            IChorusInfo iChorusInfoLIZJ = chorusService.LIZJ();
            if (iChorusInfoLIZJ != null && (string2 = Long.valueOf(iChorusInfoLIZJ.getChorusId()).toString()) != null) {
                str4 = string2;
            }
            linkedHashMap.put("chorus_id", str4);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C20903816kL c20903816kLLJFF = LJFF();
        if (c20903816kLLJFF != null) {
            c20903816kLLJFF.LIZ(c20936016pX);
        }
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_mute_button_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZ(String changeContent, String str) {
        Map<String, String> mapEmptyMap;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(changeContent, "changeContent");
        Intrinsics.checkNotNullParameter(str, "switch");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20900016jj c20900016jjLJIIJJI = LJIIJJI();
        if (c20900016jjLJIIJJI != null) {
            mapEmptyMap = c20900016jjLJIIJJI.LJIIIIZZ();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        C20903816kL c20903816kLLJFF = LJFF();
        Long lValueOf2 = null;
        if (c20903816kLLJFF != null) {
            lValueOf = Long.valueOf(c20903816kLLJFF.LIZJ());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("channel_id", String.valueOf(lValueOf));
        C20903316kG c20903316kGLJIIIZ = LJIIIZ();
        if (c20903316kGLJIIIZ != null) {
            lValueOf2 = Long.valueOf(c20903316kGLJIIIZ.LJIIJJI());
        }
        linkedHashMap.put("pk_id", String.valueOf(lValueOf2));
        C20900016jj c20900016jjLJIIJJI2 = LJIIJJI();
        if (c20900016jjLJIIJJI2 != null) {
            c20900016jjLJIIJJI2.LJIILLIIL(linkedHashMap);
        }
        linkedHashMap.put("connection_anchor_cnt", LIZIZ());
        linkedHashMap.put("change_content", changeContent);
        linkedHashMap.put("switch", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_manage_setting_change", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJIILLIIL(String str, String choice) {
        Map<String, String> mapEmptyMap;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(choice, "choice");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20903316kG c20903316kGLJIIIZ = LJIIIZ();
        if (c20903316kGLJIIIZ != null) {
            mapEmptyMap = c20903316kGLJIIIZ.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        C20893516ig c20893516igLJI = LJI();
        Long lValueOf2 = null;
        if (c20893516igLJI != null) {
            lValueOf = Long.valueOf(c20893516igLJI.LIZ());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("channel_id", String.valueOf(lValueOf));
        C20903316kG c20903316kGLJIIIZ2 = LJIIIZ();
        if (c20903316kGLJIIIZ2 != null) {
            lValueOf2 = Long.valueOf(c20903316kGLJIIIZ2.LJIIJJI());
        }
        linkedHashMap.put("pk_id", String.valueOf(lValueOf2));
        C20900016jj c20900016jjLJIIJJI = LJIIJJI();
        if (c20900016jjLJIIJJI != null) {
            c20900016jjLJIIJJI.LJIILLIIL(linkedHashMap);
        }
        linkedHashMap.put("to_anchor_id", String.valueOf(str));
        linkedHashMap.put("connection_anchor_cnt", LIZIZ());
        linkedHashMap.put("choice", choice);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_kickout_comfirm", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJIJI(String buttonType, String source) {
        Map<String, String> mapEmptyMap;
        Long lValueOf;
        String str;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20903316kG c20903316kGLJIIIZ = LJIIIZ();
        if (c20903316kGLJIIIZ != null) {
            mapEmptyMap = c20903316kGLJIIIZ.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        C20893516ig c20893516igLJI = LJI();
        Long lValueOf2 = null;
        if (c20893516igLJI != null) {
            lValueOf = Long.valueOf(c20893516igLJI.LIZ());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("channel_id", String.valueOf(lValueOf));
        C20903316kG c20903316kGLJIIIZ2 = LJIIIZ();
        if (c20903316kGLJIIIZ2 != null) {
            lValueOf2 = Long.valueOf(c20903316kGLJIIIZ2.LJIIJJI());
        }
        linkedHashMap.put("pk_id", String.valueOf(lValueOf2));
        C20900016jj c20900016jjLJIIJJI = LJIIJJI();
        if (c20900016jjLJIIJJI != null) {
            c20900016jjLJIIJJI.LJIILLIIL(linkedHashMap);
        }
        linkedHashMap.put("connection_anchor_cnt", LIZIZ());
        C20902216k5 c20902216k5LJIIIIZZ = LJIIIIZZ();
        if (c20902216k5LJIIIIZZ != null && C20902216k5.LJI(c20902216k5LJIIIIZZ)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_manager", str);
        linkedHashMap.put("button_type", buttonType);
        linkedHashMap.put("source", source);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_self_manage_banner_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJIL(C20982616x3 autoMatchParams, String clickResult) {
        String strLJIIZILJ;
        String strLJ;
        Intrinsics.checkNotNullParameter(autoMatchParams, "autoMatchParams");
        Intrinsics.checkNotNullParameter(clickResult, "clickResult");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", autoMatchParams.LIZJ);
        linkedHashMap.put("click_result", clickResult);
        C20900016jj c20900016jjLJIIJJI = LJIIJJI();
        if (c20900016jjLJIIJJI != null) {
            strLJIIZILJ = c20900016jjLJIIJJI.LJIIZILJ();
        } else {
            strLJIIZILJ = "";
        }
        linkedHashMap.put("room_status", strLJIIZILJ);
        C20880916ge c20880916geLJIIJ = LJIIJ();
        if (c20880916geLJIIJ != null) {
            strLJ = c20880916geLJIIJ.LJ();
        } else {
            strLJ = null;
        }
        linkedHashMap.put("anchor_id", String.valueOf(strLJ));
        linkedHashMap.put("activity_name", autoMatchParams.LIZIZ);
        linkedHashMap.put("click_type", "start");
        linkedHashMap.put("open_game_app_id", autoMatchParams.LJI);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903816kL c20903816kLLJFF = LJFF();
        if (c20903816kLLJFF != null) {
            c20903816kLLJFF.LJIIL(c20936016pX);
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_cohost_game_start_guide_page_click_result", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public C20921316nA(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, C20900616jp c20900616jp) {
        this.LIZ = interfaceC20896516jA;
        this.LIZIZ = interfaceC1487320ohL;
        this.LIZJ = c20900616jp;
    }

    public static String LJJIIJZLJL(int i, boolean z, boolean z2) {
        if (C20964416u7.LIZJ(i)) {
            return "triple";
        }
        if (C20964416u7.LIZLLL(i)) {
            return "random_nlink";
        }
        if (C20964416u7.LJ(i)) {
            if (C20964416u7.LJI(i)) {
                return "random_team";
            }
            return "random_double";
        }
        if (z) {
            return "double";
        }
        if (z2) {
            return "n_invite";
        }
        return "single";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIZILJ(String buttonType, String str, String source) {
        Map<String, String> mapEmptyMap;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        String string;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20903316kG c20903316kGLJIIIZ = LJIIIZ();
        if (c20903316kGLJIIIZ != null) {
            mapEmptyMap = c20903316kGLJIIIZ.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        Long lValueOf = null;
        if (interfaceC20901816k1 != null) {
            interfaceC20920216mzLJZ = interfaceC20901816k1.LJZ();
        } else {
            interfaceC20920216mzLJZ = null;
        }
        String str2 = "0";
        if (interfaceC20920216mzLJZ == null || (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) == null || (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) == null || (string = Long.valueOf(abstractC20956016sl.LIZ).toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("channel_id", string);
        C20903316kG c20903316kGLJIIIZ2 = LJIIIZ();
        if (c20903316kGLJIIIZ2 != null) {
            lValueOf = Long.valueOf(c20903316kGLJIIIZ2.LJIIJJI());
        }
        linkedHashMap.put("pk_id", String.valueOf(lValueOf));
        C20900016jj c20900016jjLJIIJJI = LJIIJJI();
        if (c20900016jjLJIIJJI != null) {
            c20900016jjLJIIJJI.LJIILLIIL(linkedHashMap);
        }
        linkedHashMap.put("connection_anchor_cnt", LIZIZ());
        C20902216k5 c20902216k5LJIIIIZZ = LJIIIIZZ();
        if (c20902216k5LJIIIIZZ != null && C20902216k5.LJI(c20902216k5LJIIIIZZ)) {
            str2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_manager", str2);
        linkedHashMap.put("button_type", buttonType);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("click_anchor_id", str);
        linkedHashMap.put("source", source);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_manage_banner_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJIJ(String allControlType, String str, String source) {
        Map<String, String> mapEmptyMap;
        Long lValueOf;
        String str2;
        Intrinsics.checkNotNullParameter(allControlType, "allControlType");
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20903316kG c20903316kGLJIIIZ = LJIIIZ();
        if (c20903316kGLJIIIZ != null) {
            mapEmptyMap = c20903316kGLJIIIZ.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        C20893516ig c20893516igLJI = LJI();
        Long lValueOf2 = null;
        if (c20893516igLJI != null) {
            lValueOf = Long.valueOf(c20893516igLJI.LIZ());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("channel_id", String.valueOf(lValueOf));
        C20903316kG c20903316kGLJIIIZ2 = LJIIIZ();
        if (c20903316kGLJIIIZ2 != null) {
            lValueOf2 = Long.valueOf(c20903316kGLJIIIZ2.LJIIJJI());
        }
        linkedHashMap.put("pk_id", String.valueOf(lValueOf2));
        C20900016jj c20900016jjLJIIJJI = LJIIJJI();
        if (c20900016jjLJIIJJI != null) {
            c20900016jjLJIIJJI.LJIILLIIL(linkedHashMap);
        }
        linkedHashMap.put("connection_anchor_cnt", LIZIZ());
        C20902216k5 c20902216k5LJIIIIZZ = LJIIIIZZ();
        if (c20902216k5LJIIIIZZ != null && C20902216k5.LJI(c20902216k5LJIIIIZZ)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_manager", str2);
        linkedHashMap.put("all_control_type", allControlType);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("click_anchor_id", str);
        linkedHashMap.put("source", source);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_manage_banner_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJJ(String str, String requestPage, boolean z) {
        Map<String, String> mapEmptyMap;
        String str2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20903316kG c20903316kGLJIIIZ = LJIIIZ();
        if (c20903316kGLJIIIZ != null) {
            mapEmptyMap = c20903316kGLJIIIZ.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        linkedHashMap.put("follow_anchor_id", String.valueOf(str));
        if (z) {
            str2 = "anchor";
        } else {
            str2 = "audience";
        }
        linkedHashMap.put("follow_identity", str2);
        C20903316kG c20903316kGLJIIIZ2 = LJIIIZ();
        Long lValueOf = null;
        if (c20903316kGLJIIIZ2 != null) {
            numValueOf = Integer.valueOf(c20903316kGLJIIIZ2.LIZ());
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("pk_time", String.valueOf(numValueOf));
        C20903316kG c20903316kGLJIIIZ3 = LJIIIZ();
        if (c20903316kGLJIIIZ3 != null) {
            lValueOf = Long.valueOf(c20903316kGLJIIIZ3.LJIIJJI());
        }
        linkedHashMap.put("pk_id", String.valueOf(lValueOf));
        linkedHashMap.put("request_page", requestPage);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C20903816kL c20903816kLLJFF = LJFF();
        if (c20903816kLLJFF != null) {
            c20903816kLLJFF.LIZ(c20936016pX);
        }
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_counterpart_follow", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJJIII(String str, String requestPage, boolean z) {
        Map<String, String> mapEmptyMap;
        boolean z2;
        Object obj;
        String linkAnchorCount;
        String str2;
        String str3;
        Map<String, String> mapEmptyMap2;
        IPKLinkBizDataService iPKLinkBizDataServiceM;
        C17G4 roomContext;
        NextLiveData<Boolean> nextLiveDataLJI;
        C20897916jO c20897916jOYF0;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20903316kG c20903316kGLJIIIZ = LJIIIZ();
        if (c20903316kGLJIIIZ != null) {
            mapEmptyMap = c20903316kGLJIIIZ.LJI();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        C20880916ge c20880916geLJIIJ = LJIIJ();
        if (c20880916geLJIIJ != null && c20880916geLJIIJ.LIZIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str4 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_anchor", obj);
        linkedHashMap.put("to_user_id", String.valueOf(str));
        InterfaceC20897816jN interfaceC20897816jN = this.LIZLLL;
        if (interfaceC20897816jN == null || (c20897916jOYF0 = interfaceC20897816jN.YF0()) == null || (linkAnchorCount = c20897916jOYF0.getLinkAnchorCount()) == null) {
            linkAnchorCount = "";
        }
        linkedHashMap.put("anchor_cnt", linkAnchorCount);
        InterfaceC20896516jA interfaceC20896516jA = this.LIZ;
        if (interfaceC20896516jA == null || (nextLiveDataLJI = interfaceC20896516jA.LJI()) == null || !Intrinsics.areEqual(nextLiveDataLJI.getValue(), Boolean.TRUE)) {
            str4 = "0";
        }
        linkedHashMap.put("if_clear_mode", str4);
        linkedHashMap.put("request_page", requestPage);
        if (z) {
            str2 = "livesdk_follow";
        } else {
            str2 = "livesdk_unfollow";
        }
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZIZ;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && roomContext.Qv()) {
            str3 = "anchor_to_anchor";
        } else {
            str3 = "audience_to_anchor";
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(linkedHashMap);
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 == null || (iPKLinkBizDataServiceM = interfaceC20901816k1.m()) == null || (mapEmptyMap2 = iPKLinkBizDataServiceM.h1(str)) == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        c1148680ft9.LIZIZ(mapEmptyMap2);
        C20936016pX c20936016pX = new C20936016pX();
        C21056617Ll c21056617LlRB0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).rB0();
        C20923316nU c20923316nU = new C20923316nU(c21056617LlRB0);
        c20923316nU.LIZ.isAnchor();
        c20923316nU.LIZ.LIZIZ("multi_window", str3, "0");
        ((ArrayList) c20936016pX.LIZ).add(c21056617LlRB0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
        c20936016pX.LIZIZ(LogCommon.RECOMMEND_SOURCE_LOG);
        c20936016pX.LIZJ(LogCommonInstance.LIVE_AD_LOG);
        c20936016pX.LIZIZ(LogCommon.LIVE_END_PAGE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str2, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJIJJ(C20921316nA c20921316nA, IRoom iRoom, IBattleRival iBattleRival, String source) {
        String idString;
        boolean z;
        String requestId;
        C20964516u8 c20964516u8N0;
        InterfaceC20919816mv interfaceC20919816mvLLLLZIL;
        Integer numValueOf;
        String strLIZ;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC20872216fF interfaceC20872216fFLJII = c20921316nA.LJII();
        if (interfaceC20872216fFLJII != null) {
            linkedHashMap.put("anchor_connect_status", String.valueOf(interfaceC20872216fFLJII.getLinkUserCenter().LLILZ()));
        }
        if (source.length() > 0) {
            linkedHashMap.put("source", source);
        }
        String strLJIIIIZZ = "";
        if (iRoom == null || (owner = iRoom.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("invitee_id", idString);
        Long lValueOf = null;
        if (iBattleRival != null && (numValueOf = Integer.valueOf(iBattleRival.getServerInviteType())) != null) {
            int iIntValue = numValueOf.intValue();
            if (iIntValue != 101) {
                if (iIntValue != 102) {
                    strLIZ = UserListInviteType.LIZ(iIntValue, null);
                } else {
                    strLIZ = "recommend";
                }
            } else {
                strLIZ = "mutual_follow";
            }
            linkedHashMap.put("invitee_list", strLIZ);
        }
        linkedHashMap.put("invitee_status", "0");
        if (iBattleRival != null && C20922516nM.LIZ(iBattleRival)) {
            z = true;
        } else {
            z = false;
        }
        c20921316nA.getClass();
        linkedHashMap.put("npk_link_type", LJJIIJZLJL(0, z, false));
        linkedHashMap.put("connection_type", "manual_npk");
        if ("manual_link".length() > 0) {
            linkedHashMap.put("connection_type", "manual_link");
        }
        InterfaceC20901816k1 interfaceC20901816k1 = c20921316nA.LIZJ;
        if (interfaceC20901816k1 == null || (interfaceC20919816mvLLLLZIL = interfaceC20901816k1.LLLLZIL()) == null || (requestId = interfaceC20919816mvLLLLZIL.getRequestId()) == null) {
            requestId = "";
        }
        linkedHashMap.put("request_id", requestId);
        C20903816kL c20903816kLLJFF = c20921316nA.LJFF();
        if (c20903816kLLJFF != null) {
            lValueOf = Long.valueOf(c20903816kLLJFF.LIZJ());
        }
        linkedHashMap.put("channel_id", String.valueOf(lValueOf));
        InterfaceC20901816k1 interfaceC20901816k12 = c20921316nA.LIZJ;
        if (interfaceC20901816k12 != null && (c20964516u8N0 = interfaceC20901816k12.N0()) != null) {
            strLJIIIIZZ = c20964516u8N0.LJIIIIZZ(true);
        }
        linkedHashMap.put("random_npk_status", strLJIIIIZZ);
        linkedHashMap.put("follow_anchor_id", c20921316nA.LIZLLL());
        linkedHashMap.put("invite_status", LJ(iBattleRival));
        linkedHashMap.put("anchor_connection_type", "invite");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invite_cancel", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(int r9, java.lang.String r10, X.C20954716sY r11, kotlin.jvm.functions.Function1<? super X.C1148680ft9, kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20921316nA.LJIJJLI(int, java.lang.String, X.16sY, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(com.bytedance.android.livesdkapi.depend.model.live.IRoom r14, com.bytedance.android.livesdk.link.model.IBattleRival r15, int r16, int r17, long r18, java.lang.String r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20921316nA.LJJI(com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdk.link.model.IBattleRival, int, int, long, java.lang.String, boolean):void");
    }

    public static void LJIILIIL(C20921316nA c20921316nA, int i, String inviteMode, boolean z, IBattleConfigSetting iBattleConfigSetting, String str, long j, String str2, String str3, IClientAttachedInfo iClientAttachedInfo, Map map, int i2) {
        int iOrdinal;
        int pkValueType;
        Long lValueOf;
        String str4;
        String str5;
        String strLJIILL;
        String strLJIIZILJ;
        String strLIZ;
        int iLJFF;
        String strLJIIZILJ2;
        String strLIZLLL;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        IBattleSelfSettingRate selfSettingRate;
        IBattleSelfData selfData;
        IBattleSelfData selfData2;
        IBattleSelfData selfData3;
        IBattleSelfData selfData4;
        C20955616sh c20955616shLLLII;
        C20921316nA c20921316nAC2;
        IBattleSelfData selfData5;
        String str6 = str3;
        String str7 = str2;
        IClientAttachedInfo iClientAttachedInfo2 = iClientAttachedInfo;
        String theme = str;
        if ((i2 & 2) != 0) {
            inviteMode = "routine_pk";
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        if ((i2 & 16) != 0) {
            iOrdinal = ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_Again.ordinal();
        } else {
            iOrdinal = 0;
        }
        if ((i2 & 32) != 0) {
            iBattleConfigSetting = null;
        }
        String strLIZIZ = "";
        if ((i2 & 64) != 0) {
            theme = "";
        }
        if ((i2 & 128) != 0) {
            j = 0;
        }
        if ((i2 & 1024) != 0) {
            iClientAttachedInfo2 = null;
        }
        c20921316nA.getClass();
        Intrinsics.checkNotNullParameter(inviteMode, "inviteMode");
        Intrinsics.checkNotNullParameter(theme, "theme");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iBattleConfigSetting != null && (selfData5 = iBattleConfigSetting.getSelfData()) != null) {
            pkValueType = selfData5.getPkValueType();
        } else {
            pkValueType = 0;
        }
        C20903816kL c20903816kLLJFF = c20921316nA.LJFF();
        if (c20903816kLLJFF != null) {
            lValueOf = Long.valueOf(c20903816kLLJFF.LIZJ());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("channel_id", String.valueOf(lValueOf));
        if (!z) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_oncemore", str4);
        if (iOrdinal != ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_Multiple_Activity.ordinal() && iOrdinal != ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_Multiple_Again.ordinal()) {
            str5 = "single";
        } else {
            str5 = "double";
        }
        linkedHashMap.put("npk_link_type", str5);
        InterfaceC20901816k1 interfaceC20901816k1 = c20921316nA.LIZJ;
        if (interfaceC20901816k1 == null || (c20921316nAC2 = interfaceC20901816k1.c2()) == null) {
            strLJIILL = "";
        } else {
            strLJIILL = c20921316nAC2.LJIILL();
        }
        linkedHashMap.put("invitee_connection_status", strLJIILL);
        linkedHashMap.put("anchor_connect_status", String.valueOf(i));
        linkedHashMap.put("inviter_connect_cnt", "0");
        linkedHashMap.put("anchor_connection_type", "invite");
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap.put("inviter_id", str7);
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("inviter_room_id", str6);
        C20900016jj c20900016jjLJIIJJI = c20921316nA.LJIIJJI();
        if (c20900016jjLJIIJJI == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJIIJJI.LJIIZILJ();
        }
        linkedHashMap.put("room_status", strLJIIZILJ);
        InterfaceC20901816k1 interfaceC20901816k12 = c20921316nA.LIZJ;
        if (interfaceC20901816k12 == null || (c20955616shLLLII = interfaceC20901816k12.LLLII()) == null) {
            strLIZ = "";
        } else {
            strLIZ = c20955616shLLLII.LIZ();
        }
        linkedHashMap.put("source", strLIZ);
        linkedHashMap.put("pk_description", "routine");
        if (pkValueType > 0 && pkValueType < 100) {
            inviteMode = "customize_pk";
        }
        linkedHashMap.put("invite_mode", inviteMode);
        if (theme.length() > 0) {
            linkedHashMap.put("theme", theme);
        }
        Long lValueOf2 = Long.valueOf(j);
        if (lValueOf2.longValue() > 0) {
            linkedHashMap.put("pk_time", String.valueOf(lValueOf2.longValue()));
        }
        C20903816kL c20903816kLLJFF2 = c20921316nA.LJFF();
        if (c20903816kLLJFF2 != null) {
            iLJFF = c20903816kLLJFF2.LJFF();
        } else {
            iLJFF = 0;
        }
        Long lValueOf3 = null;
        linkedHashMap.put("invitee_list", UserListInviteType.LIZ(iLJFF, null));
        if (pkValueType > 0 && pkValueType < 100) {
            linkedHashMap.put("customize_pk_type", String.valueOf(pkValueType));
            if (iBattleConfigSetting == null || (selfData4 = iBattleConfigSetting.getSelfData()) == null || (string = Long.valueOf(selfData4.getPkGiftValueLevel()).toString()) == null) {
                string = "";
            }
            linkedHashMap.put("giftvalue_exchange_rate", string);
            if (iBattleConfigSetting == null || (selfData3 = iBattleConfigSetting.getSelfData()) == null || (string2 = Long.valueOf(selfData3.getPkUVLevel()).toString()) == null) {
                string2 = "";
            }
            linkedHashMap.put("giftuv_exchange_rate", string2);
            if (iBattleConfigSetting == null || (selfData2 = iBattleConfigSetting.getSelfData()) == null || (string3 = Long.valueOf(selfData2.getPkTicketLevel()).toString()) == null) {
                string3 = "";
            }
            linkedHashMap.put("ticket_exchange_rate", string3);
            if (iBattleConfigSetting == null || (selfData = iBattleConfigSetting.getSelfData()) == null || (string4 = Long.valueOf(selfData.getPkLikeLevel()).toString()) == null) {
                string4 = "";
            }
            linkedHashMap.put("like_exchange_rate", string4);
            if (iBattleConfigSetting == null || (selfSettingRate = iBattleConfigSetting.getSelfSettingRate()) == null || (string5 = Long.valueOf(selfSettingRate.getPkVIPRate()).toString()) == null) {
                string5 = "";
            }
            linkedHashMap.put("membership_exchange_rate", string5);
        }
        linkedHashMap.put("audience_connect_cnt", String.valueOf(C20905316ka.LIZIZ()));
        C20900016jj c20900016jjLJIIJJI2 = c20921316nA.LJIIJJI();
        if (c20900016jjLJIIJJI2 == null) {
            strLJIIZILJ2 = "";
        } else {
            strLJIIZILJ2 = c20900016jjLJIIJJI2.LJIIZILJ();
        }
        linkedHashMap.put("room_status", strLJIIZILJ2);
        linkedHashMap.put("invite_type", "play");
        C20900016jj c20900016jjLJIIJJI3 = c20921316nA.LJIIJJI();
        if (c20900016jjLJIIJJI3 == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = c20900016jjLJIIJJI3.LIZLLL();
        }
        linkedHashMap.put("battle_mode", strLIZLLL);
        C20903316kG c20903316kGLJIIIZ = c20921316nA.LJIIIZ();
        if (c20903316kGLJIIIZ != null) {
            lValueOf3 = Long.valueOf(c20903316kGLJIIIZ.LJIIJJI());
        }
        linkedHashMap.put("pk_id", String.valueOf(lValueOf3));
        C20900016jj c20900016jjLJIIJJI4 = c20921316nA.LJIIJJI();
        if (c20900016jjLJIIJJI4 != null) {
            strLIZIZ = c20900016jjLJIIJJI4.LIZIZ();
        }
        linkedHashMap.put("connection_sub_type", strLIZIZ);
        C20900016jj c20900016jjLJIIJJI5 = c20921316nA.LJIIJJI();
        if (c20900016jjLJIIJJI5 != null) {
            c20900016jjLJIIJJI5.LJIILLIIL(linkedHashMap);
        }
        linkedHashMap.put("if_strategy_invite", "0");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(linkedHashMap);
        C20939816q9.LJ(c1148680ft9, iClientAttachedInfo2);
        if (map != null) {
            c1148680ft9.LIZIZ(map);
        }
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invited_page_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJIILJJIL(C20921316nA c20921316nA, int i, boolean z, boolean z2, int i2, boolean z3, int i3, String str, String str2, IClientAttachedInfo iClientAttachedInfo, IBattleAttachedInfo iBattleAttachedInfo, String str3, int i4) {
        Long lValueOf;
        String str4;
        String strValueOf;
        String str5;
        String strLJIIZILJ;
        Long lValueOf2;
        Map<String, String> mapLIZ;
        String str6 = str2;
        String str7 = str;
        IBattleAttachedInfo iBattleAttachedInfo2 = iBattleAttachedInfo;
        IClientAttachedInfo iClientAttachedInfo2 = iClientAttachedInfo;
        if ((i4 & 16) != 0) {
            z3 = false;
        }
        if ((i4 & 256) != 0) {
            iClientAttachedInfo2 = null;
        }
        if ((i4 & 512) != 0) {
            iBattleAttachedInfo2 = null;
        }
        if ((i4 & 1024) != 0) {
            str3 = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20903816kL c20903816kLLJFF = c20921316nA.LJFF();
        if (c20903816kLLJFF != null) {
            lValueOf = Long.valueOf(c20903816kLLJFF.LIZJ());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("channel_id", String.valueOf(lValueOf));
        linkedHashMap.put("is_oncemore", "0");
        linkedHashMap.put("pk_description", "routine");
        c20921316nA.getClass();
        linkedHashMap.put("npk_link_type", LJJIIJZLJL(0, z, false));
        String strLIZ = "relink_team";
        if (i3 == 21) {
            str4 = "relink_player";
        } else if (i3 == 20) {
            str4 = "relink_team";
        } else if (!z && !z2) {
            str4 = "manual_link";
        } else {
            str4 = "manual_npk";
        }
        linkedHashMap.put("connection_type", str4);
        linkedHashMap.put("invitee_connection_status", c20921316nA.LJIILL());
        linkedHashMap.put("inviter_connect_cnt", String.valueOf(i2));
        String strLIZIZ = "";
        if (C20964416u7.LJFF(i3)) {
            C20900016jj c20900016jjLJIIJJI = c20921316nA.LJIIJJI();
            if (c20900016jjLJIIJJI == null || (strValueOf = c20900016jjLJIIJJI.LIZ()) == null) {
                strValueOf = "";
            }
        } else {
            strValueOf = String.valueOf(i2);
        }
        linkedHashMap.put("anchor_connect_status", strValueOf);
        if (z3) {
            str5 = "apply";
        } else {
            str5 = "invite";
        }
        linkedHashMap.put("anchor_connection_type", str5);
        linkedHashMap.put("invite_mode", "connection");
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap.put("inviter_id", str7);
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("inviter_room_id", str6);
        C20900016jj c20900016jjLJIIJJI2 = c20921316nA.LJIIJJI();
        if (c20900016jjLJIIJJI2 == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJIIJJI2.LJIIZILJ();
        }
        linkedHashMap.put("room_status", strLJIIZILJ);
        if (i3 != 20) {
            if (i3 != 21) {
                lValueOf2 = null;
                strLIZ = UserListInviteType.LIZ(i, null);
            } else {
                lValueOf2 = null;
                strLIZ = "relink_player";
            }
        } else {
            lValueOf2 = null;
        }
        linkedHashMap.put("invitee_list", strLIZ);
        if (i == 13) {
            linkedHashMap.put("if_strategy_invite", ProfileManager.VERSION);
        } else {
            linkedHashMap.put("if_strategy_invite", "0");
        }
        C20900016jj c20900016jjLJIIJJI3 = c20921316nA.LJIIJJI();
        if (c20900016jjLJIIJJI3 != null) {
            strLIZIZ = c20900016jjLJIIJJI3.LIZIZ();
        }
        linkedHashMap.put("connection_sub_type", strLIZIZ);
        C20903316kG c20903316kGLJIIIZ = c20921316nA.LJIIIZ();
        if (c20903316kGLJIIIZ != null) {
            lValueOf2 = Long.valueOf(c20903316kGLJIIIZ.LJIIJJI());
        }
        linkedHashMap.put("pk_id", String.valueOf(lValueOf2));
        linkedHashMap.put("list_num", "0");
        linkedHashMap.put("invite_type", "anchor");
        if (str3 != null && (mapLIZ = C0Q6H.LIZ(str3)) != null) {
            linkedHashMap.putAll(mapLIZ);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(linkedHashMap);
        C20939816q9.LJ(c1148680ft9, iClientAttachedInfo2);
        C20948816rb.LJI(c1148680ft9, iBattleAttachedInfo2);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invited_page_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
