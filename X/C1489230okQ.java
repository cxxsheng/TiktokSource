package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("saas_overall_control_switch")
/* renamed from: X.0okQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489230okQ {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "saas_overall_control_switch", 31744, true)) {
            return true;
        }
        return false;
    }
}
