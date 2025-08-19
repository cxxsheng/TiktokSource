package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_lynx_reuse_release")
/* renamed from: X.0YhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885150YhC {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_lynx_reuse_release", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
