package X;

import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338520D8t {
    public static final C338520D8t LIZ = new C338520D8t();
    public static final Map<String, String> LIZIZ = new LinkedHashMap();

    public static InterfaceC338530D8u LIZ() {
        String strLIZIZ = LIZIZ("ec_perf_duration_anchor_v3_detail");
        if (strLIZIZ == null) {
            return null;
        }
        return C0E5M.LIZ.get(strLIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZIZ(String str) {
        Map<String, String> map = LIZIZ;
        Object objCreate = ((LinkedHashMap) map).get(str);
        if (objCreate == null) {
            objCreate = C0E5M.LIZ.create(str);
        }
        map.put(str, objCreate);
        return (String) ((LinkedHashMap) map).get(str);
    }

    public static void LIZJ(Map map) {
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            iECMonitorService.monitorEvent("ec_perf_page_show_product_detail", new JSONObject(map), null, null);
        }
    }

    public static void LIZLLL(JSONObject jSONObject) {
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            iECMonitorService.monitorEvent("ec_perf_page_show_sku_panel", jSONObject, null, null);
        }
    }

    public static void LJ(JSONObject jSONObject) {
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            iECMonitorService.monitorEvent("ec_perf_page_start_sku_panel", jSONObject, null, null);
        }
    }

    public static void LJI(String business, C0E5L c0e5l) {
        Intrinsics.checkNotNullParameter(business, "business");
        String strLIZIZ = LIZIZ(business);
        if (strLIZIZ != null) {
            InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(strLIZIZ);
            if (interfaceC338530D8u != null) {
                if (c0e5l != null) {
                    interfaceC338530D8u.LIZLLL(c0e5l);
                }
                interfaceC338530D8u.report();
            }
            LIZIZ.remove(business);
        }
    }

    public static void LJFF(Long l, String business, String key) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(key, "key");
        String strLIZIZ = LIZIZ(business);
        if (strLIZIZ != null) {
            if (l != null) {
                InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(strLIZIZ);
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZJ(l.longValue(), key);
                    return;
                }
                return;
            }
            InterfaceC338530D8u interfaceC338530D8u2 = C0E5M.LIZ.get(strLIZIZ);
            if (interfaceC338530D8u2 == null) {
                return;
            }
            interfaceC338530D8u2.LIZ(key);
        }
    }
}
