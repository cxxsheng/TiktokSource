package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_root_top_area_hotspot_clear_btn_bugfix")
/* renamed from: X.00kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C211600kx {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_root_top_area_hotspot_clear_btn_bugfix", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
