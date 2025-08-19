package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_feed_request_with_client_seq")
/* renamed from: X.011O, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011O {
    public static final C011O LIZ = new C011O();
    public static final int LIZIZ;

    static {
        ABManager aBManager = ABManager.getInstance();
        int intValue = 0;
        if (aBManager != null) {
            intValue = aBManager.getIntValue(true, "follow_feed_request_with_client_seq", 31744, 0);
        }
        LIZIZ = intValue;
    }
}
