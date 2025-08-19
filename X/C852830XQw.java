package X;

import com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarCellCompoCostPerfMonitor;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0XQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852830XQw {
    public static final Map<String, Class<? extends InterfaceC395320FVf>> LIZ;
    public static final Map<String, InterfaceC395320FVf> LIZIZ;

    public static SideBarCellCompoCostPerfMonitor LIZ() {
        return (SideBarCellCompoCostPerfMonitor) LJ("SideBarCellCompCostPerf");
    }

    public static C395330FVg LIZIZ() {
        return (C395330FVg) LJ("SideBarContainerDispatchPerf");
    }

    public static C0XR9 LIZJ() {
        return (C0XR9) LJ("SideBarOpenLandingPagePerf");
    }

    public static C0XRA LIZLLL() {
        return (C0XRA) LJ("SideBarPageLoadPerf");
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LIZIZ = new LinkedHashMap();
        linkedHashMap.put("SideBarPageLoadPerf", C0XRA.class);
        linkedHashMap.put("SideBarContainerDispatchPerf", C395330FVg.class);
        linkedHashMap.put("SideBarOpenLandingPagePerf", C0XR9.class);
        linkedHashMap.put("SideBarCellCompCostPerf", SideBarCellCompoCostPerfMonitor.class);
    }

    public static InterfaceC395320FVf LJ(String str) {
        InterfaceC395320FVf interfaceC395320FVf;
        Map<String, InterfaceC395320FVf> map = LIZIZ;
        InterfaceC395320FVf interfaceC395320FVf2 = (InterfaceC395320FVf) ((LinkedHashMap) map).get(str);
        if (interfaceC395320FVf2 != null) {
            return interfaceC395320FVf2;
        }
        Class cls = (Class) ((LinkedHashMap) LIZ).get(str);
        if (cls == null || (interfaceC395320FVf = (InterfaceC395320FVf) cls.newInstance()) == null) {
            return null;
        }
        map.put(str, interfaceC395320FVf);
        return interfaceC395320FVf;
    }
}
