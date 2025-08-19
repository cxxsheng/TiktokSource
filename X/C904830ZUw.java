package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_feed_cold_pre_pull")
/* renamed from: X.0ZUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904830ZUw {
    public static final C0ZV3 LIZ;

    static {
        C0ZV3 c0zv3 = new C0ZV3();
        C0ZV3 c0zv32 = (C0ZV3) ABManager.getInstance().getValueSafely(true, "live_feed_cold_pre_pull", 31744, C0ZV3.class, c0zv3);
        if (c0zv32 != null) {
            c0zv3 = c0zv32;
        }
        LIZ = c0zv3;
    }
}
