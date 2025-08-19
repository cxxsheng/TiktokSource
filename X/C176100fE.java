package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_widget_ug_guide")
/* renamed from: X.00fE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C176100fE {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_widget_ug_guide", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
