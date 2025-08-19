package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_list_request_advance")
/* renamed from: X.01AY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AY {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_list_request_advance", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
