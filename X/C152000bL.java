package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("privacy_search_switch")
/* renamed from: X.00bL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C152000bL {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "privacy_search_switch", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
