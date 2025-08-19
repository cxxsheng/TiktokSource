package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_skylight_request_type")
/* renamed from: X.142Y, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142Y {
    public static final C142Y LIZ = new C142Y();
    public static final int LIZIZ;

    static {
        ABManager aBManager = ABManager.getInstance();
        int intValue = 0;
        if (aBManager != null) {
            intValue = aBManager.getIntValue(true, "follow_skylight_request_type", 31744, 0);
        }
        LIZIZ = intValue;
    }
}
