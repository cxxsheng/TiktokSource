package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_image_preload_disk_opt")
/* renamed from: X.00aX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C147000aX {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_image_preload_disk_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
