package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("feed_learning_show_type")
/* renamed from: X.00oI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C232300oI {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "feed_learning_show_type", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
