package X;

import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E87, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E87 {
    public static int LIZ() {
        Object liveSettingValue = EComABUtils.getLiveSettingValue("ec_live_list_preload_time", 0);
        Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
        return ((Number) liveSettingValue).intValue();
    }

    public static boolean LIZIZ() {
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_list_cache_opt_client_ai", 0);
        if (num == null) {
            return false;
        }
        if (num.intValue() != 1 && num.intValue() != 2) {
            return false;
        }
        return true;
    }
}
