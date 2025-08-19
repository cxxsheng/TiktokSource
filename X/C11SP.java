package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11SP, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11SP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String productType, String str, String str2, JSONObject attr) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(attr, "attr");
        HashMap map = new HashMap();
        if (str2 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam8.ten1", "senl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        map.put("product_type", productType);
        if (str != null) {
            map.put("route", str);
        }
        map.put("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(attr));
        HostProxy.getHostService().getLogService().logV3("dygame_result_show", map);
    }
}
