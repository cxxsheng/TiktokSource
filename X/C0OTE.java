package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.livesdk.livecommerce.model.ECV2AuctionSuccess;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OTE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OTE {
    @JvmStatic
    public static final void LIZ(Context context, ECV2AuctionSuccess eCV2AuctionSuccess) {
        JSONObject jSONObject;
        if (context == null || eCV2AuctionSuccess == null) {
            return;
        }
        Map<String, String> map = new AbstractC621950OKw() { // from class: X.0OTG
        }.LIZJ.LIZ;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject = FastJSONObject.anyToJSONObject(C19871112iA.LIZ, eCV2AuctionSuccess);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.re.auc", "opsupan", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            jSONObject = new JSONObject();
        }
        jSONObject2.put("result", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("product_id", String.valueOf(eCV2AuctionSuccess.productId));
        jSONObject2.put("order_log_data", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        Intrinsics.checkNotNull(map);
        HashMap map2 = (HashMap) map;
        for (Map.Entry entry : map2.entrySet()) {
            jSONObject4.put((String) entry.getKey(), entry.getValue());
        }
        jSONObject4.put("ecom_scene_id", C0OTZ.LIZIZ());
        jSONObject2.put("order_entrance_info", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        for (Map.Entry entry2 : map2.entrySet()) {
            jSONObject5.put((String) entry2.getKey(), entry2.getValue());
        }
        jSONObject5.put("product_id", String.valueOf(eCV2AuctionSuccess.productId));
        jSONObject5.put("screen_type", C622130OLo.LJIILJJIL(null, null));
        Uri.Builder builderBuildUpon = Uri.parse(EComABUtils.getLynxUrlConfig().LIZ()).buildUpon();
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("ecom_live_lynx_log_data", jSONObject5);
        jSONObject6.put("ecom_live_lynx_data", jSONObject2);
        builderBuildUpon.appendQueryParameter("mega_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6));
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "let(...)");
        ECLiveHybridUtil.LIZLLL(context, string, null, false, false);
    }
}
