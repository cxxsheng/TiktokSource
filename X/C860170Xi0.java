package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_card_attach_on_screen_opt")
/* renamed from: X.0Xi0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860170Xi0 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_card_attach_on_screen_opt", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
