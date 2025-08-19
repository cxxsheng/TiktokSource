package X;

import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D6H, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6H {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sku_session_id", str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("status_code", 2);
            jSONObject2.put("response", jSONObject3);
            ECLiveHybridUtil.enqueueEvent("ecom.sku.add.cart", jSONObject2);
            return;
        }
        jSONObject.put("status_msg", jSONObject.optString("msg"));
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("sku_session_id", str);
        jSONObject4.put("response", jSONObject);
        jSONObject4.put("success", z);
        ECLiveHybridUtil.enqueueEvent("ecom.sku.add.cart", jSONObject4);
    }

    public static void LIZ(String str, Integer num, String str2, JSONObject jSONObject) {
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status_code", 2);
            jSONObject2.put("scene_type", num);
            jSONObject2.put("product_id", str2);
            jSONObject2.put("promotion_id", str);
            ECLiveHybridUtil.enqueueEvent("ecom.sku.add.cart", jSONObject2);
            return;
        }
        String strOptString = jSONObject.optString("msg");
        jSONObject.put("scene_type", num);
        jSONObject.put("product_id", str2);
        jSONObject.put("promotion_id", str);
        jSONObject.put("status_msg", strOptString);
        ECLiveHybridUtil.enqueueEvent("ecom.sku.add.cart", jSONObject);
    }

    public static void LIZJ(Integer num, String str, String btmShowId, String str2, Map map) {
        String string;
        Intrinsics.checkNotNullParameter(btmShowId, "btmShowId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("btm_show_id", btmShowId);
            jSONObject.put("cart_id", str2);
            jSONObject.put("product_id", str);
            jSONObject.put("scene_type", num);
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (entry.getValue() != null) {
                    String str3 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    jSONObject.put(str3, string);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.ou.bu.car2.co.sku34", "senacar1su", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ECEventService.INSTANCE.logV3("add_cart_success", jSONObject);
    }
}
