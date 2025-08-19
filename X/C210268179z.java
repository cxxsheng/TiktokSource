package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.179z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210268179z {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ() {
        int iLIZJ;
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (C270180Abd.LIZ(iLIZJ, 4)) {
            return 1;
        }
        if (!C270180Abd.LIZ(iLIZJ, 64)) {
            return 0;
        }
        return 7;
    }

    public static void LIZ(Map map) {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            map.put("ui_stall_time", String.valueOf(iPerformanceManager.getUIStallDuration()));
            map.put("ui_stall_rate", String.valueOf(iPerformanceManager.getUIStallRate()));
            map.put("fps", String.valueOf(iPerformanceManager.getFps()));
            map.put("temperature", String.valueOf(iPerformanceManager.getTemperature()));
            map.put("cpu", String.valueOf(iPerformanceManager.getCpuSpeed()));
            map.put("cpu_rate", String.valueOf(iPerformanceManager.getCpuRate()));
        }
    }

    public static void LIZIZ(Map map) {
        C17G4 roomContext;
        String strLIZJ;
        Long lValueOf;
        boolean z;
        Object obj;
        int iLIZJ;
        String strLIZ;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            map.put("room_id", String.valueOf(roomContext.getRoom().getValue().getId()));
            map.put("anchor_id", String.valueOf(C1639270seQ.LIZ(roomContext.getRoom().getValue().getOwner())));
            map.put("live_type", C0C7G.LIZ(roomContext.getRoom().getValue().getStreamType()));
            C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
            String str = "";
            if (c20900016jjLJJJJZI == null) {
                strLIZJ = "";
            } else {
                strLIZJ = c20900016jjLJJJJZI.LIZJ();
            }
            map.put("connection_type", strLIZJ);
            C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI2 != null && (strLIZ = c20900016jjLJJJJZI2.LIZ()) != null) {
                str = strLIZ;
            }
            map.put("anchor_connect_status", str);
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
            } else {
                lValueOf = null;
            }
            map.put("channel_id", String.valueOf(lValueOf));
            InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor = roomContext.isAnchor();
            if (interfaceC1702306eoIsAnchor != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            String str2 = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_anchor", obj);
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
            } else {
                iLIZJ = 0;
            }
            map.put("current_scene", String.valueOf(iLIZJ));
            InterfaceC20899716jg perfManager = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager();
            if (perfManager == null || !perfManager.LIZLLL()) {
                str2 = "0";
            }
            map.put("is_degrade", str2);
        }
    }

    public static void LIZLLL(String eventName, Map params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(params);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(eventName, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJ(int i, C17H2 c17h2, int i2, String source) {
        Double first;
        Pair<Double, Long> pairLIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!C21000516zw.LIZ.LIZJ().getEnable()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c17h2 != null && (pairLIZ = c17h2.LIZ(i)) != null) {
            first = pairLIZ.getFirst();
        } else {
            first = null;
        }
        linkedHashMap.put("stream_fps_avg", String.valueOf(first));
        linkedHashMap.put("monitor_scene", String.valueOf(i));
        linkedHashMap.put("degrade_reason", String.valueOf(i2));
        LIZIZ(linkedHashMap);
        LIZ(linkedHashMap);
        linkedHashMap.put("source", source);
        LIZJ();
        LIZLLL("livesdk_rd_con_perf_monitor_degrade_trigger", linkedHashMap);
    }
}
