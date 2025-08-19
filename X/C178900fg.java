package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_search_alien_card_switch")
/* renamed from: X.00fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C178900fg {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_alien_card_switch", 31744, 0) != 0) {
            z = false;
        }
        LIZ = z;
    }
}
