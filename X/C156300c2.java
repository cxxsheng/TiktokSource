package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("json_cache_opt")
/* renamed from: X.00c2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C156300c2 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "json_cache_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
