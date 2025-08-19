package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_feed_global_duplicate_filter")
/* renamed from: X.13k0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20137313k0 {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "follow_feed_global_duplicate_filter", 31744, 0);
        LIZ = intValue;
        if (intValue <= 0) {
            z = false;
        }
        LIZIZ = z;
    }
}
