package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_feed_aid_preload")
/* renamed from: X.012i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3109012i {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_feed_aid_preload", 31744, 0) <= 0) {
            z = false;
        }
        LIZ = z;
    }
}
