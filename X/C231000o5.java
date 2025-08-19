package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_ai_input_style_default_voice")
/* renamed from: X.00o5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C231000o5 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_input_style_default_voice", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
