package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_thread_pool_replace")
/* renamed from: X.012B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C012B {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_thread_pool_replace", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
