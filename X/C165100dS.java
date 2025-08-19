package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_header_component_xigua")
/* renamed from: X.00dS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C165100dS {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_header_component_xigua", 31744, 0) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
