package X;

import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E86, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E86 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        Object liveSettingValue = EComABUtils.getLiveSettingValue("ec_live_show_smart_product", 0);
        Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
        return ((Number) liveSettingValue).intValue();
    }
}
