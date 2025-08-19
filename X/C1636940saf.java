package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0saf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636940saf {
    public final InterfaceC1642330sjM LIZ;

    public C1636940saf(InterfaceC1642330sjM interfaceC1642330sjM) {
        this.LIZ = interfaceC1642330sjM;
    }

    public final Map<String, String> LIZ(C1636950sag c1636950sag) {
        String ownerUserIdString;
        String idString;
        String str;
        String str2;
        IBaseUser user;
        IRoom room;
        IRoom room2;
        Pair[] pairArr = new Pair[9];
        InterfaceC1642330sjM interfaceC1642330sjM = this.LIZ;
        Long lValueOf = null;
        if (interfaceC1642330sjM != null && (room2 = interfaceC1642330sjM.k6()) != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(ownerUserIdString));
        InterfaceC1642330sjM interfaceC1642330sjM2 = this.LIZ;
        if (interfaceC1642330sjM2 != null && (room = interfaceC1642330sjM2.k6()) != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        InterfaceC1642330sjM interfaceC1642330sjM3 = this.LIZ;
        if (interfaceC1642330sjM3 == null || (user = interfaceC1642330sjM3.m51()) == null || (idString = user.getIdString()) == null) {
            idString = "";
        }
        pairArr[2] = TuplesKt.to("user_id", idString);
        InterfaceC1642330sjM interfaceC1642330sjM4 = this.LIZ;
        if (interfaceC1642330sjM4 != null && interfaceC1642330sjM4.isAnchor()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("is_anchor", str);
        int i = C1636970sai.LIZ[c1636950sag.LJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        str2 = "ban";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str2 = "next";
                }
            } else {
                str2 = "out";
            }
        } else {
            str2 = "in";
        }
        pairArr[4] = TuplesKt.to("rank_status", str2);
        pairArr[5] = TuplesKt.to("rank", String.valueOf(c1636950sag.LIZLLL));
        pairArr[6] = TuplesKt.to("rank_level1", c1636950sag.LJFF);
        pairArr[7] = TuplesKt.to("rank_level2", c1636950sag.LJI);
        pairArr[8] = TuplesKt.to("source", "2");
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final void LIZIZ(C1636950sag item, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, String> mapLIZ = LIZ(item);
        if (z) {
            str = "cancel";
        } else {
            str = "off";
        }
        mapLIZ.put("button_type", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapLIZ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_hourly_rank_popup_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZJ(C1636950sag item, boolean z) {
        String ownerUserIdString;
        String str;
        IRoom room;
        IRoom room2;
        Intrinsics.checkNotNullParameter(item, "item");
        Pair[] pairArr = new Pair[6];
        InterfaceC1642330sjM interfaceC1642330sjM = this.LIZ;
        Long lValueOf = null;
        if (interfaceC1642330sjM != null && (room2 = interfaceC1642330sjM.k6()) != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(ownerUserIdString));
        InterfaceC1642330sjM interfaceC1642330sjM2 = this.LIZ;
        if (interfaceC1642330sjM2 != null && (room = interfaceC1642330sjM2.k6()) != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        if (z) {
            str = "off";
        } else {
            str = "on";
        }
        pairArr[2] = TuplesKt.to("button_type", str);
        pairArr[3] = TuplesKt.to("rank", String.valueOf(item.LIZLLL));
        pairArr[4] = TuplesKt.to("rank_level1", item.LJFF);
        pairArr[5] = TuplesKt.to("rank_level2", item.LJI);
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_ranklist_setting_banner_choice", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
