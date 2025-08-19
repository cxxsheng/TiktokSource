package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_request_log")
/* renamed from: X.00ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C211100ks {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_request_log", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
