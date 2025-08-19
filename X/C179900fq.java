package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("photo_search_filter_panel_async_inflate_half_screen")
/* renamed from: X.00fq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C179900fq {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "photo_search_filter_panel_async_inflate_half_screen", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
