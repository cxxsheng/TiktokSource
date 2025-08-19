package X;

import android.app.Activity;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv4.components.WindowConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0CuF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332680CuF {
    public static void LIZ(WindowConfig windowConfig, Activity previousActivity, boolean z, String str, String str2, String enterFromMerge, String enterMethod, boolean z2) {
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        JSONObject jSONObjectLJIJI;
        Intrinsics.checkNotNullParameter(previousActivity, "previousActivity");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        boolean z3 = true;
        if (windowConfig != null && windowConfig.getExistFullModeLiveWindow() && z && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null && str != null && C337620D5h.LIZJ(str) && 1 != 0) {
            FloatExtra floatExtra = new FloatExtra();
            floatExtra.setRequestPage("ecom_product_detail");
            if (str != null && C337620D5h.LIZJ(str)) {
                floatExtra.setEnterRoomId(StringsKt__StringNumberConversionsKt.toLongOrNull(str));
            }
            if (str2 != null && (jSONObjectLJIJI = C337620D5h.LJIJI(str2)) != null) {
                HashMap<String, String> map = new HashMap<>();
                Iterator<String> itKeys = jSONObjectLJIJI.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObjectLJIJI.optString(next));
                }
                map.put("enter_from_merge", enterFromMerge);
                floatExtra.setMobParams(map);
            }
            Map<String, Boolean> map2 = C329320Cop.LJIILJJIL;
            if (!C329330Coq.LIZ()) {
                z3 = z2;
            }
            floatExtra.setMute(z3);
            floatExtra.setEnterFromMerge(enterFromMerge);
            floatExtra.setEnterMethod(enterMethod);
            C332690CuG c332690CuG = FloatExtra.Companion;
            int ec_pdp_live_window_bottom_margin = ECSettingKeys.getEC_PDP_LIVE_WINDOW_BOTTOM_MARGIN();
            Double dValueOf = Double.valueOf(0.8d);
            c332690CuG.getClass();
            HashMap<String, String> map3 = new HashMap<>();
            map3.put("position_type", String.valueOf(0));
            map3.put("margin", String.valueOf(ec_pdp_live_window_bottom_margin));
            if (dValueOf != null) {
                map3.put("ratio", dValueOf.toString());
            }
            floatExtra.setExtraParams(map3);
            liveWindowService.startShowFloatInNextLifecycle(previousActivity, floatExtra);
            if (z2) {
                liveWindowService.toggleLiveAudio(false);
            }
        }
    }
}
