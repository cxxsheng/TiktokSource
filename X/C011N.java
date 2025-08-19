package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_feed_request_type")
/* renamed from: X.011N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011N {
    public static final C011N LIZ = new C011N();
    public static final int LIZIZ;

    static {
        ABManager aBManager = ABManager.getInstance();
        int intValue = 0;
        if (aBManager != null) {
            intValue = aBManager.getIntValue(true, "follow_feed_request_type", 31744, 0);
        }
        LIZIZ = intValue;
    }
}
