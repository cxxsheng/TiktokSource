package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_interaction_component")
/* renamed from: X.018T, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018T {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_interaction_component", 31744, 0) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
