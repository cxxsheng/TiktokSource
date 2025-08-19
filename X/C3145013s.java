package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_high_value_bytelink")
/* renamed from: X.013s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3145013s {
    public static final C3145013s LIZ = new C3145013s();

    public static boolean LIZ() {
        ABManager aBManager = ABManager.getInstance();
        if (aBManager == null) {
            return false;
        }
        return aBManager.getBooleanValue(true, "enable_high_value_bytelink", 31744, false);
    }
}
