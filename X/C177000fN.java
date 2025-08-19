package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_poi_auth_dynamic_img")
/* renamed from: X.00fN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C177000fN {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_poi_auth_dynamic_img", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
