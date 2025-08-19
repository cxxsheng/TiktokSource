package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_ai_top_one_markdown_opt")
/* renamed from: X.013L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013L {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_top_one_markdown_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
