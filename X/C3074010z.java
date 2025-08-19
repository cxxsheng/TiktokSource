package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("live_feed_android_redistribute_fix")
/* renamed from: X.010z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3074010z {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "live_feed_android_redistribute_fix", 31744, false) && C3073010y.LIZ() > 0) {
            return true;
        }
        return false;
    }
}
