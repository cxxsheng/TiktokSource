package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("photo_search_image_upload_opt")
/* renamed from: X.00fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C180000fr {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "photo_search_image_upload_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
