package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("compilation_filter_tip")
/* renamed from: X.0u88, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696130u88 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "compilation_filter_tip", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
