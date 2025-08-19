package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_quick_collect_num_fix")
/* renamed from: X.012P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C012P {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_quick_collect_num_fix", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
