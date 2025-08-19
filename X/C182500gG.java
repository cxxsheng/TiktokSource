package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("remove_feed_unless_check")
/* renamed from: X.00gG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C182500gG {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "remove_feed_unless_check", 31744, 0) < 1) {
            return true;
        }
        return false;
    }
}
