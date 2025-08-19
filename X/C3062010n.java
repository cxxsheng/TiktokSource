package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("feed_livesticker_type")
/* renamed from: X.010n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3062010n {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "feed_livesticker_type", 31744, 0) != 0) {
            return true;
        }
        return false;
    }
}
