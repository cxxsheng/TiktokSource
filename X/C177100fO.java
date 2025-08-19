package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_poi_auth_popup_type")
/* renamed from: X.00fO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C177100fO {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_poi_auth_popup_type", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
