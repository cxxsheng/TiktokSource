package X;

import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.utils.LiveRoomRedirectInfo;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354950lFq {
    public static Map LIZ(String str) {
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (!eCLiveABUtils.getECOM_LIVE_ROUTE_NEW()) {
            if (Intrinsics.areEqual(str, "ecom_live_route_rule_normal")) {
                return eCLiveABUtils.getECOM_LIVE_ROUTE_RULE_NORMAL();
            }
            if (!Intrinsics.areEqual(str, "ecom_live_route_rule_heat")) {
                return null;
            }
            return eCLiveABUtils.getECOM_LIVE_ROUTE_RULE_HEAT();
        }
        if (str == null || str.length() <= 0) {
            return null;
        }
        Lazy<ConcurrentHashMap<String, Map<String, String>>> lazy = LiveRoomRedirectInfo.LIZLLL;
        if (!lazy.getValue().contains(str)) {
            lazy.getValue().put(str, EComABUtils.getLiveSettingValue(str, new LinkedHashMap()));
        }
        return lazy.getValue().get(str);
    }
}
