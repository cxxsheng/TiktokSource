package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("feed_layout_x2c_open_enable")
/* renamed from: X.0UuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791400UuN {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "feed_layout_x2c_open_enable", 31744, true);
    }
}
