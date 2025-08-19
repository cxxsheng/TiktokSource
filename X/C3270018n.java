package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_video_use_concurrent_list")
/* renamed from: X.018n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3270018n {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_video_use_concurrent_list", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
