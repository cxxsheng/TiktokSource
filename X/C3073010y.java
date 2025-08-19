package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("live_feed_duplicate_filter_time_interval")
/* renamed from: X.010y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3073010y {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "live_feed_duplicate_filter_time_interval", 31744, 0);
    }
}
