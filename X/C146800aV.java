package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_image_preload_bitmap_config_opt")
/* renamed from: X.00aV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C146800aV {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_image_preload_bitmap_config_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
