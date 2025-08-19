package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_skylight_request_with_client_seq")
/* renamed from: X.142Z, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142Z {
    public static final C142Z LIZ = new C142Z();
    public static final int LIZIZ;

    static {
        ABManager aBManager = ABManager.getInstance();
        int intValue = 0;
        if (aBManager != null) {
            intValue = aBManager.getIntValue(true, "follow_skylight_request_with_client_seq", 31744, 0);
        }
        LIZIZ = intValue;
    }
}
