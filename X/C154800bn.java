package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("large_font_scale_map_optimize")
/* renamed from: X.00bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C154800bn {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "large_font_scale_map_optimize", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
