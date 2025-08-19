package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_photo_album_enable_loop_start_time")
/* renamed from: X.018i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3265018i {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "search_photo_album_enable_loop_start_time", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
