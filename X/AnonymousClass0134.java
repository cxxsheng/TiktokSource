package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_feed_first_render_advance")
/* renamed from: X.0134, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0134 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_feed_first_render_advance", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
