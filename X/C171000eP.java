package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("feed_related_recommend_stable_entrance_long_video")
/* renamed from: X.00eP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C171000eP {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_related_recommend_stable_entrance_long_video", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
