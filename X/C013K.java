package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_ai_input_style_attach_list_bottom")
/* renamed from: X.013K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013K {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_input_style_attach_list_bottom", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
