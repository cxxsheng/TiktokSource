package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("im_interactive_emoji_enable_quick_reply_resend")
/* renamed from: X.00es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C173900es {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_interactive_emoji_enable_quick_reply_resend", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
