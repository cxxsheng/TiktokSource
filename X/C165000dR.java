package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_header_component_mob_lynx_notice")
/* renamed from: X.00dR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C165000dR {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_header_component_mob_lynx_notice", 31744, 1) != 0) {
            z = false;
        }
        LIZ = z;
    }
}
