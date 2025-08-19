package X;

import com.bytedance.android.ec.core.monitor.ECBusinessMonitor;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQO {
    public static void LIZIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        ECBusinessMonitor eCBusinessMonitor = ECBusinessMonitor.INSTANCE;
        HashMap<String, String> map = new HashMap<>();
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        eCBusinessMonitor.reportCustomMonitorEvent("mall_feed_api_error", map);
    }

    public static void LIZJ(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        ECBusinessMonitor eCBusinessMonitor = ECBusinessMonitor.INSTANCE;
        HashMap<String, String> map = new HashMap<>();
        map.put("api_name", apiName);
        eCBusinessMonitor.reportCustomMonitorEvent("mall_api_init_failed", map);
    }

    public static void LIZLLL(int i) {
        String str;
        if (i != 1) {
            if (i == 2) {
                str = "mall_enter_theme_product_feed_failed";
            } else {
                return;
            }
        } else {
            str = "mall_enter_normal_product_feed_failed";
        }
        ECBusinessMonitor.INSTANCE.reportCustomMonitorEvent(str, new HashMap<>());
    }

    public static void LIZ(long j, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        ECBusinessMonitor eCBusinessMonitor = ECBusinessMonitor.INSTANCE;
        HashMap<String, String> map = new HashMap<>();
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        map.put("duration", String.valueOf(j));
        eCBusinessMonitor.reportCustomMonitorEvent("mall_feed_api_duration", map);
    }
}
