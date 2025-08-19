package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.02AO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AO {
    public static String LIZIZ;
    public static Boolean LIZJ;
    public static boolean LIZLLL;
    public static final HashMap<String, Long> LIZ = new HashMap<>();
    public static int LJ = -1;

    public static void LIZ(int i, Uri uri, Boolean bool) {
        String str;
        HashMap<String, Long> map;
        Long l;
        String queryParameter;
        if (i == 0) {
            ExecutorService executorService = C1113120exn.LIZ;
            if (C1113120exn.LIZLLL(uri) && uri != null && (queryParameter = uri.getQueryParameter("enter_from")) != null) {
                boolean z = false;
                if (StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "ecom_shopping_icon", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "ug_ecom_widget", false, 2, (Object) null)) {
                    z = true;
                }
                LIZLLL = z;
                if (z) {
                    LIZIZ = uri.toString();
                    LIZJ = bool;
                    LJ = -1;
                    LIZ.clear();
                }
            } else {
                return;
            }
        }
        if (LIZLLL && i > LJ) {
            if (i == 0) {
                str = "widget_click_time";
            } else if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        str = "page_show_time";
                    } else if (i != 4) {
                        return;
                    } else {
                        str = "page_interative_time";
                    }
                } else {
                    str = "main_activity_show_time";
                }
            } else {
                str = "deeklink_finish_time";
            }
            LJ = i;
            HashMap<String, Long> map2 = LIZ;
            map2.put(str, Long.valueOf(System.currentTimeMillis()));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stage", i);
            jSONObject.put("schema", LIZIZ);
            jSONObject.put("is_cold_start", LIZJ);
            for (Map.Entry<String, Long> entry : map2.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue().longValue());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_widget_router_monitor", jSONObject, "com.ss.android.ugc.aweme.marketing.impl.monitor.ECWidgetRouterMonitorHelper", "com.ss.android.ugc.aweme.marketing.impl.monitor.ECWidgetRouterMonitorHelper", "postMonitorEvent", "(I)V", "0");
            if (i == 3 && (l = (map = LIZ).get("page_show_time")) != null) {
                l.longValue();
                Long l2 = map.get("widget_click_time");
                Intrinsics.checkNotNull(l2);
                l2.longValue();
            }
        }
    }
}
