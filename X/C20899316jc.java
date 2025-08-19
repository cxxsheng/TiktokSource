package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20899316jc {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(Map<String, String> map) {
        C17G4 roomContext;
        String idString;
        String string;
        String str;
        C17G4 roomContext2;
        C20900016jj c20900016jjS0;
        C20900016jj c20900016jjS02;
        C20867916eY c20867916eYLLJJJJ;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            map.put("room_id", String.valueOf(C20880316gY.LIZ(roomContext.sF0())));
            IBaseUser owner = roomContext.sF0().getOwner();
            String strLJIIZILJ = "";
            if (owner == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            map.put("anchor_id", idString);
            map.put("live_type", C916070Zpy.LIZ(((IRoom) roomContext.sF0()).getStreamType()));
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
            Integer numValueOf = null;
            if (interfaceC20901816k1 == null || (interfaceC20920216mzLJZ = interfaceC20901816k1.LJZ()) == null || (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) == null || (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) == null || (string = Long.valueOf(abstractC20956016sl.LIZ).toString()) == null) {
                string = "";
            }
            map.put("channel_id", string);
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
            if (interfaceC20901816k12 != null && (c20867916eYLLJJJJ = interfaceC20901816k12.LLJJJJ()) != null) {
                numValueOf = Integer.valueOf(c20867916eYLLJJJJ.LIZIZ());
            }
            map.put("current_scene", String.valueOf(numValueOf));
            InterfaceC20901816k1 interfaceC20901816k13 = this.LIZIZ;
            if (interfaceC20901816k13 != null && (c20900016jjS02 = interfaceC20901816k13.s0()) != null) {
                c20900016jjS02.LJIILLIIL(map);
            }
            InterfaceC20901816k1 interfaceC20901816k14 = this.LIZIZ;
            if (interfaceC20901816k14 != null && (c20900016jjS0 = interfaceC20901816k14.s0()) != null) {
                strLJIIZILJ = c20900016jjS0.LJIIZILJ();
            }
            map.put("room_status", strLJIIZILJ);
            InterfaceC1487320ohL interfaceC1487320ohL2 = this.LIZ;
            if (interfaceC1487320ohL2 != null && (roomContext2 = interfaceC1487320ohL2.getRoomContext()) != null && roomContext2.Qv()) {
                str = "anchor";
            } else {
                str = "audience";
            }
            map.put("role_type", str);
        }
    }

    public C20899316jc(C20900616jp c20900616jp, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = c20900616jp;
    }

    public static void LIZ(Map map, C20899416jd c20899416jd) {
        map.put("match_type", String.valueOf(c20899416jd.LIZ));
        map.put("invite_type", String.valueOf(c20899416jd.LIZIZ));
        map.put("invite_source", String.valueOf(c20899416jd.LIZJ));
        map.put("req_scene", String.valueOf(c20899416jd.LIZLLL));
        map.put("request_source", c20899416jd.LJ);
        map.put("type", String.valueOf(c20899416jd.LJFF));
        map.put("mode", String.valueOf(c20899416jd.LJI));
        map.put("source", c20899416jd.LJII);
        map.put("status", c20899416jd.LJIIIIZZ);
        map.put("query_str", c20899416jd.LJIIJ);
        map.put("channel_id", String.valueOf(c20899416jd.LJIIIZ));
    }

    public final void LJII(String eventType, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_type", eventType);
        linkedHashMap.putAll(params);
        LIZIZ(linkedHashMap);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_revenue_link_metrics", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJIIIIZZ(C20899316jc c20899316jc, String actionType, String actionInfo) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(actionInfo, "actionInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", actionType);
        linkedHashMap.put("action_info", actionInfo);
        linkedHashMap.put("source", "");
        c20899316jc.LIZIZ(linkedHashMap);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_revenue_link_user_action", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJ(String apiPath, C20899416jd params, long j) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("server_api_name", apiPath);
        linkedHashMap.put("success", ProfileManager.VERSION);
        linkedHashMap.put("duration", String.valueOf(j));
        LIZ(linkedHashMap, params);
        LIZIZ(linkedHashMap);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_revenue_link_api_call", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZJ(String apiPath, C20899416jd params, Throwable th, long j) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("server_api_name", apiPath);
        linkedHashMap.put("success", "0");
        linkedHashMap.put("duration", String.valueOf(j));
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            linkedHashMap.put("error_code", String.valueOf(apiServerException.getErrorCode()));
            String errorMsg = apiServerException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "null";
            }
            linkedHashMap.put("error_msg", errorMsg);
        } else {
            linkedHashMap.put("error_code", GeckoXAdapter.INVALID_BUCKET_ID);
            linkedHashMap.put("error_msg", String.valueOf(th));
        }
        LIZ(linkedHashMap, params);
        LIZIZ(linkedHashMap);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_revenue_link_api_call", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(C20899316jc c20899316jc, String eventKey, int i, String statusMsg, long j, int i2) {
        Object type;
        Object source;
        C20875916fq c20875916fqJ2;
        C20882316gs c20882316gsLLLLJ;
        String strLIZ;
        C20882316gs c20882316gsLLLLJ2;
        String strLIZIZ;
        InterfaceC1646250spg interfaceC1646250spg;
        C17G4 roomContext;
        String idString;
        String string;
        String strLIZ2;
        C20900016jj c20900016jjS0;
        C20867916eY c20867916eYLLJJJJ;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        int i3 = 0;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        String str = "";
        if ((i2 & 4) != 0) {
            statusMsg = "";
        }
        if ((i2 & 8) == 0) {
            i3 = 1;
        }
        Integer numValueOf = null;
        if ((i2 & 16) != 0) {
            type = "";
        } else {
            type = null;
        }
        if ((i2 & 32) != 0) {
            source = "";
        } else {
            source = null;
        }
        if ((i2 & 64) != 0) {
            j = 0;
        }
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_key", eventKey);
        linkedHashMap.put("status_code", String.valueOf(i));
        linkedHashMap.put("status_msg", statusMsg);
        linkedHashMap.put("event_scene", String.valueOf(i3));
        linkedHashMap.put("type", type);
        linkedHashMap.put("source", source);
        linkedHashMap.put("link_watch_duration", String.valueOf(j));
        InterfaceC1487320ohL interfaceC1487320ohL = c20899316jc.LIZ;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            linkedHashMap.put("room_id", String.valueOf(C20880316gY.LIZ(roomContext.sF0())));
            IBaseUser owner = roomContext.sF0().getOwner();
            if (owner == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            linkedHashMap.put("anchor_id", idString);
            linkedHashMap.put("live_type", C916070Zpy.LIZ(((IRoom) roomContext.sF0()).getStreamType()));
            InterfaceC20901816k1 interfaceC20901816k1 = c20899316jc.LIZIZ;
            if (interfaceC20901816k1 == null || (interfaceC20920216mzLJZ = interfaceC20901816k1.LJZ()) == null || (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) == null || (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) == null || (string = Long.valueOf(abstractC20956016sl.LIZ).toString()) == null) {
                string = "";
            }
            linkedHashMap.put("channel_id", string);
            InterfaceC20901816k1 interfaceC20901816k12 = c20899316jc.LIZIZ;
            if (interfaceC20901816k12 != null && (c20867916eYLLJJJJ = interfaceC20901816k12.LLJJJJ()) != null) {
                numValueOf = Integer.valueOf(c20867916eYLLJJJJ.LIZIZ());
            }
            linkedHashMap.put("current_scene", String.valueOf(numValueOf));
            InterfaceC20901816k1 interfaceC20901816k13 = c20899316jc.LIZIZ;
            if (interfaceC20901816k13 == null || (c20900016jjS0 = interfaceC20901816k13.s0()) == null || (strLIZ2 = c20900016jjS0.LIZ()) == null) {
                strLIZ2 = "";
            }
            linkedHashMap.put("anchor_connect_status", strLIZ2);
        }
        C0IQG<?> c0iqgLIZIZ = C20878116gC.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        if ((c0iqgLIZIZ instanceof InterfaceC1646250spg) && (interfaceC1646250spg = (InterfaceC1646250spg) c0iqgLIZIZ) != null) {
            String strLIZIZ2 = interfaceC1646250spg.LIZIZ();
            if (strLIZIZ2 == null) {
                strLIZIZ2 = "";
            }
            linkedHashMap.put("enter_from_merge", strLIZIZ2);
            String strLIZIZ3 = interfaceC1646250spg.LIZIZ();
            if (strLIZIZ3 == null) {
                strLIZIZ3 = "";
            }
            linkedHashMap.put("enter_method", strLIZIZ3);
            String strLIZIZ4 = interfaceC1646250spg.LIZIZ();
            if (strLIZIZ4 == null) {
                strLIZIZ4 = "";
            }
            linkedHashMap.put("action_type", strLIZIZ4);
        }
        InterfaceC20901816k1 interfaceC20901816k14 = c20899316jc.LIZIZ;
        if (interfaceC20901816k14 != null && (c20875916fqJ2 = interfaceC20901816k14.j2()) != null) {
            linkedHashMap.put("app_background", String.valueOf(c20875916fqJ2.cl1().getValue().booleanValue()));
            linkedHashMap.put("room_stay_duration", String.valueOf(C20867316eS.LIZ(c20875916fqJ2.g)));
            InterfaceC20901816k1 interfaceC20901816k15 = c20899316jc.LIZIZ;
            if (interfaceC20901816k15 != null && (c20882316gsLLLLJ2 = interfaceC20901816k15.LLLLJ()) != null && (strLIZIZ = c20882316gsLLLLJ2.LIZIZ()) != null) {
                str = strLIZIZ;
            }
            linkedHashMap.put("link_type", str);
            InterfaceC20901816k1 interfaceC20901816k16 = c20899316jc.LIZIZ;
            if (interfaceC20901816k16 != null && (c20882316gsLLLLJ = interfaceC20901816k16.LLLLJ()) != null && (strLIZ = c20882316gsLLLLJ.LIZ()) != null) {
                linkedHashMap.put("load_source", strLIZ);
            }
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_revenue_link_audience_event", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJI(C20899316jc c20899316jc, String eventKey, int i, String statusMsg, int i2, int i3, String type, String source, String mode, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            statusMsg = "";
        }
        if ((i4 & 8) != 0) {
            i2 = 0;
        }
        if ((i4 & 16) != 0) {
            i3 = 0;
        }
        if ((i4 & 32) != 0) {
            type = "";
        }
        if ((i4 & 64) != 0) {
            source = "";
        }
        if ((i4 & 128) != 0) {
            mode = "";
        }
        c20899316jc.getClass();
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mode, "mode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_key", eventKey);
        linkedHashMap.put("status_code", String.valueOf(i));
        linkedHashMap.put("status_msg", statusMsg);
        linkedHashMap.put("event_scene", String.valueOf(i2));
        linkedHashMap.put("match_type", String.valueOf(i3));
        linkedHashMap.put("type", type);
        linkedHashMap.put("source", source);
        linkedHashMap.put("mode", mode);
        c20899316jc.LIZIZ(linkedHashMap);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_revenue_link_custom_event", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
