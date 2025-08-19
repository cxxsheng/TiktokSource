package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1HFA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HFA extends C1HF8 implements C1HFJ {
    public static final Map<String, String> LIZJ;
    public static volatile C1HFA LIZLLL;
    public String LIZIZ;

    static {
        HashMap map = new HashMap();
        LIZJ = map;
        map.put("pv", String.format("tt%s_webview_timing_monitor_pv_service", "live"));
        map.put("overview", String.format("tt%s_webview_timing_monitor_overview_service", "live"));
        map.put("performance", String.format("tt%s_webview_timing_monitor_performance_service", "live"));
        map.put("resource", String.format("tt%s_webview_timing_monitor_resource_service", "live"));
        map.put("error", String.format("tt%s_webview_timing_monitor_error_service", "live"));
        map.put("diff", String.format("tt%s_webview_timing_monitor_diff_service", "live"));
        map.put("custom", String.format("tt%s_webview_timing_monitor_custom_service", "live"));
        map.put("newcustom", String.format("bd%s_hybrid_monitor_custom_service", "live"));
    }

    public final void LIZ(String str) {
        this.LIZIZ = str;
        HashMap map = (HashMap) LIZJ;
        map.clear();
        map.put("pv", String.format("tt%s_webview_timing_monitor_pv_service", this.LIZIZ));
        map.put("overview", String.format("tt%s_webview_timing_monitor_overview_service", this.LIZIZ));
        map.put("performance", String.format("tt%s_webview_timing_monitor_performance_service", this.LIZIZ));
        map.put("resource", String.format("tt%s_webview_timing_monitor_resource_service", this.LIZIZ));
        map.put("error", String.format("tt%s_webview_timing_monitor_error_service", this.LIZIZ));
        map.put("diff", String.format("tt%s_webview_timing_monitor_diff_service", this.LIZIZ));
        map.put("custom", String.format("tt%s_webview_timing_monitor_custom_service", this.LIZIZ));
        map.put("newcustom", String.format("bd%s_hybrid_monitor_custom_service", this.LIZIZ));
    }
}
