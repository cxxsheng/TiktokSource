package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("top_section_arch_cost_opt")
/* renamed from: X.00mP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C220600mP {
    public static final boolean LIZ;

    static {
        boolean z;
        if ((ABManager.getInstance().getIntValue(true, "top_section_arch_cost_opt", 31744, 0) & 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        ABManager.getInstance().getIntValue(true, "top_section_arch_cost_opt", 31744, 0);
        ABManager.getInstance().getIntValue(true, "top_section_arch_cost_opt", 31744, 0);
    }
}
