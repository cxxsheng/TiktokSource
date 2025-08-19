package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_input_edit_text_interactive_optimization")
/* renamed from: X.00ac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C147500ac {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_input_edit_text_interactive_optimization", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
