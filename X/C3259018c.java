package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("im_interactive_emoji_random_variant")
/* renamed from: X.018c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3259018c {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_interactive_emoji_random_variant", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
