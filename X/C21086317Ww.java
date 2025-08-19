package X;

import com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo;
import com.bytedance.android.live.profit.fansclub.FansClubUserStatus;
import com.bytedance.android.live.profit.fansclub.GuardStatus;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.17Ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21086317Ww {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ() {
        boolean z;
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long jLJIIJ = entranceDataSourceLIZ.LJIIJ();
        boolean z2 = false;
        if (jLJIIJ - jCurrentTimeMillis > 604800) {
            z = true;
        } else {
            z = false;
        }
        long j = jCurrentTimeMillis - jLJIIJ;
        if (1 <= j && j < 1209600) {
            z2 = true;
        }
        int iLJIILIIL = entranceDataSourceLIZ.LJIILIIL();
        if (iLJIILIIL != 0) {
            if (iLJIILIIL != 1) {
                if (iLJIILIIL != 2) {
                    return "";
                }
                if (z2) {
                    return "expired_in_14d";
                }
                return "expired_out_14d";
            }
            if (z) {
                return "activated_over_7d";
            }
            return "activated_in_7d";
        }
        return "nonactivated";
    }

    public static void LJI() {
        HashMap mapLIZ = LIZ();
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapLIZ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_ecom_fans_club_entrance_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJII() {
        HashMap mapLIZ = LIZ();
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapLIZ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_ecom_fans_club_icon_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJIIIZ() {
        String str;
        HashMap mapLIZIZ = LIZIZ();
        if (LIZLLL("livesdk_fans_club_entrance_click")) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLIZIZ.put("if_animation", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapLIZIZ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_fans_club_entrance_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            C1148580fsz c1148580fsz2 = new C1148580fsz();
            Object objLJFF2 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_fans_club_audience_open", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJIIJ() {
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(LIZIZ());
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_fanclub_guide_info_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJIIJJI() {
        String str;
        HashMap mapLIZIZ = LIZIZ();
        if (LIZLLL("livesdk_fans_club_icon_show")) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLIZIZ.put("if_animation", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapLIZIZ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_fans_club_icon_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJIIL() {
        String str;
        HashMap map = new HashMap();
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return;
        }
        if (entranceDataSourceLIZ.LJIJ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_anchor", str);
        map.put("livevip_status", LIZJ());
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_livevip_entrance_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static HashMap LIZ() {
        int i;
        String strRelease;
        String str;
        Map<String, String> map;
        InterfaceC1162204Zt<? extends C17XG> interfaceC1162204ZtJj;
        C17XG value;
        C17XJ c17xj;
        HashMap map2 = new HashMap();
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return map2;
        }
        InterfaceC1614080rzn interfaceC1614080rznLIZ = C1635710sYg.LIZ(entranceDataSourceLIZ.a).LIZ();
        if (interfaceC1614080rznLIZ != null && (interfaceC1162204ZtJj = interfaceC1614080rznLIZ.Jj()) != null && (value = interfaceC1162204ZtJj.getValue()) != null && (c17xj = value.LIZ) != null) {
            i = c17xj.LIZ;
        } else {
            i = 0;
        }
        map2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        map2.put("fans_club_type", "ecom_fans_club");
        map2.put("fans_club_channel", "liveroom");
        if (i != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("level_");
            sb.append(i);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "not_in";
        }
        map2.put("ecom_fans_status", strRelease);
        InterfaceC20878216gD interfaceC20878216gD = (InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class);
        LogCommon logCommon = LogCommon.PAGE_SOURCE_LOG;
        interfaceC20878216gD.LJLJJLL(logCommon);
        C17N9 c17n9LJLJJLL = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(logCommon);
        if (c17n9LJLJJLL == null || (map = c17n9LJLJJLL.getMap()) == null || (str = map.get("video_id")) == null) {
            str = "";
        }
        map2.put("group_id", str);
        map2.put("ecom_group_type", "live");
        return map2;
    }

    public static void LJ() {
        Object obj;
        Map<String, String> logMap;
        HashMap map = new HashMap();
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return;
        }
        boolean zLJIJ = entranceDataSourceLIZ.LJIJ();
        String str = ProfileManager.VERSION;
        if (!zLJIJ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_anchor", obj);
        map.put("member_type", String.valueOf(entranceDataSourceLIZ.LIZLLL()));
        IAnchorCommonVipInfo iAnchorCommonVipInfoLIZJ = entranceDataSourceLIZ.LIZJ();
        if (iAnchorCommonVipInfoLIZJ == null || !iAnchorCommonVipInfoLIZJ.isJoinCommonVip()) {
            str = "0";
        }
        map.put("is_member", str);
        map.put("anchor_id", entranceDataSourceLIZ.getRoom().getAnchorId());
        IAnchorCommonVipInfo iAnchorCommonVipInfoLIZJ2 = entranceDataSourceLIZ.LIZJ();
        if (iAnchorCommonVipInfoLIZJ2 != null && (logMap = iAnchorCommonVipInfoLIZJ2.getLogMap()) != null) {
            map.putAll(logMap);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_member_entrance_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJFF() {
        Object obj;
        Map<String, String> logMap;
        HashMap map = new HashMap();
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return;
        }
        boolean zLJIJ = entranceDataSourceLIZ.LJIJ();
        String str = ProfileManager.VERSION;
        if (!zLJIJ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_anchor", obj);
        map.put("member_type", String.valueOf(entranceDataSourceLIZ.LIZLLL()));
        IAnchorCommonVipInfo iAnchorCommonVipInfoLIZJ = entranceDataSourceLIZ.LIZJ();
        if (iAnchorCommonVipInfoLIZJ == null || !iAnchorCommonVipInfoLIZJ.isJoinCommonVip()) {
            str = "0";
        }
        map.put("is_member", str);
        map.put("anchor_id", entranceDataSourceLIZ.getRoom().getAnchorId());
        IAnchorCommonVipInfo iAnchorCommonVipInfoLIZJ2 = entranceDataSourceLIZ.LIZJ();
        if (iAnchorCommonVipInfoLIZJ2 != null && (logMap = iAnchorCommonVipInfoLIZJ2.getLogMap()) != null) {
            map.putAll(logMap);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_member_entrance_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJIILIIL() {
        String str;
        HashMap map = new HashMap();
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return;
        }
        if (entranceDataSourceLIZ.LJIJ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_anchor", str);
        map.put("livevip_status", LIZJ());
        map.put("room_id", String.valueOf(entranceDataSourceLIZ.LJIIIIZZ()));
        map.put("anchor_id", entranceDataSourceLIZ.getRoom().getAnchorId());
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_livevip_icon_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static HashMap LIZIZ() {
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        String strValueOf;
        String strLIZIZ;
        String strLIZIZ2;
        String str;
        C21086517Wy c21086517Wy;
        C17X0 c17x0;
        C17X0 c17x02;
        HashMap map = new HashMap();
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return map;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null && interfaceC1640640sgd.Cs()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "0";
        if (!z && (interfaceC1640640sgd == null || !interfaceC1640640sgd.ar0())) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_vs", obj);
        if (!entranceDataSourceLIZ.LJIJ()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_anchor", obj2);
        if (entranceDataSourceLIZ.LJII().LIZ == FansClubUserStatus.Unknown) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        map.put("is_fans", obj3);
        map.put("anchor_id", entranceDataSourceLIZ.LIZIZ());
        map.put("user_id", entranceDataSourceLIZ.LJIIIZ().getCurrentUserId());
        map.put("room_id", String.valueOf(entranceDataSourceLIZ.LJIIIIZZ()));
        if (entranceDataSourceLIZ.LJIJ()) {
            strValueOf = "3";
        } else {
            strValueOf = String.valueOf(entranceDataSourceLIZ.LJII().LIZ.getValue());
        }
        map.put("fansclub_status", strValueOf);
        C17X1 c17x1LJFF = entranceDataSourceLIZ.LJFF();
        Long lValueOf = null;
        if (c17x1LJFF != null && (c17x02 = c17x1LJFF.LJ) != null) {
            strLIZIZ = c17x02.LIZIZ();
        } else {
            strLIZIZ = "nonactivated";
        }
        map.put("star_status", strLIZIZ);
        C17X1 c17x1LJFF2 = entranceDataSourceLIZ.LJFF();
        if (c17x1LJFF2 != null && (c17x0 = c17x1LJFF2.LJ) != null) {
            lValueOf = Long.valueOf(c17x0.LIZLLL);
        }
        map.put("star_expire_date", String.valueOf(lValueOf));
        if (entranceDataSourceLIZ.getRoom().isMergeVSRoom()) {
            map.put("vs_fanclub_position", "top_left");
            if (!entranceDataSourceLIZ.LJIJ()) {
                str2 = ProfileManager.VERSION;
            }
            map.put("vs_is_audience", str2);
        } else {
            map.put("fanclub_position", "top_left");
        }
        if (C1647210srE.LIZLLL(entranceDataSourceLIZ.getRoom())) {
            C17X1 c17x1LJFF3 = entranceDataSourceLIZ.LJFF();
            if (c17x1LJFF3 == null || (c21086517Wy = c17x1LJFF3.LJI) == null || (strLIZIZ2 = c21086517Wy.LIZ) == null) {
                strLIZIZ2 = entranceDataSourceLIZ.LIZIZ();
            }
            if (Intrinsics.areEqual(entranceDataSourceLIZ.LIZIZ(), strLIZIZ2)) {
                str = "group";
            } else {
                str = "member";
            }
            map.put("fansclub_type", str);
            map.put("member_id", strLIZIZ2);
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZLLL(String str) {
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return false;
        }
        Preference preference = C17HW.LIZIZ;
        KProperty<?>[] kPropertyArr = C17HW.LIZ;
        HashMap map = (HashMap) preference.getValue(null, kPropertyArr[0]);
        String strValueOf = String.valueOf(entranceDataSourceLIZ.LJIIIIZZ());
        if (!map.containsKey(str) || !Intrinsics.areEqual(map.get(str), strValueOf)) {
            return false;
        }
        map.put(str, "0");
        preference.setValue(null, kPropertyArr[0], map);
        return true;
    }

    public static void LJIIIIZZ(C17X1 c17x1) {
        Integer numValueOf;
        C21086617Wz c21086617Wz;
        FansClubUserStatus fansClubUserStatus;
        C21086617Wz c21086617Wz2;
        GuardStatus guardStatus;
        Pair[] pairArr = new Pair[2];
        Integer numValueOf2 = null;
        if (c17x1 != null && (c21086617Wz2 = c17x1.LIZJ) != null && (guardStatus = c21086617Wz2.LIZIZ) != null) {
            numValueOf = Integer.valueOf(guardStatus.getValue());
        } else {
            numValueOf = null;
        }
        pairArr[0] = TuplesKt.to("guard_status", String.valueOf(numValueOf));
        if (c17x1 != null && (c21086617Wz = c17x1.LIZJ) != null && (fansClubUserStatus = c21086617Wz.LIZ) != null) {
            numValueOf2 = Integer.valueOf(fansClubUserStatus.getValue());
        }
        pairArr[1] = TuplesKt.to("fans_club_status", String.valueOf(numValueOf2));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_user_fansclub_status_rd", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
