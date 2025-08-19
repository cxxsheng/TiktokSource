package X;

import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E85, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E85 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        Object liveSettingValue = EComABUtils.getLiveSettingValue("ec_live_list_panel_event_switch", Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
        return ((Boolean) liveSettingValue).booleanValue();
    }
}
