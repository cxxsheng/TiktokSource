package X;

import android.text.TextUtils;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo;
import com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfoConfig;
import com.bytedance.android.livesdk.link.model.IRecommendSearchBar;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176Q, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C176Q {
    public final DataCenter LIZ;

    public C176Q(DataCenter dataCenter) {
        this.LIZ = dataCenter;
    }

    public static void LIZIZ(long j) {
        Object value;
        InterfaceC1162304Zu interfaceC1162304Zu;
        HashMap map = new HashMap();
        C210166176b.s.getClass();
        C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
        if (c210166176bLIZIZ == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c210166176bLIZIZ.k.LIZ(c210166176bLIZIZ, C210166176b.f4389t[1])) == null || (value = interfaceC1162304Zu.getValue()) == null) {
            value = "";
        }
        map.put("request_id", value);
        map.put("show_time", String.valueOf(System.currentTimeMillis() - j));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_page_close", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZJ(int i, long j, String source) {
        C20955616sh c20955616shLJJJLIIL;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(source, "source");
        if ((Intrinsics.areEqual(source, "init") || Intrinsics.areEqual(source, "cache")) && (c20955616shLJJJLIIL = C20901916k2.LJJJLIIL()) != null) {
            if (Intrinsics.areEqual(source, "cache")) {
                jCurrentTimeMillis = 0;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() - j;
            }
            Intrinsics.areEqual(source, "cache");
            c20955616shLJJJLIIL.LIZLLL(0, i, jCurrentTimeMillis);
        }
    }

    public final void LIZ(IRivalRankRecommendResponse iRivalRankRecommendResponse, boolean z, int i, String guideType, String toUserGroup, boolean z2, String source, boolean z3) {
        boolean z4;
        String str;
        String str2;
        Object obj;
        Object obj2;
        String str3;
        IRecommendAutoMatchInfoConfig config;
        String tabName;
        String tabName2;
        String tabName3;
        String tabName4;
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(toUserGroup, "toUserGroup");
        Intrinsics.checkNotNullParameter(source, "source");
        if (iRivalRankRecommendResponse == null) {
            return;
        }
        HashMap map = new HashMap();
        String str4 = "0";
        map.put("is_on_ranklist", "0");
        String str5 = "";
        map.put("ranklist_type", "");
        IRecommendSearchBar searchBar = iRivalRankRecommendResponse.getSearchBar();
        if (searchBar != null && (tabName4 = searchBar.getTabName()) != null && tabName4.length() > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        Long lValueOf = null;
        if (z4 && C909420ZfF.LIZ(this.LIZ) && (C1641000shD.LIZ() || C1641000shD.LIZJ())) {
            map.put("is_on_ranklist", ProfileManager.VERSION);
            IRecommendSearchBar searchBar2 = iRivalRankRecommendResponse.getSearchBar();
            if (searchBar2 != null) {
                tabName = searchBar2.getTabName();
            } else {
                tabName = null;
            }
            if (TextUtils.equals(tabName, "hourly_rank_global")) {
                map.put("ranklist_type", "hourly_rank");
            } else {
                IRecommendSearchBar searchBar3 = iRivalRankRecommendResponse.getSearchBar();
                if (searchBar3 != null) {
                    tabName2 = searchBar3.getTabName();
                } else {
                    tabName2 = null;
                }
                if (TextUtils.equals(tabName2, "hourly_rank_region")) {
                    map.put("ranklist_type", "regional_rank");
                } else {
                    IRecommendSearchBar searchBar4 = iRivalRankRecommendResponse.getSearchBar();
                    if (searchBar4 != null) {
                        tabName3 = searchBar4.getTabName();
                    } else {
                        tabName3 = null;
                    }
                    if (TextUtils.equals(tabName3, "popularity_rank")) {
                        map.put("ranklist_type", "popularity_rank");
                    }
                }
            }
        }
        map.put("pk_description", "routine");
        IRecommendAutoMatchInfo autoMatchInfo = iRivalRankRecommendResponse.getAutoMatchInfo();
        if (autoMatchInfo != null && autoMatchInfo.getConfig() != null) {
            IRecommendAutoMatchInfo autoMatchInfo2 = iRivalRankRecommendResponse.getAutoMatchInfo();
            if (autoMatchInfo2 != null && (config = autoMatchInfo2.getConfig()) != null) {
                lValueOf = Long.valueOf(config.getPkAutoMatchIndex());
            }
            map.put("pk_automatch_type", String.valueOf(lValueOf));
        }
        map.put("source", "live_pk_icon");
        if (guideType.length() > 0) {
            map.put("guide_type", guideType);
            map.put("source", "guide");
        } else if (source.length() > 0) {
            map.put("source", source);
        } else {
            C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
            if (c20926216nxLJIIJJI != null && (str = c20926216nxLJIIJJI.LIZJ) != null && str.length() > 0) {
                C20926216nx c20926216nxLJIIJJI2 = C20901916k2.LJIIJJI();
                if (c20926216nxLJIIJJI2 == null || (str2 = c20926216nxLJIIJJI2.LIZJ) == null) {
                    str2 = "";
                }
                map.put("source", str2);
            }
        }
        if (toUserGroup.length() > 0) {
            map.put("to_user_group", toUserGroup);
        }
        map.put("room_status", "live");
        map.put("anchor_connect_status", "0");
        map.put("audience_connect_cnt", String.valueOf(i));
        map.put("total_friends_num", String.valueOf(AnonymousClass1760.LIZIZ(iRivalRankRecommendResponse)));
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_switch", obj);
        if (!z3) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_rank", obj2);
        map.put("if_multi_match", "0");
        if (z2) {
            str4 = ProfileManager.VERSION;
        }
        map.put("if_mutual_online", str4);
        C20926216nx c20926216nxLJIIJJI3 = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI3 != null && (str3 = c20926216nxLJIIJJI3.LIZJ) != null) {
            str5 = str3;
        }
        map.put("from_page", str5);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_tab_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
