package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("cachalot_layout_enable_prefetch")
/* renamed from: X.00e6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C169100e6 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "cachalot_layout_enable_prefetch", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
