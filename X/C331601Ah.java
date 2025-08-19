package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_ai_markdown_opt")
/* renamed from: X.01Ah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C331601Ah {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_markdown_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
