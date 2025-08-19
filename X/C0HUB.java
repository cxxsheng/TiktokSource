package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;

@ABKey("cold_boot_opt_yxp_v2")
/* renamed from: X.0HUB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HUB {
    public static int LIZ;

    public static void LIZ() {
        Keva.getRepo("cold_boot_opt_repo").storeInt("opt_value_key_v2", ABManager.getInstance().getIntValue(true, "cold_boot_opt_yxp_v2", 31744, 0));
    }
}
