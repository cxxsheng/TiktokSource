package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_add_images_tab_to_last_position")
/* renamed from: X.00kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C211000kr {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_add_images_tab_to_last_position", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
